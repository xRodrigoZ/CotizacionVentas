package com.mx.global.project.controller;

import static com.lowagie.text.pdf.PdfName.T;
import static com.lowagie.text.pdf.PdfPKCS7.X509Name.T;
import com.mx.global.project.dto.ClientDto;
import com.mx.global.project.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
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
            return (ResponseEntity<ClientDto>) ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                  ;
        }
    }

    @PutMapping("/{clave}")
    public ResponseEntity<ClientDto> updateClient(@PathVariable String clave, @RequestBody ClientDto clientDto) {
        try {
            return clientService.updateClient(clave, clientDto);
        } catch (Exception e) {
            return (ResponseEntity<ClientDto>) ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                   ;
        }
    }

    @GetMapping("/{clave}")
    public ResponseEntity<ClientDto> getClientByClave(@PathVariable String clave) {
        try {
            return clientService.getClientByClave(clave);
        } catch (Exception e) {
            return (ResponseEntity<ClientDto>) ResponseEntity.status(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping
    public ResponseEntity<List<ClientDto>> getAllClients() {
        try {
            return clientService.getAllClients();
        } catch (Exception e) {
            return (ResponseEntity<List<ClientDto>>) ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{clave}")
    public ResponseEntity<Void> deleteClient(@PathVariable String clave) {
        try {
            return clientService.deleteClient(clave);
        } catch (Exception e) {
            return (ResponseEntity<Void>) ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
