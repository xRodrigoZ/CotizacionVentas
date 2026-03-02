package com.mx.global.project.mapper;

import com.mx.global.project.dto.DoctosigfDto;
import com.mx.global.project.entity.Doctosigf;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DoctosigfMapper {
    DoctosigfDto toDto(Doctosigf entity);
    Doctosigf toEntity(DoctosigfDto dto);
}