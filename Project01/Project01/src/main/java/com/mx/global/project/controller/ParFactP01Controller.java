package com.mx.global.project.controller;

import com.mx.global.project.dto.ErrorResponse;
import com.mx.global.project.dto.ParFactP01Dto;
import com.mx.global.project.service.ArticuloService;
import com.mx.global.project.service.ParFactP01Service;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/parfactp01")
public class ParFactP01Controller {

    private final ParFactP01Service parFactP01Service;
    private final ArticuloService articuloService;

    public ParFactP01Controller(ParFactP01Service parFactP01Service, ArticuloService articuloService) {
        this.parFactP01Service = parFactP01Service;
        this.articuloService = articuloService;
    }

    @PostMapping
    public ResponseEntity<?> createFactura(@RequestBody ParFactP01Dto parFactP01Dto) {
        try {
            System.out.println("Actualizando klakldklasdjaio");
            articuloService.updatePendiente(parFactP01Dto.getCant(), parFactP01Dto.getCveArt());
            return parFactP01Service.createFactura(parFactP01Dto);
        } catch (Exception e) {
            ErrorResponse errorResponse = new ErrorResponse("Error al crear la factura", e.getMessage());
            return ResponseEntity.status(500).body(errorResponse);
            
        }
    }

    @GetMapping
    public ResponseEntity<?> getAllFacturas() {
        try {
            return parFactP01Service.getAllFacturas();
        } catch (Exception e) {
            ErrorResponse errorResponse = new ErrorResponse("Error al obtener las facturas", e.getMessage());
            return ResponseEntity.status(500).body(errorResponse);
        }
    }

    @GetMapping("/{clave}")
    public ResponseEntity<?> getFacturaByClave(@PathVariable String clave) {
        try {
            return parFactP01Service.getFacturaByClave(clave);
        } catch (Exception e) {
            ErrorResponse errorResponse = new ErrorResponse("Factura no encontrada con la clave: " + clave, e.getMessage());
            return ResponseEntity.status(404).body(errorResponse);
        }
    }

    @PutMapping("/{clave}")
    public ResponseEntity<?> updateFactura(@PathVariable String clave, @RequestBody ParFactP01Dto parFactP01Dto) {
        try {
            return parFactP01Service.updateFactura(clave, parFactP01Dto);
        } catch (Exception e) {
            ErrorResponse errorResponse = new ErrorResponse("Error al actualizar la factura con la clave: " + clave, e.getMessage());
            return ResponseEntity.status(500).body(errorResponse);
        }
    }

    @DeleteMapping("/{clave}")
    public ResponseEntity<?> deleteFactura(@PathVariable String clave) {
        try {
            return parFactP01Service.deleteFactura(clave);
        } catch (Exception e) {
            ErrorResponse errorResponse = new ErrorResponse("Error al eliminar la factura con la clave: " + clave, e.getMessage());
            return ResponseEntity.status(404).body(errorResponse);
        }
    }
}
