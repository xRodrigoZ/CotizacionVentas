package com.mx.global.project.service;

import com.mx.global.project.dto.DoctosigfDto;
import com.mx.global.project.entity.Doctosigf;
import com.mx.global.project.mapper.DoctosigfMapper;
import com.mx.global.project.repository.DoctosigfRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class DoctosigfServiceImpl implements DoctosigfService {

    private final DoctosigfRepository repository;
    private final DoctosigfMapper mapper;

    public DoctosigfServiceImpl(DoctosigfRepository repository, DoctosigfMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public List<DoctosigfDto> createEnlacesBatch(List<DoctosigfDto> dtos) {
        List<Doctosigf> entidades = dtos.stream()
                .map(mapper::toEntity)
                .collect(Collectors.toList());

        List<Doctosigf> guardados = repository.saveAll(entidades);

        return guardados.stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }
}