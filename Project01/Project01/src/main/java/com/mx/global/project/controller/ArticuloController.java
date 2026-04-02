package com.mx.global.project.controller;

import com.mx.global.project.dto.ArticuloDto;
import com.mx.global.project.service.ArticuloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/api/articulos")
public class ArticuloController {

    private final ArticuloService service;

    @Autowired
    public ArticuloController(ArticuloService service) {
        this.service = service;
    }

    @GetMapping("/buscar")
    public List<Object[]> buscarProductos(@RequestParam String term) {
        return service.buscarPorDescripcion(term);
    }

    @PostMapping
    public ResponseEntity<ArticuloDto> create(@RequestBody ArticuloDto dto) {
        try {
            return service.createArticulo(dto);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/{cveArt}")
    public ResponseEntity<ArticuloDto> update(@PathVariable String cveArt, @RequestBody ArticuloDto dto) {
        try {
            return service.updateArticulo(cveArt, dto);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{cveArt}")
    public ResponseEntity<ArticuloDto> getOne(@PathVariable String cveArt) {
        try {
            return service.getArticuloByClave(cveArt);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @GetMapping("/todos")
    public ResponseEntity<List<ArticuloDto>> getAll() {
        try {
            return service.getAllArticulos();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/{cveArt}")
    public ResponseEntity<Void> delete(@PathVariable String cveArt) {
        try {
            return service.deleteArticulo(cveArt);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/productosLista")
    public ResponseEntity<String> getAllProducts() {
        try {
            return service.viewProductos();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
