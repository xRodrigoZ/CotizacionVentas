package com.mx.global.project.service;

import com.mx.global.project.dto.BitaDto;
import com.mx.global.project.dto.FacturaDto;
import com.mx.global.project.dto.ErrorResponse;
import com.mx.global.project.dto.ParFactP01Dto;
import com.mx.global.project.dto.PedidoRequestDto;
import com.mx.global.project.entity.Factura;
import com.mx.global.project.mapper.FacturaMapper;
import com.mx.global.project.repository.ClientRepository;
import com.mx.global.project.repository.FacturaRepository;
import com.mx.global.project.repository.VendorRepository;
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
import java.util.UUID;
import org.springframework.beans.BeanUtils;

@Service
@Transactional
public class FacturaServiceImpl implements FacturaService {

    private final FacturaRepository facturaRepository;
    private final FacturaMapper facturaMapper;
    private final ParFactP01Service parFactP01Service;
    private final BitaService bitaService;

    @Override
    public ResponseEntity<FacturaDto> createFactura(FacturaDto facturaDto) {
        sanitizeFactura(facturaDto);
        Factura factura = facturaMapper.toEntity(facturaDto);
        Factura saved = facturaRepository.save(factura);
        facturaRepository.flush();
        return ResponseEntity.ok(facturaMapper.toDto(saved));
    }

    private final ClientRepository clientRepository;
    private final VendorRepository vendedorRepository;

    public FacturaServiceImpl(FacturaRepository facturaRepository,
            FacturaMapper facturaMapper,
            ParFactP01Service parFactP01Service,
            BitaService bitaService,
            ClientRepository clientRepository,
            VendorRepository vendedorRepository) {
        this.facturaRepository = facturaRepository;
        this.facturaMapper = facturaMapper;
        this.parFactP01Service = parFactP01Service;
        this.bitaService = bitaService;
        this.clientRepository = clientRepository;
        this.vendedorRepository = vendedorRepository;
    }

    @Override
    @Transactional
    public ResponseEntity<?> createPedidoCompleto(PedidoRequestDto pedidoRequest) {

        FacturaDto facturaFrontDto = pedidoRequest.getFactura();
        List<ParFactP01Dto> partidasDto = pedidoRequest.getPartidas();
        List<Factura> plantillas = facturaRepository.findByCveDoc("          0000000010");

        if (plantillas.isEmpty()) {
            return ResponseEntity.status(404).body("No se encontró la factura plantilla");
        }

        Factura plantilla = plantillas.get(0);

        String nuevaClaveDoc = generarSiguienteClaveFactura();
        facturaFrontDto.setCveDoc(nuevaClaveDoc);
        try {
            Integer folioNumerico = Integer.parseInt(nuevaClaveDoc.trim());
            facturaFrontDto.setFolio(folioNumerico);
        } catch (NumberFormatException e) {
            facturaFrontDto.setFolio(999999);
        }

        Factura nuevaFactura = new Factura();
        BeanUtils.copyProperties(plantilla, nuevaFactura);

        if (facturaFrontDto.getCveClpv() != null) {
            nuevaFactura.setCveClpv(facturaFrontDto.getCveClpv());

        }
        if (facturaFrontDto.getCveVend() != null) {
            nuevaFactura.setCveVend(facturaFrontDto.getCveVend());
        }
        if (facturaFrontDto.getFechaVen() != null) {
            nuevaFactura.setFechaVen(facturaFrontDto.getFechaVen());
        }
        if (facturaFrontDto.getFechaEnt() != null) {
            nuevaFactura.setFechaEnt(facturaFrontDto.getFechaEnt());
        }
        if (facturaFrontDto.getImporte() != null) {
            nuevaFactura.setImporte(facturaFrontDto.getImporte());
        }
        if (facturaFrontDto.getCanTot() != null) {
            nuevaFactura.setCanTot(facturaFrontDto.getCanTot());
        }
        if (facturaFrontDto.getTipDoc() != null) {
            nuevaFactura.setTipDoc(facturaFrontDto.getTipDoc());
        }
        if (facturaFrontDto.getCondicion() != null) {
            nuevaFactura.setCondicion(facturaFrontDto.getCondicion());
        }
        nuevaFactura.setCveDoc(nuevaClaveDoc);
        nuevaFactura.setFolio(facturaFrontDto.getFolio());
        nuevaFactura.setUuid(UUID.randomUUID().toString().toUpperCase());
        nuevaFactura.setVersionSinc(LocalDateTime.now());

        if (facturaFrontDto.getCveClpv() != null) {
            clientRepository.findById(facturaFrontDto.getCveClpv()).ifPresent(cliente -> {
                nuevaFactura.setUsoCfdi(cliente.getUsoCfdi());
                nuevaFactura.setRegFisc(cliente.getRegFiscal());
            });
        }

        if (facturaFrontDto.getCveVend() != null) {
            vendedorRepository.findById(facturaFrontDto.getCveVend()).ifPresent(vendedor -> {
                nuevaFactura.setComTotPorc(vendedor.getComi());
            });
        }

        Double importeTotal = (nuevaFactura.getImporte() != null) ? nuevaFactura.getImporte() : 0.0;
        String observacionFormateada = generarObservacionBita(nuevaClaveDoc, importeTotal);

        BitaDto nuevaBita = new BitaDto(
                null,
                nuevaFactura.getCveClpv(),
                "_SAE_",
                "    4",
                LocalDateTime.now(),
                (short) 0,
                observacionFormateada,
                "F",
                "SISTEMA"
        );

        ResponseEntity<BitaDto> bitaResponse = bitaService.createBita(nuevaBita);
        if (bitaResponse.getStatusCode().is2xxSuccessful() && bitaResponse.getBody() != null) {
            nuevaFactura.setCveBita(bitaResponse.getBody().getCveBita());
        }

        Factura savedFactura = facturaRepository.save(nuevaFactura);

        int numeroPartida = 1;
        for (ParFactP01Dto partida : partidasDto) {
            partida.setCveDoc(nuevaClaveDoc);
            partida.setNumPar(numeroPartida++);
        }
        parFactP01Service.createPartidasFactura(partidasDto);

        return ResponseEntity.ok(facturaMapper.toDto(savedFactura));
    }

    private String generarObservacionBita(String claveDoc, Double importe) {
        String numeroLimpio = claveDoc.trim();
        // Formato: 20 espacios a la derecha con el número de 10 dígitos
        String numeroPadeado = String.format("%20s", String.format("%010d", Long.parseLong(numeroLimpio)));
        String importeFormateado = String.format("%.5f", (importe != null) ? importe : 0.0);

        return "No. [" + numeroPadeado + " ] $ " + importeFormateado;
    }

    private String generarSiguienteClaveFactura() {
        String ultimaClave = facturaRepository.obtenerUltimaClaveDoc();

        if (ultimaClave == null || ultimaClave.trim().isEmpty()) {
            return String.format("%20s", "0000000001");
        }
        try {
            // Limpia la clave de cualquier formato extraño para el incremento
            String soloNumeros = ultimaClave.replaceAll("[^0-9]", "");
            long numeroSiguiente = Long.parseLong(soloNumeros) + 1;
            return String.format("%20s", String.format("%010d", numeroSiguiente));
        } catch (NumberFormatException e) {
            throw new RuntimeException("Error al generar secuencia en Factura.");
        }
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

        if (dto.getDesTot() == null) {
            dto.setDesTot(0.0);
        }
        if (dto.getVersionSinc() == null) {
            dto.setVersionSinc(LocalDateTime.now());
        }

        if (dto.getFechaEnt() == null) {
            dto.setFechaEnt(dto.getFechaVen());
        }

        if (dto.getCanTot() == null) {
            dto.setCanTot(0.0);
        }

        if (dto.getStatus() == null) {
            dto.setStatus("E");
        }
        if (dto.getTipDoc() == null) {
            dto.setTipDoc("P");
        }
        if (dto.getCondicion() == null) {
            dto.setCondicion("efectivo");
        }

        // Si no se asignó en el paso de bitácora, poner valor por defecto
        if (dto.getCveBita() == null) {
            dto.setCveBita(999999);
        }

        if (dto.getVersionSinc() == null) {
            dto.setVersionSinc(LocalDateTime.now());
        }

        // Fechas y Versiones
        if (dto.getFechaEnt() == null) {
            dto.setFechaEnt(dto.getFechaVen());
        }

        // Importes y Totales
        if (dto.getCanTot() == null) {
            dto.setCanTot(0.0);
        }
        if (dto.getImporte() == null) {
            dto.setImporte(0.0);
        }
        if (dto.getImpTot1() == null) {
            dto.setImpTot1(0.0);
        }
        if (dto.getImpTot2() == null) {
            dto.setImpTot2(0.0);
        }
        if (dto.getImpTot3() == null) {
            dto.setImpTot3(0.0);
        }
        if (dto.getImpTot4() == null) {
            dto.setImpTot4(0.0);
        }
        if (dto.getImpTot5() == null) {
            dto.setImpTot5(0.0);
        }
        if (dto.getImpTot6() == null) {
            dto.setImpTot6(0.0);
        }
        if (dto.getImpTot7() == null) {
            dto.setImpTot7(0.0);
        }
        if (dto.getImpTot8() == null) {
            dto.setImpTot8(0.0);
        }
        if (dto.getComTot() == null) {
            dto.setComTot(0.0);
        }

        // Campos String por defecto
        if (dto.getStatus() == null) {
            dto.setStatus("E"); // E = Emitida/Original (por defecto)
        }
        if (dto.getTipDoc() == null) {
            dto.setTipDoc("P"); // P = Pedido (por defecto)
        }
        if (dto.getCondicion() == null) {
            dto.setCondicion(null);
        }

        if (dto.getDatMostr() == null) {
            dto.setDatMostr(0);
        }
        if (dto.getCvePedi() == null) {
            dto.setCvePedi("");
        }
        if (dto.getCveObs() == null) {
            dto.setCveObs(0);
        }
        if (dto.getNumAlma() == null) {
            dto.setNumAlma(1);
        }
        if (dto.getActCxc() == null) {
            dto.setActCxc("S");
        }
        if (dto.getActCoi() == null) {
            dto.setActCoi("N");
        }
        if (dto.getTipDocE() == null) {
            dto.setTipDocE("O");
        }
        if (dto.getEnlazado() == null) {
            dto.setEnlazado("O");
        }
        if (dto.getNumMoned() == null) {
            dto.setNumMoned(1);
        }
        if (dto.getTipCamb() == null) {
            dto.setTipCamb(1.0);
        }
        if (dto.getNumPagos() == null) {
            dto.setNumPagos(1);
        }
        if (dto.getPrimerPago() == null) {
            dto.setPrimerPago(0.0);
        }
        if (dto.getCtlPol() == null) {
            dto.setCtlPol(0);
        }
        if (dto.getEscfd() == null) {
            dto.setEscfd("N");
        }
        if (dto.getAutoriza() == null) {
            dto.setAutoriza(1);
        }
        if (dto.getSerie() == null) {
            dto.setSerie("");
        }
        if (dto.getFolio() == null) {
            dto.setFolio(999999);
        }
        if (dto.getAutoAnio() == null) {
            dto.setAutoAnio("");
        }
        if (dto.getDatEnvio() == null) {
            dto.setDatEnvio(999999);
        }
        if (dto.getContado() == null) {
            dto.setContado("");
        }
        if (dto.getCveBita() == null) {
            dto.setCveBita(999999);
        }
        dto.setBloq("N");
        dto.setFormaEnvio("I");
        dto.setDesFinPorc(0.0);
        dto.setDesTotPorc(0.0);
        if (dto.getRegFisc() == null) {
            dto.setRegFisc("");
        }
        if (dto.getUsoCfdi() == null) {
            dto.setUsoCfdi("");
        }
        if (dto.getFormaDePagoSat() == null) {
            dto.setFormaDePagoSat("");
        }
        if (dto.getTipFac() == null) {
            dto.setTipFac("P");
        }

        if (dto.getNumCtaPago() == null) {
            dto.setNumCtaPago("");
        }
        if (dto.getTipDocAnt() == null) {
            dto.setTipDocAnt("");
        }
        if (dto.getDocAnt() == null) {
            dto.setDocAnt("");
        }
        if (dto.getDesFin() == null) {
            dto.setDesFin(0.0);
        }

    }

}
