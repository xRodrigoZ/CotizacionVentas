package com.mx.global.project.mapper;

import com.mx.global.project.dto.ClienteDto;
import com.mx.global.project.entity.Cliente;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-03T12:43:29-0600",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.16 (Ubuntu)"
)
@Component
public class ClienteMapperImpl implements ClienteMapper {

    @Override
    public ClienteDto toDto(Cliente cliente) {
        if ( cliente == null ) {
            return null;
        }

        Long id = null;
        String numeroControl = null;

        id = cliente.getId();
        numeroControl = cliente.getNumeroControl();

        ClienteDto clienteDto = new ClienteDto( id, numeroControl );

        return clienteDto;
    }

    @Override
    public Cliente toEntity(ClienteDto dto) {
        if ( dto == null ) {
            return null;
        }

        Cliente.ClienteBuilder cliente = Cliente.builder();

        cliente.id( dto.id() );
        cliente.numeroControl( dto.numeroControl() );

        return cliente.build();
    }
}
