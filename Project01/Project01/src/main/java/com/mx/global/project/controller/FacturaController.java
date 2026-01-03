package com.mx.global.project.controller;

import com.mx.global.project.dto.ErrorResponse;
import com.mx.global.project.dto.FacturaDto;
import com.mx.global.project.service.FacturaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/facturas")
public class FacturaController {

    private final FacturaService facturaService;

    public FacturaController(FacturaService facturaService) {
        this.facturaService = facturaService;
    }

    @PostMapping
    public ResponseEntity<?> createFactura(@RequestBody FacturaDto facturaDto) {
        try {
            return facturaService.createFactura(facturaDto);
        } catch (Exception e) {
            ErrorResponse errorResponse = new ErrorResponse("Error al crear la factura", e.getMessage());
            return ResponseEntity.status(500).body(errorResponse);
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
            return facturaService.deleteFactura(clave);
        } catch (Exception e) {
            ErrorResponse errorResponse = new ErrorResponse("Error al eliminar la factura", e.getMessage());
            return ResponseEntity.status(404).body(errorResponse);
        }
    }
}
