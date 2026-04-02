package com.mx.global.project.service;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mx.global.project.dto.PrecioXProd01Dto;
import com.mx.global.project.entity.PrecioXProd01;
import com.mx.global.project.entity.PrecioXProd01Id;
import com.mx.global.project.mapper.PrecioXProd01Mapper;
import com.mx.global.project.repository.PrecioXProd01Repository;
import java.math.BigDecimal;
import java.util.HashMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.http.MediaType;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import javax.transaction.Transactional;

@Service
public class PrecioXProd01ServiceImpl implements PrecioXProd01Service {

    private final PrecioXProd01Repository repository;
    private final PrecioXProd01Mapper mapper;

    @Autowired
    public PrecioXProd01ServiceImpl(PrecioXProd01Repository repository, PrecioXProd01Mapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public ResponseEntity<PrecioXProd01Dto> createPrecio(PrecioXProd01Dto dto) {
        PrecioXProd01 entity = mapper.toEntity(dto);
        // Aseguramos la llave
        if (entity.getId() == null) {
            entity.setId(new PrecioXProd01Id(dto.getCveArt(), dto.getCvePrecio()));
        }
        PrecioXProd01 saved = repository.save(entity);
        return ResponseEntity.ok(mapper.toDto(saved));
    }

    @Override
    public ResponseEntity<List<PrecioXProd01Dto>> getAllPrecios() {
        List<PrecioXProd01Dto> list = repository.findAll().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @Override
    public ResponseEntity<PrecioXProd01Dto> getPrecioByClave(String cveArt, Integer cvePrecio) {
        PrecioXProd01Id id = new PrecioXProd01Id(cveArt, cvePrecio);
        PrecioXProd01 entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Precio no encontrado: " + cveArt + " - " + cvePrecio));
        return ResponseEntity.ok(mapper.toDto(entity));
    }

    @Override
    public ResponseEntity<List<PrecioXProd01Dto>> getPreciosByLista(Integer cvePrecio) {
        List<PrecioXProd01Dto> list = repository.findByIdCvePrecio(cvePrecio).stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @Override
    public ResponseEntity<PrecioXProd01Dto> updatePrecio(String cveArt, Integer cvePrecio, PrecioXProd01Dto dto) {
        PrecioXProd01Id id = new PrecioXProd01Id(cveArt, cvePrecio);
        PrecioXProd01 existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Precio no encontrado"));

        existing.setPrecio(dto.getPrecio());
        existing.setUuid(dto.getUuid());
        existing.setVersionSinc(dto.getVersionSinc());
        existing.setPreciocimp(dto.getPreciocimp());

        PrecioXProd01 updated = repository.save(existing);
        return ResponseEntity.ok(mapper.toDto(updated));
    }

    @Override
    public ResponseEntity<Void> deletePrecio(String cveArt, Integer cvePrecio) {
        PrecioXProd01Id id = new PrecioXProd01Id(cveArt, cvePrecio);
        PrecioXProd01 entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Precio no encontrado"));
        repository.delete(entity);
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<String> viewPrecios() throws JsonProcessingException {
        List<PrecioXProd01Dto> dtos = repository.viewAllPrices();
        ObjectMapper mapperObj = new ObjectMapper();
        mapperObj.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        mapperObj.findAndRegisterModules(); // Soporte para fechas

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(mapperObj.writeValueAsString(dtos));
    }

    @Override
    @Transactional
    public Map<String, BigDecimal> obtenerPreciosActualizados(String cvePrecio, List<String> listaCveArt) {
        List<Object[]> resultados = repository.obtenerPreciosActualizados(cvePrecio, listaCveArt);

        Map<String, BigDecimal> preciosMap = new HashMap<>();
        for (Object[] row : resultados) {
            String cveArt = (String) row[0];

            Object precioObj = row[1];
            BigDecimal precio;

            if (precioObj instanceof BigDecimal) {
                precio = (BigDecimal) precioObj;
            } else if (precioObj instanceof Double) {
                precio = BigDecimal.valueOf((Double) precioObj);
            } else if (precioObj instanceof Float) {
                precio = BigDecimal.valueOf((Float) precioObj);
            } else if (precioObj instanceof Number) {
                precio = BigDecimal.valueOf(((Number) precioObj).doubleValue());
            } else {
                precio = BigDecimal.ZERO;
            }

            preciosMap.put(cveArt, precio);
        }

        return preciosMap;
    }
}
