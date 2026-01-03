package com.mx.global.project.mapper;

import com.mx.global.project.dto.FacturaDto;
import com.mx.global.project.entity.Factura;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface FacturaMapper {

    FacturaDto toDto(Factura factura);

    Factura toEntity(FacturaDto facturaDto);
}
