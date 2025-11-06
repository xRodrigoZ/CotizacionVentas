package com.mx.global.project.mapper;

import com.mx.global.project.dto.ClientDto;
import com.mx.global.project.entity.Client;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ClientMapper {
    ClientMapper INSTANCE = Mappers.getMapper(ClientMapper.class);

    @Mapping(source = "clave", target = "clave")
    @Mapping(source = "status", target = "status")
    @Mapping(source = "nombre", target = "nombre")
    @Mapping(source = "rfc", target = "rfc")
    @Mapping(source = "calle", target = "calle")
    @Mapping(source = "numInt", target = "numInt")
    @Mapping(source = "colonia", target = "colonia")
    @Mapping(source = "codigo", target = "codigo")
    @Mapping(source = "estado", target = "estado")
    @Mapping(source = "telefono", target = "telefono")
    @Mapping(source = "latEnvio", target = "latEnvio")
    @Mapping(source = "lonEnvio", target = "lonEnvio")
    ClientDto toDto(Client client);
    
    @Mapping(source = "clave", target = "clave")
    @Mapping(source = "status", target = "status")
    @Mapping(source = "nombre", target = "nombre")
    @Mapping(source = "rfc", target = "rfc")
    @Mapping(source = "calle", target = "calle")
    @Mapping(source = "numInt", target = "numInt")
    @Mapping(source = "colonia", target = "colonia")
    @Mapping(source = "codigo", target = "codigo")
    @Mapping(source = "estado", target = "estado")
    @Mapping(source = "telefono", target = "telefono")
    @Mapping(source = "latEnvio", target = "latEnvio")
    @Mapping(source = "lonEnvio", target = "lonEnvio")
    Client toEntity(ClientDto clientDto);


}
