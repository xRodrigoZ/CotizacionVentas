package com.mx.global.project.mapper;

import com.mx.global.project.dto.ClienteDto;
import com.mx.global.project.entity.Cliente;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ClienteMapper {
    ClienteDto toDto(Cliente cliente);
    Cliente toEntity(ClienteDto dto);
}
