package com.mx.global.project.controller;

import com.mx.global.project.dto.ErrorResponse;
import com.mx.global.project.dto.FacturaDto;
import com.mx.global.project.dto.PedidoRequestDto;
import com.mx.global.project.service.FacturaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.dao.DataIntegrityViolationException;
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
}
