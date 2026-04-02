package com.mx.global.project.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.mx.global.project.dto.ClientDto;
import org.springframework.http.ResponseEntity;
import java.util.List;

public interface ClientService {

    ResponseEntity<ClientDto> createClient(ClientDto clientDto);

    ResponseEntity<List<ClientDto>> getAllClients();

    ResponseEntity<ClientDto> getClientByClave(String clave);

    ResponseEntity<String> getClientsByCveVend(String cveVend) throws JsonProcessingException;

    ResponseEntity<ClientDto> updateClient(String clave, ClientDto clientDto);

    ResponseEntity<Void> deleteClient(String clave);
    
    ResponseEntity<String> allClients() throws JsonProcessingException;
    
    List<Object[]> buscarClientesPorNombre(String term);
}
