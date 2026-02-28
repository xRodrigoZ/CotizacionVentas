package com.mx.global.project.service;

import com.mx.global.project.dto.ParFactP01Dto;
import com.mx.global.project.entity.Articulo;
import com.mx.global.project.entity.ParFactP01;
import com.mx.global.project.mapper.ParFactP01Mapper;
import com.mx.global.project.repository.ArticuloRepository;
import com.mx.global.project.repository.ParFactP01Repository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime; // IMPORTANTE: Agregar esta importación
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import javax.transaction.Transactional;

@Service
@Transactional
public class ParFactP01ServiceImpl implements ParFactP01Service {

    private final ParFactP01Repository parFactP01Repository;
    private final ParFactP01Mapper parFactP01Mapper;
    private final ArticuloRepository articuloRepository;

    public ParFactP01ServiceImpl(ParFactP01Repository parFactP01Repository, 
                                 ParFactP01Mapper parFactP01Mapper,
                                 ArticuloRepository articuloRepository) {
        this.parFactP01Repository = parFactP01Repository;
        this.parFactP01Mapper = parFactP01Mapper;
        this.articuloRepository = articuloRepository;
    }

    @Override
    public ResponseEntity<ParFactP01Dto> createFactura(ParFactP01Dto parFactP01Dto) {
        sanitizeDto(parFactP01Dto);
        ParFactP01 parFactP01 = parFactP01Mapper.toEntity(parFactP01Dto);
        ParFactP01 savedParFactP01 = parFactP01Repository.save(parFactP01);
        ParFactP01Dto savedParFactP01Dto = parFactP01Mapper.toDto(savedParFactP01);
        return ResponseEntity.ok(savedParFactP01Dto);
    }
    
    @Override
    public ResponseEntity<List<ParFactP01Dto>> createPartidasFactura(List<ParFactP01Dto> partidasDto) {
        
        // Generamos el folio
        String nuevaClaveDoc = generarSiguienteClave();
        int numeroPartida = 1;

        for (ParFactP01Dto partida : partidasDto) {
            
            partida.setCveDoc(nuevaClaveDoc);
            partida.setNumPar(numeroPartida++);

            // Enriquecemos con los datos reales del ArticuloRepository
            if (partida.getCveArt() != null) {
                Articulo articulo = articuloRepository.findById(partida.getCveArt())
                    .orElseThrow(() -> new RuntimeException("El artículo " + partida.getCveArt() + " no existe."));
                
                // Asignamos costo y las claves del SAT
                partida.setCost(articulo.getCostoProm());
                partida.setCveProdserv(articulo.getCveProdserv()); 
                partida.setCveUnidad(articulo.getCveUnidad()); 
            }

            // Limpiamos nulos y asignamos fecha de versión
            sanitizeDto(partida);
        }

        List<ParFactP01> entidades = partidasDto.stream()
                .map(parFactP01Mapper::toEntity)
                .collect(Collectors.toList());

        List<ParFactP01> guardados = parFactP01Repository.saveAll(entidades);

        List<ParFactP01Dto> resultado = guardados.stream()
                .map(parFactP01Mapper::toDto)
                .collect(Collectors.toList());

        return ResponseEntity.ok(resultado);
    }

    @Override
    public ResponseEntity<List<ParFactP01Dto>> getAllFacturas() {
        List<ParFactP01> parFactP01List = parFactP01Repository.findAll();
        List<ParFactP01Dto> parFactP01Dtos = parFactP01List.stream()
                .map(parFactP01Mapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(parFactP01Dtos);
    }

    @Override
    public ResponseEntity<ParFactP01Dto> getFacturaByClave(String clave) {
        Optional<ParFactP01> parFactP01 = parFactP01Repository.findById(clave);
        return parFactP01.map(value -> ResponseEntity.ok(parFactP01Mapper.toDto(value)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<ParFactP01Dto> updateFactura(String clave, ParFactP01Dto parFactP01Dto) {
        if (!parFactP01Repository.existsById(clave)) {
            return ResponseEntity.notFound().build();
        }
        sanitizeDto(parFactP01Dto);
        ParFactP01 parFactP01 = parFactP01Mapper.toEntity(parFactP01Dto);
        parFactP01.setCveDoc(clave); 
        ParFactP01 updatedParFactP01 = parFactP01Repository.save(parFactP01);
        ParFactP01Dto updatedParFactP01Dto = parFactP01Mapper.toDto(updatedParFactP01);
        return ResponseEntity.ok(updatedParFactP01Dto);
    }

    @Override
    public ResponseEntity<Void> deleteFactura(String clave) {
        if (!parFactP01Repository.existsById(clave)) {
            return ResponseEntity.notFound().build();
        }
        parFactP01Repository.deleteById(clave);
        return ResponseEntity.noContent().build();
    }

    private void sanitizeDto(ParFactP01Dto dto) {
        // --- Asignar fecha actual a la versión de sincronización ---
        if (dto.getVersionSinc() == null) {
            dto.setVersionSinc(LocalDateTime.now());
        }

        // Cantidades, precios y costos
        if (dto.getCant() == null) dto.setCant(0.0);
        if (dto.getPxs() == null) dto.setPxs(dto.getCant());
        if (dto.getPrec() == null) dto.setPrec(0.0);
        if (dto.getCost() == null) dto.setCost(0.0);
        if (dto.getTotPartida() == null) dto.setTotPartida(0.0);
        if (dto.getPrecNeto() == null) dto.setPrecNeto(0.0);
        if (dto.getPreccimp() == null) dto.setPreccimp(dto.getPrec()*1.16);

        // Impuestos
        if (dto.getImpu1() == null) dto.setImpu1(0.0);
        if (dto.getImpu2() == null) dto.setImpu2(0.0);
        if (dto.getImpu3() == null) dto.setImpu3(0.0);
        if (dto.getImpu4() == null) dto.setImpu4(16.0);
        if (dto.getImpu5() == null) dto.setImpu5(0.0);
        if (dto.getImpu6() == null) dto.setImpu6(0.0);
        if (dto.getImpu7() == null) dto.setImpu7(0.0);
        if (dto.getImpu8() == null) dto.setImpu8(0.0);
        
        // Total de impuestos
        if (dto.getTotimp1() == null) dto.setTotimp1(0.0);
        if (dto.getTotimp2() == null) dto.setTotimp2(0.0);
        if (dto.getTotimp3() == null) dto.setTotimp3(0.0);
        if (dto.getTotimp4() == null) dto.setTotimp4(0.0);
        if (dto.getTotimp5() == null) dto.setTotimp5(0.0);
        if (dto.getTotimp6() == null) dto.setTotimp6(0.0);
        if (dto.getTotimp7() == null) dto.setTotimp7(0.0);
        if (dto.getTotimp8() == null) dto.setTotimp8(0.0);

        // Aplicación de impuestos (Short)
        short defaultShort = 6;
        short defaultShortI = 0;
        if (dto.getImp1Apla() == null) dto.setImp1Apla(defaultShort);
        if (dto.getImp2Apla() == null) dto.setImp2Apla(defaultShort);
        if (dto.getImp3Apla() == null) dto.setImp3Apla(defaultShort);
        if (dto.getImp4Apla() == null) dto.setImp4Apla(defaultShortI);
        if (dto.getImp5Apla() == null) dto.setImp5Apla(defaultShort);
        if (dto.getImp6Apla() == null) dto.setImp6Apla(defaultShort);
        if (dto.getImp7Apla() == null) dto.setImp7Apla(defaultShort);
        if (dto.getImp8Apla() == null) dto.setImp8Apla(defaultShort);
        
        // Descuentos, comisiones y apar
        if (dto.getDesc1() == null) dto.setDesc1(0.0);
        if (dto.getDesc2() == null) dto.setDesc2(0.0);
        if (dto.getDesc3() == null) dto.setDesc3(0.0);
        if (dto.getComi() == null) dto.setComi(0.0);
        if (dto.getApar() == null) dto.setApar(0.0);
        if (dto.getNumAlm() == null) dto.setNumAlm(1);
        if (dto.getPolitApli() == null) dto.setPolitApli("");
        if (dto.getTipCam() == null) dto.setTipCam(1.0);
        if (dto.getUniVenta() == null) dto.setUniVenta("PZ");
        if (dto.getTipoProd() == null) dto.setTipoProd("P");
        if (dto.getCveObs() == null) dto.setCveObs(0);
        if (dto.getRegSerie() == null) dto.setRegSerie(0);
        if (dto.geteLtpd() == null) dto.seteLtpd(0);
        if (dto.getTipoElem() == null) dto.setTipoElem("N");
        if (dto.getNumMov() == null) dto.setNumMov(0);
        if (dto.getManIeps() == null) dto.setManIeps("N");
        if (dto.getAplManImp() == null) dto.setAplManImp(1);
        if (dto.getCuotaIeps() == null) dto.setCuotaIeps(0.0);
        if (dto.getAplManIeps() == null) dto.setAplManIeps("C");
        if (dto.getMtoCuota() == null) dto.setMtoCuota(0.0);
        if (dto.getMtoPorc() == null) dto.setMtoPorc(0.0);
        if (dto.getCveEsq() == null) dto.setCveEsq(1);
        
        // Valores String por defecto
        if (dto.getActInv() == null) dto.setActInv("N");
        if (dto.getImprimir() == null) dto.setImprimir("S");
    }
    
    private String generarSiguienteClave() {
        String ultimaClave = parFactP01Repository.obtenerUltimaClaveDoc();

        if (ultimaClave == null || ultimaClave.trim().isEmpty()) {
            return String.format("%20s", "0000000001");
        }

        try {
            String claveLimpia = ultimaClave.trim();
            long numeroSiguiente = Long.parseLong(claveLimpia) + 1;
            String numeroFormateado = String.format("%010d", numeroSiguiente);
            return String.format("%20s", numeroFormateado);
            
        } catch (NumberFormatException e) {
            throw new RuntimeException("Error al generar la secuencia del documento. Formato inválido: " + ultimaClave);
        }
    }
}