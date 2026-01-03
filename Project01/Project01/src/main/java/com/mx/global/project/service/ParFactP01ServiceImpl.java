package com.mx.global.project.service;

import com.mx.global.project.dto.ParFactP01Dto;
import com.mx.global.project.entity.ParFactP01;
import com.mx.global.project.mapper.ParFactP01Mapper;
import com.mx.global.project.repository.ParFactP01Repository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import javax.transaction.Transactional;

@Service
@Transactional
public class ParFactP01ServiceImpl implements ParFactP01Service {

    private final ParFactP01Repository parFactP01Repository;
    private final ParFactP01Mapper parFactP01Mapper;

    public ParFactP01ServiceImpl(ParFactP01Repository parFactP01Repository, ParFactP01Mapper parFactP01Mapper) {
        this.parFactP01Repository = parFactP01Repository;
        this.parFactP01Mapper = parFactP01Mapper;
    }

    @Override
    public ResponseEntity<ParFactP01Dto> createFactura(ParFactP01Dto parFactP01Dto) {
        ParFactP01 parFactP01 = parFactP01Mapper.toEntity(parFactP01Dto);
        ParFactP01 savedParFactP01 = parFactP01Repository.save(parFactP01);
        ParFactP01Dto savedParFactP01Dto = parFactP01Mapper.toDto(savedParFactP01);
        return ResponseEntity.ok(savedParFactP01Dto);
    }

    @Override
    public ResponseEntity<List<ParFactP01Dto>> getAllFacturas() {
        List<ParFactP01> parFactP01List = parFactP01Repository.findAll();
        List<ParFactP01Dto> parFactP01Dtos = parFactP01List.stream()
                .map(parFactP01Mapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(parFactP01Dtos);
    }

    @Override
    public ResponseEntity<ParFactP01Dto> getFacturaByClave(String clave) {
        Optional<ParFactP01> parFactP01 = parFactP01Repository.findById(clave);
        return parFactP01.map(value -> ResponseEntity.ok(parFactP01Mapper.toDto(value)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<ParFactP01Dto> updateFactura(String clave, ParFactP01Dto parFactP01Dto) {
        if (!parFactP01Repository.existsById(clave)) {
            return ResponseEntity.notFound().build();
        }
        ParFactP01 parFactP01 = parFactP01Mapper.toEntity(parFactP01Dto);
        parFactP01.setCveDoc(clave); 
        ParFactP01 updatedParFactP01 = parFactP01Repository.save(parFactP01);
        ParFactP01Dto updatedParFactP01Dto = parFactP01Mapper.toDto(updatedParFactP01);
        return ResponseEntity.ok(updatedParFactP01Dto);
    }

    @Override
    public ResponseEntity<Void> deleteFactura(String clave) {
        if (!parFactP01Repository.existsById(clave)) {
            return ResponseEntity.notFound().build();
        }
        parFactP01Repository.deleteById(clave);
        return ResponseEntity.noContent().build();
    }
}
