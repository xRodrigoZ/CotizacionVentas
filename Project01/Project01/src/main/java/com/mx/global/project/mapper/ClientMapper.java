package com.mx.global.project.mapper;

import com.mx.global.project.dto.ClientDto;
import com.mx.global.project.entity.Client;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    @Mapping(source = "clave", target = "clave")
    @Mapping(source = "status", target = "status")
    @Mapping(source = "nombre", target = "nombre")
    // Agrega los demás campos que necesites mapear
    ClientDto toDto(Client client);

    @Mapping(source = "clave", target = "clave")
    @Mapping(source = "status", target = "status")
    @Mapping(source = "nombre", target = "nombre")
    // Agrega los demás campos que necesites mapear
    Client toEntity(ClientDto clientDto);


}
