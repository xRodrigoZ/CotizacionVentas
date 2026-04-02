package com.mx.global.project.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.mx.global.project.dto.PrecioXProd01Dto;
import com.mx.global.project.service.PrecioXProd01Service;
import java.math.BigDecimal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/precios")
@CrossOrigin(origins = "*")
public class PrecioXProd01Controller {

    private final PrecioXProd01Service service;

    @Autowired
    public PrecioXProd01Controller(PrecioXProd01Service service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<PrecioXProd01Dto> createPrecio(@Valid @RequestBody PrecioXProd01Dto dto) {
        return service.createPrecio(dto);
    }

    @GetMapping
    public ResponseEntity<List<PrecioXProd01Dto>> getAllPrecios() {
        return service.getAllPrecios();
    }

    @GetMapping("/{cveArt}/{cvePrecio}")
    public ResponseEntity<PrecioXProd01Dto> getPrecioByClave(
            @PathVariable String cveArt,
            @PathVariable Integer cvePrecio) {
        return service.getPrecioByClave(cveArt, cvePrecio);
    }

    @GetMapping("/lista/{cvePrecio}")
    public ResponseEntity<List<PrecioXProd01Dto>> getPreciosByLista(@PathVariable Integer cvePrecio) {
        return service.getPreciosByLista(cvePrecio);
    }

    @PutMapping("/{cveArt}/{cvePrecio}")
    public ResponseEntity<PrecioXProd01Dto> updatePrecio(
            @PathVariable String cveArt,
            @PathVariable Integer cvePrecio,
            @Valid @RequestBody PrecioXProd01Dto dto) {
        return service.updatePrecio(cveArt, cvePrecio, dto);
    }

    @DeleteMapping("/{cveArt}/{cvePrecio}")
    public ResponseEntity<Void> deletePrecio(
            @PathVariable String cveArt,
            @PathVariable Integer cvePrecio) {
        return service.deletePrecio(cveArt, cvePrecio);
    }

    @GetMapping("/view")
    public ResponseEntity<String> viewPrecios() throws JsonProcessingException {
        return service.viewPrecios();
    }

    @GetMapping("/actualizados")
    public ResponseEntity<Map<String, BigDecimal>> obtenerPreciosActualizados(
            @RequestParam String cvePrecio,
            @RequestParam List<String> listaCveArt
    ) {
        if (listaCveArt == null || listaCveArt.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        Map<String, BigDecimal> preciosMap = service.obtenerPreciosActualizados(cvePrecio, listaCveArt);

        return ResponseEntity.ok(preciosMap);
    }

}
