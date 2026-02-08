package com.mx.global.project.mapper;

import com.mx.global.project.dto.PrecioXProd01Dto;
import com.mx.global.project.entity.PrecioXProd01;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PrecioXProd01Mapper {

    @Mapping(source = "id.cveArt", target = "cveArt")
    @Mapping(source = "id.cvePrecio", target = "cvePrecio")
    PrecioXProd01Dto toDto(PrecioXProd01 entity);

    @Mapping(source = "cveArt", target = "id.cveArt")
    @Mapping(source = "cvePrecio", target = "id.cvePrecio")
    PrecioXProd01 toEntity(PrecioXProd01Dto dto);
}