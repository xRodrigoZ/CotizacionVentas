package com.mx.global.project.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.mx.global.project.dto.PrecioXProd01Dto;
import org.springframework.http.ResponseEntity;
import java.util.List;

public interface PrecioXProd01Service {
    ResponseEntity<PrecioXProd01Dto> createPrecio(PrecioXProd01Dto dto);
    ResponseEntity<List<PrecioXProd01Dto>> getAllPrecios();
    ResponseEntity<PrecioXProd01Dto> getPrecioByClave(String cveArt, Integer cvePrecio);
    ResponseEntity<List<PrecioXProd01Dto>> getPreciosByLista(Integer cvePrecio);
    ResponseEntity<PrecioXProd01Dto> updatePrecio(String cveArt, Integer cvePrecio, PrecioXProd01Dto dto);
    ResponseEntity<Void> deletePrecio(String cveArt, Integer cvePrecio);
    ResponseEntity<String> viewPrecios() throws JsonProcessingException;
}