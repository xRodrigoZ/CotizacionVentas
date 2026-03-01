package com.mx.global.project.service;

import com.mx.global.project.dto.BitaDto;
import com.mx.global.project.entity.Bita01;
import com.mx.global.project.mapper.BitaMapper;
import com.mx.global.project.repository.BitaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class BitaServiceImpl implements BitaService {

    private final BitaRepository bitaRepository;
    private final BitaMapper bitaMapper;

    public BitaServiceImpl(BitaRepository bitaRepository, BitaMapper bitaMapper) {
        this.bitaRepository = bitaRepository;
        this.bitaMapper = bitaMapper;
    }

    @Override
    public ResponseEntity<BitaDto> createBita(BitaDto bitaDto) {
        // 1. Generar el siguiente ID secuencial si no viene proporcionado
        if (bitaDto.getCveBita() == null || bitaDto.getCveBita() == 0) {
            bitaDto.setCveBita(generarSiguienteCveBita());
        }

        // 2. Limpiar y validar datos
        sanitizeBita(bitaDto);

        // 3. Guardar
        Bita01 entity = bitaMapper.toEntity(bitaDto);
        Bita01 saved = bitaRepository.save(entity);
        
        return ResponseEntity.ok(bitaMapper.toDto(saved));
    }

    @Override
    public ResponseEntity<List<BitaDto>> getAllBitas() {
        List<Bita01> entities = bitaRepository.findAll();
        List<BitaDto> dtos = entities.stream()
                .map(bitaMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @Override
    public ResponseEntity<BitaDto> getBitaByClave(Integer cveBita) {
        return bitaRepository.findById(cveBita)
                .map(bitaMapper::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<List<BitaDto>> getBitasByCliente(String cveClie) {
        // Usamos el método que definimos previamente en el repositorio
        List<BitaDto> dtos = bitaRepository.findByCveClie(cveClie);
        return ResponseEntity.ok(dtos);
    }

    @Override
    public ResponseEntity<BitaDto> updateBita(Integer cveBita, BitaDto bitaDto) {
        if (!bitaRepository.existsById(cveBita)) {
            return ResponseEntity.notFound().build();
        }
        
        bitaDto.setCveBita(cveBita);
        sanitizeBita(bitaDto);
        
        Bita01 entity = bitaMapper.toEntity(bitaDto);
        Bita01 updated = bitaRepository.save(entity);
        
        return ResponseEntity.ok(bitaMapper.toDto(updated));
    }

    @Override
    public ResponseEntity<Void> deleteBita(Integer cveBita) {
        if (!bitaRepository.existsById(cveBita)) {
            return ResponseEntity.notFound().build();
        }
        bitaRepository.deleteById(cveBita);
        return ResponseEntity.noContent().build();
    }

    // --- Métodos Privados de Apoyo ---

    private void sanitizeBita(BitaDto dto) {
        // Establecer fecha y hora actual si es nula
        if (dto.getFechaHora() == null) {
            dto.setFechaHora(LocalDateTime.now());
        }

        // Valores por defecto para campos de ASPEL
        if (dto.getStatus() == null) dto.setStatus("A");
        if (dto.getCveCampania() == null) dto.setCveCampania("");
        if (dto.getCveActividad() == null) dto.setCveActividad("");
        if (dto.getObservaciones() == null) dto.setObservaciones("");
        
        // Asegurar que el usuario no sea nulo (asumimos 1 por defecto si no se indica)
        if (dto.getCveUsuario() == null) dto.setCveUsuario((short) 1);
    }

    private Integer generarSiguienteCveBita() {
        Integer maxId = bitaRepository.findMaxCveBita();
        return (maxId == null) ? 1 : maxId + 1;
    }
}