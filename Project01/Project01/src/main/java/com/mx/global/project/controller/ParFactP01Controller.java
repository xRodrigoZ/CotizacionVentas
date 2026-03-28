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
    public ResponseEntity<?> createFactura(@RequestBody List<ParFactP01Dto> partidasDto) {
        try {
            System.out.println("Procesando lista de partidas para el pedido...");

            // 1. Actualizamos el pendiente (stock/apartado) para cada artículo del pedido
            for (ParFactP01Dto partida : partidasDto) {
                if (partida.getCveArt() != null && partida.getCant() != null) {
                    articuloService.updatePendiente(partida.getCant(), partida.getCveArt());
                }
            }

            // 2. Llamamos al nuevo método del servicio que guarda toda la lista junta
            return parFactP01Service.createPartidasFactura(partidasDto);

        } catch (Exception e) {
            ErrorResponse errorResponse = new ErrorResponse("Error al crear las partidas del pedido", e.getMessage());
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

    @GetMapping("/pedido/{cveDoc}")
    public ResponseEntity<?> getPartidasByPedido(
            @PathVariable String cveDoc) {

        try {

            return parFactP01Service.getPartidasByPedido(cveDoc);

        } catch (Exception e) {

            ErrorResponse errorResponse = new ErrorResponse(
                    "Error al obtener las partidas del pedido",
                    e.getMessage()
            );

            return ResponseEntity.status(500).body(errorResponse);
        }
    }
}
