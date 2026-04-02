package com.mx.global.project.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.mx.global.project.dto.ArticuloDto;
import org.springframework.http.ResponseEntity;
import java.util.List;

public interface ArticuloService {
    ResponseEntity<ArticuloDto> createArticulo(ArticuloDto dto);
    ResponseEntity<List<ArticuloDto>> getAllArticulos();
    ResponseEntity<ArticuloDto> getArticuloByClave(String cveArt);
    ResponseEntity<ArticuloDto> updateArticulo(String cveArt, ArticuloDto dto);
    ResponseEntity<Void> deleteArticulo(String cveArt);
    ResponseEntity<String> viewProductos() throws JsonProcessingException;
    int updatePendiente(Double pendSurt, String cveArt);
     List<Object[]> buscarPorDescripcion(String term);
}
