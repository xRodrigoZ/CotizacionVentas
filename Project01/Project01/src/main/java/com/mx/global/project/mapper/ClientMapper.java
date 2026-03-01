package com.mx.global.project.mapper;

import com.mx.global.project.dto.ClientDto;
import com.mx.global.project.entity.Client;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ClientMapper {
    ClientMapper INSTANCE = Mappers.getMapper(ClientMapper.class);

    ClientDto toDto(Client client);
    
    Client toEntity(ClientDto clientDto);


}
