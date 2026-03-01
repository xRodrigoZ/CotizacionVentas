package com.mx.global.project.mapper;

import com.mx.global.project.dto.ObsDocf01Dto;
import com.mx.global.project.entity.ObsDocf01;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ObsDocf01Mapper {

    @Mapping(source = "cveObs", target = "cveObs")
    ObsDocf01Dto toDto(ObsDocf01 obsDocf01);

    @Mapping(source = "cveObs", target = "cveObs")
    ObsDocf01 toEntity(ObsDocf01Dto obsDocf01Dto);
}
