

package com.mx.global.project.controller;
import com.mx.global.project.dto.ClientDto;
import com.mx.global.project.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/api/client")
public class ClientController {

    private final ClientService clientService;

    @Autowired
    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @PostMapping
    public ResponseEntity<ClientDto> createClient(@RequestBody ClientDto clientDto) {
        try {
            return clientService.createClient(clientDto);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/{clave}")
    public ResponseEntity<ClientDto> updateClient(@PathVariable String clave, @RequestBody ClientDto clientDto) {
        try {
            return clientService.updateClient(clave, clientDto);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{clave}")
    public ResponseEntity<ClientDto> getClientByClave(@PathVariable String clave) {
        try {
            return clientService.getClientByClave(clave);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }   

    @GetMapping("/vendedor/{cveVend}")
    public ResponseEntity<String> getClientsByCveVend(@PathVariable String cveVend) {
        try {
            return clientService.getClientsByCveVend(cveVend);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    
    @GetMapping("/todos")
    public ResponseEntity<String> getAllClients() {
        try {
            return clientService.allClients();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/{clave}")
    public ResponseEntity<Void> deleteClient(@PathVariable String clave) {
        try {
            return clientService.deleteClient(clave);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    @GetMapping("/buscar")
    public List<Map<String, String>> buscarClientes(@RequestParam("term") String term) {
        return clientService.buscarClientesPorNombre(term).stream()
                .map(obj -> Map.of(
                        "clave", obj[0].toString(),
                        "nombre", obj[1].toString()
                ))
                .collect(Collectors.toList());
    }
}
