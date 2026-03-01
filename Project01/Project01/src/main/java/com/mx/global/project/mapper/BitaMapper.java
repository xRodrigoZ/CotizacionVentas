package com.mx.global.project.mapper;

import com.mx.global.project.dto.BitaDto;
import com.mx.global.project.entity.Bita01;
import org.mapstruct.Mapper;
import java.util.List;

@Mapper(componentModel = "spring")
public interface BitaMapper {

    // Convierte una entidad individual a DTO
    BitaDto toDto(Bita01 bita01);

    // Convierte un DTO individual a Entidad
    Bita01 toEntity(BitaDto bitaDto);

    // Mapeo de listas (útil para los métodos del repositorio)
    List<BitaDto> toDtoList(List<Bita01> bita01List);
    
    List<Bita01> toEntityList(List<BitaDto> bitaDtoList);
}