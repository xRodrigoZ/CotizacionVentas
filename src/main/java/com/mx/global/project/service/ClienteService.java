package com.mx.global.project.service;

import com.mx.global.project.dto.ClienteDto;

import java.util.List;
import org.springframework.http.ResponseEntity;

public interface ClienteService {
    ClienteDto crearCliente(ClienteDto clienteDto);
    ClienteDto actualizarCliente(Long id, ClienteDto clienteDto);
    void eliminarCliente(Long id);
    ClienteDto obtenerClientePorId(Long id);
    List<ClienteDto> obtenerTodos();
    ClienteDto buscarClienteNumeroControl(String numero);
}
