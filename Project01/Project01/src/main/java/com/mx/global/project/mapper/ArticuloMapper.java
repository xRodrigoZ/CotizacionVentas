package com.mx.global.project.mapper;

import com.mx.global.project.dto.ArticuloDto;
import com.mx.global.project.entity.Articulo;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ArticuloMapper {
    ArticuloDto toDto(Articulo articulo);
    Articulo toEntity(ArticuloDto articuloDto);
}
