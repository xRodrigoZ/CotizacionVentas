package com.mx.global.project.mapper;

import com.mx.global.project.dto.ParFactP01Dto;
import com.mx.global.project.entity.ParFactP01;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ParFactP01Mapper {

    ParFactP01Dto toDto(ParFactP01 parFactP01);

    ParFactP01 toEntity(ParFactP01Dto parFactP01Dto);
}
