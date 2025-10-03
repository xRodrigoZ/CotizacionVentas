package com.mx.global.project.service;

import com.mx.global.project.dto.ClienteDto;
import com.mx.global.project.entity.Cliente;
import com.mx.global.project.mapper.ClienteMapper;
import com.mx.global.project.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;

    @Autowired
    public ClienteServiceImpl(ClienteRepository clienteRepository, ClienteMapper clienteMapper) {
        this.clienteRepository = clienteRepository;
        this.clienteMapper = clienteMapper;
    }

    @Override
    public ClienteDto crearCliente(ClienteDto clienteDto) {
        Cliente cliente = clienteMapper.toEntity(clienteDto);
        Cliente guardado = clienteRepository.save(cliente);
        return clienteMapper.toDto(guardado);
    }

    @Override
    public ClienteDto actualizarCliente(Long id, ClienteDto clienteDto) {
        Cliente clienteExistente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con id: " + id));

        clienteExistente.setNumeroControl(clienteDto.numeroControl());
        Cliente actualizado = clienteRepository.save(clienteExistente);
        return clienteMapper.toDto(actualizado);
    }

    @Override
    public void eliminarCliente(Long id) {
        clienteRepository.deleteById(id);
    }

    @Override
    public ClienteDto obtenerClientePorId(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con id: " + id));
        return clienteMapper.toDto(cliente);
    }

    @Override
    public List<ClienteDto> obtenerTodos() {
        return clienteRepository.findAll()
                .stream()
                .map(clienteMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public ClienteDto buscarClienteNumeroControl(String numero) {
        Cliente cliente = clienteRepository.findByNumeroControl(numero).orElseThrow(() 
                -> new RuntimeException("Cliente no encontrado"));
        return clienteMapper.toDto(cliente);
    }
}
