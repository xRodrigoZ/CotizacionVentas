package com.mx.global.project.service;

import com.mx.global.project.dto.FacturaDto;
import com.mx.global.project.dto.ErrorResponse;
import com.mx.global.project.dto.ParFactP01Dto;
import com.mx.global.project.dto.PedidoRequestDto;
import com.mx.global.project.entity.Factura;
import com.mx.global.project.mapper.FacturaMapper;
import com.mx.global.project.repository.FacturaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.time.*;
import java.time.DayOfWeek;
import javax.transaction.Transactional;
import java.time.temporal.TemporalAdjusters;
import java.time.format.DateTimeFormatter; // Importación añadida para el formato de fecha

@Service
@Transactional
public class FacturaServiceImpl implements FacturaService {

    private final FacturaRepository facturaRepository;
    private final FacturaMapper facturaMapper;
    private final ParFactP01Service parFactP01Service;

    public FacturaServiceImpl(FacturaRepository facturaRepository, 
                              FacturaMapper facturaMapper,
                              ParFactP01Service parFactP01Service) {
        this.facturaRepository = facturaRepository;
        this.facturaMapper = facturaMapper;
        this.parFactP01Service = parFactP01Service;
    }

    @Override
    public ResponseEntity<FacturaDto> createFactura(FacturaDto facturaDto) {
        sanitizeFactura(facturaDto);
        Factura factura = facturaMapper.toEntity(facturaDto);
        Factura saved = facturaRepository.save(factura);
        facturaRepository.flush(); 
        return ResponseEntity.ok(facturaMapper.toDto(saved));
    }

    @Override
    public ResponseEntity<?> createPedidoCompleto(PedidoRequestDto pedidoRequest) {
        
        FacturaDto facturaDto = pedidoRequest.getFactura();
        List<ParFactP01Dto> partidasDto = pedidoRequest.getPartidas();

        // 1. Generar la secuencia oficial del folio basada en FACTP01
        String nuevaClaveDoc = generarSiguienteClaveFactura();
        facturaDto.setCveDoc(nuevaClaveDoc);
        
        // 2. Sanitizar datos de la cabecera
        sanitizeFactura(facturaDto);
        
        // 3. Guardar la cabecera (FACTP01)
        Factura facturaEntity = facturaMapper.toEntity(facturaDto);
        Factura savedFactura = facturaRepository.save(facturaEntity);
        FacturaDto savedFacturaDto = facturaMapper.toDto(savedFactura);

        // 4. Preparar las partidas enlazándolas con la cabecera
        int numeroPartida = 1;
        for (ParFactP01Dto partida : partidasDto) {
            partida.setCveDoc(nuevaClaveDoc); 
            partida.setNumPar(numeroPartida++);
        }
        
        // 5. Llamamos al servicio de partidas para guardarlas
        parFactP01Service.createPartidasFactura(partidasDto);

        return ResponseEntity.ok(savedFacturaDto);
    }

    @Override
    public ResponseEntity<List<FacturaDto>> getAllFacturas() {
        List<Factura> facturas = facturaRepository.findAll();
        List<FacturaDto> facturaDtos = facturas.stream()
                .map(facturaMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(facturaDtos);
    }

    @Override
    public ResponseEntity<FacturaDto> getFacturaByClave(String clave) {
        Optional<Factura> factura = facturaRepository.findById(clave);
        return factura.map(value -> ResponseEntity.ok(facturaMapper.toDto(value)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<?> getFacturasByCveVend(String cveVend) {
        List<Factura> facturas = facturaRepository.findByCveVend(cveVend);
    
        if (facturas.isEmpty()) {
            return ResponseEntity.status(404).body(
                    new ErrorResponse("No se encontraron facturas para el vendedor", cveVend)
            );
        }
    
        return ResponseEntity.ok(facturas);
    }

    @Override
    public ResponseEntity<List<FacturaDto>> getFacturasCurrentWeekByVend(String cveVend) {
        LocalDate today = ZonedDateTime
                .now(ZoneId.of("America/Mexico_City"))
                .toLocalDate();
    
        LocalDateTime startOfWeek = today
                .with(TemporalAdjusters.previousOrSame(DayOfWeek.TUESDAY))
                .atStartOfDay();
    
        LocalDateTime endOfWeek = today
                .with(TemporalAdjusters.nextOrSame(DayOfWeek.MONDAY))
                .atTime(LocalTime.MAX);
    
        List<Factura> facturas = facturaRepository
                .findByCveVendAndFechaElabBetween(cveVend, startOfWeek, endOfWeek);
    
        List<FacturaDto> dtos = facturas.stream()
                .map(facturaMapper::toDto)
                .toList();
    
        return ResponseEntity.ok(dtos);
    }

    @Override
    public ResponseEntity<FacturaDto> updateFactura(String clave, FacturaDto facturaDto) {
        if (!facturaRepository.existsById(clave)) {
            return ResponseEntity.notFound().build();
        }
        sanitizeFactura(facturaDto);
        Factura factura = facturaMapper.toEntity(facturaDto);
        factura.setCveDoc(clave);
        Factura updatedFactura = facturaRepository.save(factura);
        FacturaDto updatedFacturaDto = facturaMapper.toDto(updatedFactura);
        return ResponseEntity.ok(updatedFacturaDto);
    }

    @Override
    public ResponseEntity<Void> deleteFactura(String clave) {
        if (!facturaRepository.existsById(clave)) {
            return ResponseEntity.notFound().build();
        }
        facturaRepository.deleteById(clave);
        return ResponseEntity.noContent().build();
    }


    // --- Métodos privados ---
    
    private void sanitizeFactura(FacturaDto dto) {
        // Generar la fecha y hora actual en el formato requerido para VERSION SINC
        if (dto.getVersionSinc() == null) {
            dto.setVersionSinc(LocalDateTime.now());
        }

        // Fechas y Versiones
        if (dto.getFechaEnt() == null) dto.setFechaEnt(dto.getFechaVen());

        // Importes y Totales
        if (dto.getCanTot() == null) dto.setCanTot(0.0);
        if (dto.getImporte() == null) dto.setImporte(0.0);
        if (dto.getImpTot1() == null) dto.setImpTot1(0.0);
        if (dto.getImpTot2() == null) dto.setImpTot2(0.0);
        if (dto.getImpTot3() == null) dto.setImpTot3(0.0);
        if (dto.getImpTot4() == null) dto.setImpTot4(0.0);
        if (dto.getImpTot5() == null) dto.setImpTot5(0.0);
        if (dto.getImpTot6() == null) dto.setImpTot6(0.0);
        if (dto.getImpTot7() == null) dto.setImpTot7(0.0);
        if (dto.getImpTot8() == null) dto.setImpTot8(0.0);
        if (dto.getComTot() == null) dto.setComTot(0.0);

        // Campos String por defecto
        if (dto.getStatus() == null) dto.setStatus("E"); // E = Emitida/Original (por defecto)
        if (dto.getTipDoc() == null) dto.setTipDoc("P"); // P = Pedido (por defecto)
        if (dto.getCondicion() == null) dto.setCondicion("efectivo");
        
        if (dto.getDatMostr() == null) dto.setDatMostr(0);
        if (dto.getCvePedi() == null) dto.setCvePedi("");
        if (dto.getCveObs() == null) dto.setCveObs(0);
        if (dto.getNumAlma()== null) dto.setNumAlma(1);
        if (dto.getActCxc()== null) dto.setActCxc("S");
        if (dto.getActCoi()== null) dto.setActCoi("N");
        if (dto.getTipDocE() == null) dto.setTipDocE("O");
        if (dto.getEnlazado() == null) dto.setEnlazado("O");
        if (dto.getNumMoned() == null) dto.setNumMoned(1);
        if (dto.getTipCamb() == null) dto.setTipCamb(1.0);
        if (dto.getNumPagos() == null) dto.setNumPagos(1);
        if (dto.getPrimerPago() == null ) dto.setPrimerPago(0.0);
        if (dto.getCtlPol() == null) dto.setCtlPol(0);
        if (dto.getEscfd() == null) dto.setEscfd("N");
        if (dto.getAutoriza() == null) dto.setAutoriza(1);
        if (dto.getSerie() == null) dto.setSerie("");
        if (dto.getFolio() == null) dto.setFolio(999999);
        if (dto.getAutoAnio() == null) dto.setAutoAnio("");
        if (dto.getDatEnvio() == null) dto.setDatEnvio(999999);
        if (dto.getContado()== null) dto.setContado("");
        if (dto.getCveBita()== null) dto.setCveBita(999999);
        dto.setBloq("N");
        dto.setFormaEnvio("A");
        dto.setDesFinPorc(0.0);
        dto.setDesTotPorc(0.0);
        if (dto.getDesFin() == null) dto.setDesFin(0.0);
        
        
        // ... Agrega otros campos específicos de FACTP01 que necesiten validación ...
    }

    private String generarSiguienteClaveFactura() {
        String ultimaClave = facturaRepository.obtenerUltimaClaveDoc();

        if (ultimaClave == null || ultimaClave.trim().isEmpty()) {
            return String.format("%20s", "0000000001");
        }
        try {
            long numeroSiguiente = Long.parseLong(ultimaClave.trim()) + 1;
            return String.format("%20s", String.format("%010d", numeroSiguiente));
        } catch (NumberFormatException e) {
            throw new RuntimeException("Error al generar secuencia en Factura. Formato inválido.");
        }
    }
}