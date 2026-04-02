package com.mx.global.project.service;

import com.mx.global.project.dto.BitaDto;
import com.mx.global.project.dto.DoctosigfDto;
import com.mx.global.project.dto.FacturaDto;
import com.mx.global.project.dto.ErrorResponse;
import com.mx.global.project.dto.ParFactP01Dto;
import com.mx.global.project.dto.PedidoRequestDto;
import com.mx.global.project.entity.Factura;
import com.mx.global.project.mapper.FacturaMapper;
import com.mx.global.project.repository.ArticuloRepository;
import com.mx.global.project.repository.ClientRepository;
import com.mx.global.project.repository.FacturaRepository;
import com.mx.global.project.repository.ParFactP01Repository;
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
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.support.TransactionTemplate;

@Service
public class FacturaServiceImpl implements FacturaService {

    private final FacturaRepository facturaRepository;
    private final ParFactP01Repository parFactP01Repository;

    private final FacturaMapper facturaMapper;
    private final ParFactP01Service parFactP01Service;
    private final BitaService bitaService;
    private final ObsDocf01Service obsService;
    private final DoctosigfService doctosigfService;
    private final ClientRepository clientRepository;
    private final ArticuloRepository articuloRepository;
    private final VendorRepository vendedorRepository;

    private final TransactionTemplate transactionTemplate;

    public FacturaServiceImpl(FacturaRepository facturaRepository,
            FacturaMapper facturaMapper,
            ParFactP01Service parFactP01Service,
            BitaService bitaService,
            ClientRepository clientRepository,
            VendorRepository vendedorRepository,
            ObsDocf01Service obsService,
            DoctosigfService doctosigfService, TransactionTemplate trans, ParFactP01Repository par,
            ArticuloRepository articulo) { // Añadido al constructor
        this.facturaRepository = facturaRepository;
        this.facturaMapper = facturaMapper;
        this.parFactP01Service = parFactP01Service;
        this.bitaService = bitaService;
        this.clientRepository = clientRepository;
        this.vendedorRepository = vendedorRepository;
        this.obsService = obsService;
        this.doctosigfService = doctosigfService;
        this.transactionTemplate = trans;
        this.parFactP01Repository = par;
        this.articuloRepository = articulo;
    }

    public Page<Map<String, Object>> obtenerPedidos(Pageable pageable) {
        return facturaRepository.obtenerFacturas(pageable);
    }

    @Override
    public List<Map<String, Object>> buscarPorPedido(String pedido) {
        return facturaRepository.buscarPorPedido(pedido);
    }

    @Override
    public List<Map<String, Object>> buscarPorCliente(String nombreCliente) {
        return facturaRepository.buscarPorCliente(nombreCliente);
    }

    @Transactional
    public void actualizarTotalesFactura(String cveDoc, Double subtotal, Double iva, Double total) {
        int filas = facturaRepository.actualizarTotalesFactura(
                subtotal,
                iva,
                total,
                cveDoc
        );
        if (filas == 0) {
            throw new RuntimeException("No se encontro la factura con CVE_DOC: " + cveDoc);
        }
    }

    @Override
    @Transactional
    public boolean asignarClienteAFactura(String cveDoc, String cveCliente) {
        int actualizados = facturaRepository.actualizarCliente(cveCliente, cveDoc);
        return actualizados > 0;
    }

    @Override
    public ResponseEntity<?> actualizarPedidoCompleto(String cveDoc, PedidoRequestDto pedidoRequest) {

        FacturaDto facturaDto = pedidoRequest.getFactura();
        List<ParFactP01Dto> partidasDto = pedidoRequest.getPartidas();

        facturaDto.setCveDoc(cveDoc);

        // ---------------------------------------------------------
        // BLOQUE 0: Obtener partidas actuales para ajustar inventario
        // ---------------------------------------------------------
        List<Object[]> partidasActuales = parFactP01Repository.obtenerPartidasPedido(cveDoc);

        // ---------------------------------------------------------
        // BLOQUE 1: Restar pendientes de surtir del inventario actual
        // ---------------------------------------------------------
        transactionTemplate.execute(status -> {

            for (Object[] row : partidasActuales) {

                String cveArt = (String) row[0];
                Double cant = ((Number) row[1]).doubleValue();

                articuloRepository.actualizarClaveArticulo(-cant, cveArt);
            }

            return null;
        });

        // ---------------------------------------------------------
        // BLOQUE 2: Eliminar partidas existentes
        // ---------------------------------------------------------
        transactionTemplate.execute(status -> {
            parFactP01Repository.eliminarPartidasFactura(cveDoc);
            parFactP01Repository.flush();
            return null;
        });

        // ---------------------------------------------------------
        // BLOQUE 3: Insertar nuevas partidas
        // ---------------------------------------------------------
        transactionTemplate.execute(status -> {

            int numeroPartida = 1;

            String cveDocReal = facturaRepository.obtenerCveDocReal(cveDoc);

            for (ParFactP01Dto p : partidasDto) {

                p.setCveDoc(cveDocReal);
                p.setNumPar(numeroPartida++);

            }

            parFactP01Service.createPartidasFactura(partidasDto);

            return null;
        });
        // ---------------------------------------------------------
        // BLOQUE 5: Actualizar totales de la factura
        // ---------------------------------------------------------
        transactionTemplate.execute(status -> {

            facturaRepository.actualizarTotalesFactura(
                    facturaDto.getCanTot(),
                    facturaDto.getImpTot4(),
                    facturaDto.getImporte(),
                    cveDoc
            );

            facturaRepository.flush();

            return null;
        });

        // ---------------------------------------------------------
        // BLOQUE 6: Liberar bloqueo del documento
        // ---------------------------------------------------------
        transactionTemplate.execute(status -> {

            facturaRepository.liberarBloqueoDocumento(cveDoc);
            facturaRepository.flush();

            return null;
        });

        return ResponseEntity.ok().build();
    }

    @Override
    public Map<String, Object> buscarPedidoConPartidas(String pedido) {

        List<Object[]> resultado = facturaRepository.buscarPedidoConPartidas(pedido);

        Map<String, Object> factura = new HashMap<>();
        List<Map<String, Object>> partidas = new ArrayList<>();

        for (Object[] row : resultado) {

            if (factura.isEmpty()) {
                factura.put("cveDoc", row[0]);
                factura.put("fechaDoc", row[1]);
                factura.put("total", row[2]);
                factura.put("nombreCliente", row[3]);
            }

            if (row[4] != null) {

                Map<String, Object> partida = new HashMap<>();

                partida.put("cveArt", row[5]);
                partida.put("descrArt", row[6]);
                partida.put("cant", row[7]);
                partida.put("totPartida", row[8]);

                partidas.add(partida);
            }
        }

        Map<String, Object> response = new HashMap<>();

        response.put("factura", factura);
        response.put("partidas", partidas);

        return response;
    }

    @Override
    public ResponseEntity<FacturaDto> createFactura(FacturaDto facturaDto) {
        sanitizeFactura(facturaDto);
        Factura factura = facturaMapper.toEntity(facturaDto);
        Factura saved = facturaRepository.save(factura);
        facturaRepository.flush();
        facturaRepository.liberarBloqueoDocumento(saved.getCveDoc());
        facturaRepository.flush();
        return ResponseEntity.ok(facturaMapper.toDto(saved));
    }

//
//    @Override
//    public ResponseEntity<?> createPedidoCompleto(PedidoRequestDto pedidoRequest) {
//
//        FacturaDto facturaDto = pedidoRequest.getFactura();
//        List<ParFactP01Dto> partidasDto = pedidoRequest.getPartidas();
//
//        // 1. Generar la clave y extraer el FOLIO numérico
//        String nuevaClaveDoc = generarSiguienteClaveFactura();
//        facturaDto.setCveDoc(nuevaClaveDoc);
//        
//        Integer folioNumerico = Integer.parseInt(nuevaClaveDoc.trim());
//        facturaDto.setFolio(folioNumerico);
//
//        // 2. Traer datos adicionales del Cliente
//        clientRepository.findById(facturaDto.getCveClpv()).ifPresent(cliente -> {
//            facturaDto.setUsoCfdi(cliente.getUsoCfdi()); 
//            facturaDto.setRegFisc(cliente.getRegFiscal());
//        });
//
//        // 3. Traer datos del Vendedor
//        if (facturaDto.getCveVend() != null) {
//            vendedorRepository.findById(facturaDto.getCveVend()).ifPresent(vendedor -> {
//                facturaDto.setComTotPorc(vendedor.getComi());
//            });
//        }
//
//        // 4. Procesar Observaciones
//        Integer cveObsGenerada = obsService.saveObservacion(pedidoRequest.getObservacionesTexto());
//        facturaDto.setCveObs(cveObsGenerada);
//
//        // 5. Calcular importe total y generar Bitácora
//        Double importeTotal = (facturaDto.getImporte() != null) ? facturaDto.getImporte() : 0.0;
//        String observacionFormateada = generarObservacionBita(nuevaClaveDoc, importeTotal);
//
//        BitaDto nuevaBita = new BitaDto(
//            null, 
//            facturaDto.getCveClpv(), 
//            "_SAE_", 
//            "    4", 
//            LocalDateTime.now(), 
//            (short) 0, 
//            observacionFormateada, 
//            "F", 
//            "SISTEMA"
//        );
//
//        ResponseEntity<BitaDto> bitaResponse = bitaService.createBita(nuevaBita);
//        if (bitaResponse.getStatusCode().is2xxSuccessful() && bitaResponse.getBody() != null) {
//            facturaDto.setCveBita(bitaResponse.getBody().getCveBita());
//        }
//
//        // 6. Sanitizar y guardar la Factura
//        sanitizeFactura(facturaDto);
//        LocalDateTime fechaEspecifica = LocalDate.now().atStartOfDay();
//
//        facturaDto.setFechaDoc(fechaEspecifica);
//        Factura facturaEntity = facturaMapper.toEntity(facturaDto);
//        Factura savedFactura = facturaRepository.save(facturaEntity);
//
//        // 7. Guardar Partidas
//        int numeroPartida = 1;
//        for (ParFactP01Dto partida : partidasDto) {
//            partida.setCveDoc(nuevaClaveDoc); 
//            partida.setNumPar(numeroPartida++);
//        }
//        parFactP01Service.createPartidasFactura(partidasDto);
//
//        // --- 8. NUEVO: Crear Enlaces en DOCTOSIGF ---
//        // Solo aplica si este documento se originó a partir de otro (ej. de Cotización a Pedido)
//        if (facturaDto.getDocAnt() != null && !facturaDto.getDocAnt().trim().isEmpty()) {
//            
//            List<DoctosigfDto> enlaces = new ArrayList<>();
//            
//            for (ParFactP01Dto partida : partidasDto) {
//                DoctosigfDto enlace = new DoctosigfDto();
//                
//                // Datos del Origen
//                enlace.setTipoDoc(facturaDto.getTipDocAnt()); // Ej. 'C'
//                enlace.setCveDoc(facturaDto.getDocAnt());     // Ej. '    0000000015'
//                enlace.setPartida(partida.getNumPar());       // Asumiendo relación 1:1 en los renglones
//                
//                // Datos del Destino (El documento que estamos creando)
//                enlace.setTipoDocE(facturaDto.getTipDoc());   // Ej. 'P'
//                enlace.setCveDocE(nuevaClaveDoc);             // Ej. '    0000000016'
//                enlace.setPartE(partida.getNumPar());         // Renglón actual
//                
//                // Configuración SAE
//                enlace.setAntSig("S"); // 'S' de Siguiente (trazabilidad hacia adelante)
//                enlace.setCantE(partida.getCant() != null ? partida.getCant() : 0.0);
//                
//                enlaces.add(enlace);
//            }
//            
//            doctosigfService.createEnlacesBatch(enlaces);
//        }
//
//        return ResponseEntity.ok(facturaMapper.toDto(savedFactura));
//    }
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
    public ResponseEntity<?> createPedidoCompleto(PedidoRequestDto pedidoRequest) {
        FacturaDto facturaDto = pedidoRequest.getFactura();
        List<ParFactP01Dto> partidasDto = pedidoRequest.getPartidas();

        // 1. Lecturas (No requieren transacción de escritura)
        String nuevaClaveDoc = generarSiguienteClaveFactura();
        facturaDto.setCveDoc(nuevaClaveDoc);
        facturaDto.setFolio(Integer.parseInt(nuevaClaveDoc.trim()));

        clientRepository.findById(facturaDto.getCveClpv()).ifPresent(c -> {
            facturaDto.setUsoCfdi(c.getUsoCfdi());
            facturaDto.setRegFisc(c.getRegFiscal());
        });

        if (facturaDto.getCveVend() != null) {
            vendedorRepository.findById(facturaDto.getCveVend()).ifPresent(v -> {
                facturaDto.setComTotPorc(v.getComi());
                if (partidasDto != null) {
                    for (ParFactP01Dto p : partidasDto) {
                        p.setComi(v.getComi());
                    }
                }
            });
        }

        // ---------------------------------------------------------
        // BLOQUE 1: Observaciones (COMMIT INDEPENDIENTE)
        // ---------------------------------------------------------
        Integer cveObs = transactionTemplate.execute(status -> {
            return obsService.saveObservacion(pedidoRequest.getObservacionesTexto());
        });
        facturaDto.setCveObs(cveObs);

        // ---------------------------------------------------------
        // BLOQUE 2: Bitácora (COMMIT INDEPENDIENTE)
        // ---------------------------------------------------------
        transactionTemplate.execute(status -> {
            Double importeTotal = (facturaDto.getImporte() != null) ? facturaDto.getImporte() : 0.0;
            BitaDto nuevaBita = new BitaDto(null, facturaDto.getCveClpv(), "_SAE_", "    4",
                    LocalDateTime.now(), (short) 0,
                    generarObservacionBita(nuevaClaveDoc, importeTotal), "F", "SISTEMA");

            ResponseEntity<BitaDto> bitaResp = bitaService.createBita(nuevaBita);
            if (bitaResp.getBody() != null) {
                facturaDto.setCveBita(bitaResp.getBody().getCveBita());
            }
            return null;
        });

        // ---------------------------------------------------------
        // BLOQUE 3: Factura (COMMIT INDEPENDIENTE - Libera FACTP01)
        // ---------------------------------------------------------
        Factura savedFactura = transactionTemplate.execute(status -> {
            sanitizeFactura(facturaDto);
            facturaDto.setFechaDoc(LocalDate.now().atStartOfDay());
            Factura entity = facturaMapper.toEntity(facturaDto);
            Factura saved = facturaRepository.save(entity);
            facturaRepository.flush();
            return saved;
        });

        // ---------------------------------------------------------
        // BLOQUE 4: Partidas (COMMIT INDEPENDIENTE - Libera PARFACTP01)
        // ---------------------------------------------------------
        transactionTemplate.execute(status -> {
            int numeroPartida = 1;
            for (ParFactP01Dto p : partidasDto) {
                p.setCveDoc(nuevaClaveDoc);
                p.setNumPar(numeroPartida++);
            }
            parFactP01Service.createPartidasFactura(partidasDto);
            return null;
        });

        transactionTemplate.execute(status -> {
            facturaRepository.liberarBloqueoDocumento(nuevaClaveDoc);
            facturaRepository.flush();
            return null;
        });

        // ---------------------------------------------------------
        // BLOQUE 5: Enlaces (COMMIT INDEPENDIENTE - Libera DOCTOSIGF)
        // ---------------------------------------------------------
//        if (facturaDto.getDocAnt() != null && !facturaDto.getDocAnt().trim().isEmpty()) {
//            transactionTemplate.execute(status -> {
//                List<DoctosigfDto> enlaces = new ArrayList<>();
//                for (ParFactP01Dto p : partidasDto) {
//                    DoctosigfDto e = new DoctosigfDto();
//                    e.setTipoDoc(facturaDto.getTipDocAnt());
//                    e.setCveDoc(facturaDto.getDocAnt());
//                    e.setPartida(p.getNumPar());
//                    e.setTipoDocE(facturaDto.getTipDoc());
//                    e.setCveDocE(nuevaClaveDoc);
//                    e.setPartE(p.getNumPar());
//                    e.setAntSig("S");
//                    e.setCantE(p.getCant() != null ? p.getCant() : 0.0);
//                    enlaces.add(e);
//                }
//                doctosigfService.createEnlacesBatch(enlaces);
//                return null;
//            });
//        }
        return ResponseEntity.ok(facturaMapper.toDto(savedFactura));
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
    public ResponseEntity<FacturaDto> actualizarPedido(String claveDoc, PedidoRequestDto pedidoRequest) {

        FacturaDto facturaDto = pedidoRequest.getFactura();
        List<ParFactP01Dto> partidasDto = pedidoRequest.getPartidas();

        // 1️Obtener la factura existente
        Factura facturaExistente = facturaRepository.findById(claveDoc)
                .orElseThrow(() -> new RuntimeException("Factura no encontrada"));

        // ---------------------------------------------------------
        // 2️Actualizar solo lo que venga en el request
        // ---------------------------------------------------------
        transactionTemplate.execute(status -> {

            // Actualizar cliente y datos fiscales si vienen
            if (facturaDto.getCveClpv() != null) {
                clientRepository.findById(facturaDto.getCveClpv()).ifPresent(c -> {
                    facturaExistente.setCveClpv(c.getClave());
                    facturaExistente.setUsoCfdi(c.getUsoCfdi());
                    facturaExistente.setRegFisc(c.getRegFiscal());
                });
            }

            // Actualizar totales y campos opcionales si vienen
            if (facturaDto.getCanTot() != null) {
                facturaExistente.setCanTot(facturaDto.getCanTot());
            }
            if (facturaDto.getImporte() != null) {
                facturaExistente.setImporte(facturaDto.getImporte());
            }
            if (facturaDto.getDesTot() != null) {
                facturaExistente.setDesTot(facturaDto.getDesTot());
            }
            if (facturaDto.getDesFin() != null) {
                facturaExistente.setDesFin(facturaDto.getDesFin());
            }
            if (facturaDto.getComTot() != null) {
                facturaExistente.setComTot(facturaDto.getComTot());
            }

            // Actualizar fechas si vienen
            if (facturaDto.getFechaEnt() != null) {
                facturaExistente.setFechaEnt(facturaDto.getFechaEnt());
            }
            if (facturaDto.getFechaVen() != null) {
                facturaExistente.setFechaVen(facturaDto.getFechaVen());
            }

            // Observaciones
            if (pedidoRequest.getObservacionesTexto() != null) {
                Integer cveObs = obsService.saveObservacion(pedidoRequest.getObservacionesTexto());
                facturaExistente.setCveObs(cveObs);
            }

            // Guardar cambios en la factura
            facturaRepository.save(facturaExistente);
            facturaRepository.flush();

            return null;
        });

        // ---------------------------------------------------------
        // 3️Insertar nueva bitácora
        // ---------------------------------------------------------
        transactionTemplate.execute(status -> {
            Double importeTotal = (facturaDto.getImporte() != null) ? facturaDto.getImporte() : facturaExistente.getImporte();
            BitaDto nuevaBita = new BitaDto(null, facturaExistente.getCveClpv(), "_SAE_", "    4",
                    LocalDateTime.now(), (short) 0,
                    generarObservacionBita(facturaExistente.getCveDoc(), importeTotal), "F", "SISTEMA");

            ResponseEntity<BitaDto> bitaResp = bitaService.createBita(nuevaBita);
            if (bitaResp.getBody() != null) {
                facturaExistente.setCveBita(bitaResp.getBody().getCveBita());
                facturaRepository.save(facturaExistente);
            }
            return null;
        });

        // ---------------------------------------------------------
        // 4️Actualizar partidas si vienen
        // ---------------------------------------------------------
        if (partidasDto != null && !partidasDto.isEmpty()) {
            transactionTemplate.execute(status -> {
                for (ParFactP01Dto p : partidasDto) {
                    p.setCveDoc(claveDoc);

                    parFactP01Service.updatePartida(p);
                }
                return null;
            });
        }

        return ResponseEntity.ok(facturaMapper.toDto(facturaExistente));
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
        facturaRepository.flush();
        facturaRepository.liberarBloqueoDocumento(clave);
        facturaRepository.flush();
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
            dto.setStatus("O");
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
            dto.setStatus("O"); // O = Original (valor esperado por SAE)
        }
        if (dto.getTipDoc() == null) {
            dto.setTipDoc("P"); // P = Pedido (por defecto)
        }
        if (dto.getCondicion() == null) {
            dto.setCondicion("efectivo");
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

    @Transactional
    @Override
    public void eliminarPedido(String cveDoc) {

        Optional<Map<String, Object>> factura = facturaRepository.findFacturaData(cveDoc);

        if (factura.isPresent()) {

            List<Object[]> partidas = facturaRepository.obtenerPartidasFactura(cveDoc);

            for (Object[] row : partidas) {

                String cveArt = (String) row[0];
                Double cant = ((Number) row[1]).doubleValue();

                articuloRepository.actualizarClaveArticulo(-cant, cveArt);
            }

            facturaRepository.deleteBita(cveDoc);
            facturaRepository.deleteObs(cveDoc);
            facturaRepository.deleteParFact(cveDoc);
            facturaRepository.deleteFact(cveDoc);

            System.out.println("Eliminacion completada con exito para: " + cveDoc);

        } else {
            System.out.println("No se encontro la factura " + cveDoc + " para eliminar.");
        }
    }

}
