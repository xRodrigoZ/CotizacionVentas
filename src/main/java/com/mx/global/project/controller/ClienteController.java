package com.mx.global.project.controller;

import com.mx.global.project.dto.ClienteDto;
import com.mx.global.project.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @PostMapping
    public ClienteDto crear(@RequestBody ClienteDto clienteDto) {
        return clienteService.crearCliente(clienteDto);
    }

    @PutMapping("/{id}")
    public ClienteDto actualizar(@PathVariable Long id, @RequestBody ClienteDto clienteDto) {
        return clienteService.actualizarCliente(id, clienteDto);
    }

    @GetMapping("/{id}")
    public ClienteDto obtenerPorId(@PathVariable Long id) {
        return clienteService.obtenerClientePorId(id);
    }

    @GetMapping
    public List<ClienteDto> obtenerTodos() {
        return clienteService.obtenerTodos();
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        clienteService.eliminarCliente(id);
    }

    @GetMapping("/estudiante/{numeroControl}")
    public ResponseEntity<ClienteDto> obtenerClientePorNumeroControl(@PathVariable String numeroControl) {
        try {
            ClienteDto clienteDto = clienteService.buscarClienteNumeroControl(numeroControl);
            return ResponseEntity.ok(clienteDto);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

}
