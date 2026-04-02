package com.mx.global.project.controller;

import com.mx.global.project.dto.ErrorResponse;
import com.mx.global.project.dto.FacturaDto;
import com.mx.global.project.dto.PedidoRequestDto;
import com.mx.global.project.entity.Factura;
import com.mx.global.project.service.FacturaService;
import java.util.HashMap;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/api/facturas")
public class FacturaController {

    private final FacturaService facturaService;

    public FacturaController(FacturaService facturaService) {
        this.facturaService = facturaService;
    }

    @PostMapping
    public ResponseEntity<?> createPedidoCompleto(@RequestBody PedidoRequestDto pedidoRequest) {
        try {
            // Llamamos al nuevo método que orquestará ambas tablas
            return facturaService.createPedidoCompleto(pedidoRequest);

        } catch (DataIntegrityViolationException ex) {
            String detalle = ex.getMostSpecificCause().getMessage();
            return ResponseEntity.badRequest().body(
                    new ErrorResponse("Error de integridad de datos", detalle)
            );
        } catch (Exception ex) {
            return ResponseEntity.status(500).body(
                    new ErrorResponse("Error interno al crear el pedido", ex.getMessage())
            );
        }
    }

    @GetMapping
    public ResponseEntity<?> getAllFacturas() {
        try {
            return facturaService.getAllFacturas();
        } catch (Exception e) {
            ErrorResponse errorResponse = new ErrorResponse("Error al obtener las facturas", e.getMessage());
            return ResponseEntity.status(500).body(errorResponse);
        }
    }

    @GetMapping("/{clave}")
    public ResponseEntity<?> getFacturaByClave(@PathVariable String clave) {
        try {
            return facturaService.getFacturaByClave(clave);
        } catch (Exception e) {
            ErrorResponse errorResponse = new ErrorResponse("Factura no encontrada", e.getMessage());
            return ResponseEntity.status(404).body(errorResponse);
        }
    }

    @GetMapping("/vendedor/{cveVend}")
    public ResponseEntity<?> getFacturasByCveVend(@PathVariable String cveVend) {
        try {
            return facturaService.getFacturasByCveVend(cveVend);
        } catch (Exception e) {
            ErrorResponse errorResponse = new ErrorResponse(
                    "Error al obtener facturas por vendedor",
                    e.getMessage()
            );
            return ResponseEntity.status(500).body(errorResponse);
        }
    }

    @GetMapping("/current-week/{cveVend}")
    public ResponseEntity<List<FacturaDto>> getCurrentWeekByVend(
            @PathVariable String cveVend) {

        return facturaService.getFacturasCurrentWeekByVend(cveVend);
    }

    @PutMapping("/{clave}")
    public ResponseEntity<?> updateFactura(@PathVariable String clave, @RequestBody FacturaDto facturaDto) {
        try {
            return facturaService.updateFactura(clave, facturaDto);
        } catch (Exception e) {
            ErrorResponse errorResponse = new ErrorResponse("Error al actualizar la factura", e.getMessage());
            return ResponseEntity.status(500).body(errorResponse);
        }
    }

    @DeleteMapping("/{clave}")
    public ResponseEntity<?> deleteFactura(@PathVariable String clave) {
        try {
            facturaService.eliminarPedido(clave);

            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            e.printStackTrace();

            ErrorResponse errorResponse = new ErrorResponse("Error al eliminar la factura", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    @GetMapping("/facturaC")

    public Page<Map<String, Object>> obtenerFacturas(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        return facturaService.obtenerPedidos(pageable);
    }

    @GetMapping("/buscarPedido")
    public Map<String, Object> buscarPorPedido(@RequestParam String pedido) {
        List<Map<String, Object>> facturas = facturaService.buscarPorPedido(pedido);

        Map<String, Object> response = new HashMap<>();
        response.put("content", facturas);
        response.put("number", 0); // no hay paginación
        response.put("totalPages", 1);

        return response;
    }

    @GetMapping("/buscarPedidoC")
    public Map<String, Object> buscarPorPedidoC(@RequestParam String pedido) {
        return facturaService.buscarPedidoConPartidas(pedido);
    }

    @GetMapping("/buscarCliente")
    public Map<String, Object> buscarPorCliente(@RequestParam String cliente) {
        List<Map<String, Object>> facturas = facturaService.buscarPorCliente(cliente);

        Map<String, Object> response = new HashMap<>();
        response.put("content", facturas);
        response.put("number", 0); // no hay paginación
        response.put("totalPages", 1);

        return response;
    }

    @PutMapping("/pedido/{cveDoc}")
    public ResponseEntity<?> actualizarPedidoCompleto(
            @PathVariable String cveDoc,
            @RequestBody PedidoRequestDto pedidoRequest
    ) {

        facturaService.actualizarPedidoCompleto(cveDoc, pedidoRequest);
        return ResponseEntity.ok().body("Pedido actualizado correctamente");
    }

    @PostMapping("/asignar-cliente")
    public ResponseEntity<?> asignarCliente(@RequestBody AsignarClienteRequest request) {

        boolean actualizado = facturaService.asignarClienteAFactura(
                request.getCveDoc(),
                request.getCveCliente()
        );

        if (actualizado) {
            return ResponseEntity.ok(Map.of(
                    "mensaje", "Cliente asignado correctamente"
            ));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                    "mensaje", "No se encontró la factura con la clave proporcionada"
            ));
        }
    }

    @PutMapping("/actualizarTotales")
    public ResponseEntity<?> actualizarTotales(
            @RequestParam String cveDoc,
            @RequestParam Double subtotal,
            @RequestParam Double iva,
            @RequestParam Double total
    ) {

        facturaService.actualizarTotalesFactura(cveDoc, subtotal, iva, total);

        return ResponseEntity.ok("Factura actualizada");
    }

    public static class AsignarClienteRequest {

        private String cveDoc;
        private String cveCliente;

        public String getCveDoc() {
            return cveDoc;
        }

        public void setCveDoc(String cveDoc) {
            this.cveDoc = cveDoc;
        }

        public String getCveCliente() {
            return cveCliente;
        }

        public void setCveCliente(String cveCliente) {
            this.cveCliente = cveCliente;
        }
    }
}
