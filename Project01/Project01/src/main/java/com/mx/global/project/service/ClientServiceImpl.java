package com.mx.global.project.service;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mx.global.project.dto.ArticuloDto;
import com.mx.global.project.dto.ClientDto;
import com.mx.global.project.entity.Client;
import com.mx.global.project.mapper.ClientMapper;
import com.mx.global.project.repository.ClientRepository;
import com.mx.global.project.service.ClientService;
import java.sql.Timestamp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import javax.transaction.Transactional;
import org.springframework.http.MediaType;

@Service
public class ClientServiceImpl implements ClientService {

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    @Autowired
    public ClientServiceImpl(ClientRepository clientRepository, ClientMapper clientMapper) {
        this.clientRepository = clientRepository;
        this.clientMapper = clientMapper;
    }

    @Transactional
    @Override
    public ResponseEntity<ClientDto> createClient(ClientDto clientDto) {
        // 1. Lógica de generación de clave (LLL-000)
        String prefix = (clientDto.getNombre() != null && clientDto.getNombre().length() >= 3) 
                        ? clientDto.getNombre().substring(0, 3).toUpperCase() 
                        : "CLI";

        String lastClave = clientRepository.findMaxClaveByPrefix(prefix + "-");
        String nextClave;

        if (lastClave == null) {
            nextClave = prefix + "-001";
        } else {
            try {
                String[] parts = lastClave.split("-");
                int nextNumber = Integer.parseInt(parts[1]) + 1;
                nextClave = prefix + "-" + String.format("%03d", nextNumber);
            } catch (Exception e) {
                // Fallback por si en Firebird hay un registro basura como "KIL-TEXTO"
                nextClave = prefix + "-" + (System.currentTimeMillis() % 1000000);
            }
        }

        // 2. Mapeo a entidad
        Client client = clientMapper.toEntity(clientDto);

        // --- Lógica de campos dependientes ---
        client.setClave(nextClave);
        client.setMatriz(nextClave); // MATRIZ recibe el valor de la clave

        // Campo MAIL: 'S' si tiene correo, 'N' si no
        if (clientDto.getEmailPred() != null && !clientDto.getEmailPred().trim().isEmpty()) {
            client.setMail("S");
        } else {
            client.setMail("N");
        }

        // --- Valores por Defecto (Seguridad para ASPEL SAE) ---
        client.setImprimir("S");
        client.setNivelSec(0);
        client.setEnvioSilen("N");
        client.setConCredito("N");
        client.setDiasCred(0);
        client.setLimCred(0.0);
        client.setSaldo(0.0);
        client.setUltPagoM(0.0);
        client.setUltCompM(0.0);
        client.setVentas(0.0);
        client.setCveObs(0);
        client.setTipoEmpresa("M");
        client.setProspecto("N");

        // Configuración de Impuestos y Descuentos
        client.setDesImpu1("N");
        client.setDesImpu2("N");
        client.setDesImpu3("N");
        client.setDesImpu4("N");
        client.setDesImpu5("N");
        client.setDesImpu6("N");
        client.setDesImpu7("N");
        client.setDesImpu8("N");
        client.setDesPer("N");

        // --- Clonación de Dirección General a Dirección de Envío ---
        client.setCalleEnvio(client.getCalle());
        client.setNumIntEnvio(client.getNumInt());
        client.setNumExtEnvio(client.getNumExt());
        client.setColoniaEnvio(client.getColonia());
        client.setLocalidadEnvio(client.getLocalidad());
        client.setMunicipioEnvio(client.getMunicipio());
        client.setEstadoEnvio(client.getEstado());
        client.setPaisEnvio(client.getPais());
        client.setCodigoEnvio(client.getCodigo());

        // Referencia y Zona de envío requieren no ser nulos
        client.setReferenciaEnvio(client.getReferDir() != null ? client.getReferDir() : "");
        client.setCveZonaEnvio(""); 

        // --- Coordenadas y Sincronización ---
        // Se sincronizan los campos de latitud/longitud con lo recibido del frontend (cruzamientos)
        try {
            Double lat = Double.parseDouble(clientDto.getCruzamientos());
            Double lon = Double.parseDouble(clientDto.getCruzamientos2());
            client.setLatGeneral(lat);
            client.setLonGeneral(lon);
            client.setLatEnvio(lat);
            client.setLonEnvio(lon);
        } catch (Exception e) {
            client.setLatGeneral(0.0);
            client.setLonGeneral(0.0);
            client.setLatEnvio(0.0);
            client.setLonEnvio(0.0);
        }

        // Generación de UUID estándar para la base de datos
        client.setUuid(UUID.randomUUID().toString().toUpperCase());

        // Fecha de sincronización actual
        client.setVersionSinc(new Timestamp(System.currentTimeMillis()));

        // 3. Persistencia
        Client savedClient = clientRepository.save(client);
        return ResponseEntity.ok(clientMapper.toDto(savedClient));
    }

    private String generarClaveFallback(String prefix) {
        // Retorna un folio basado en milisegundos si la secuencia numérica está rota
        return prefix + "-" + System.currentTimeMillis() % 1000000;
    }

    @Override
    public ResponseEntity<ClientDto> updateClient(String clave, ClientDto clientDto) {
        Client existingClient = clientRepository.findById(clave)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con clave: " + clave));

        existingClient.setClave(clientDto.getClave());
        existingClient.setStatus(clientDto.getStatus());
        existingClient.setNombre(clientDto.getNombre());
        existingClient.setRfc(clientDto.getRfc());
        existingClient.setCalle(clientDto.getCalle());
        existingClient.setNumInt(clientDto.getNumInt());
        existingClient.setNumExt(clientDto.getNumExt());
        existingClient.setCruzamientos(clientDto.getCruzamientos());
        existingClient.setCruzamientos2(clientDto.getCruzamientos2());
        existingClient.setColonia(clientDto.getColonia());
        existingClient.setCodigo(clientDto.getCodigo());
        existingClient.setLocalidad(clientDto.getLocalidad());
        existingClient.setMunicipio(clientDto.getMunicipio());
        existingClient.setEstado(clientDto.getEstado());
        existingClient.setPais(clientDto.getPais());
        existingClient.setNacionalidad(clientDto.getNacionalidad());
        existingClient.setReferDir(clientDto.getReferDir());
        existingClient.setTelefono(clientDto.getTelefono());
        existingClient.setClasific(clientDto.getClasific());
        existingClient.setFax(clientDto.getFax());
        existingClient.setPagWeb(clientDto.getPagWeb());
        existingClient.setCurp(clientDto.getCurp());
        existingClient.setCveZona(clientDto.getCveZona());
        existingClient.setImprimir(clientDto.getImprimir());
        existingClient.setMail(clientDto.getMail());
        existingClient.setNivelSec(clientDto.getNivelSec());
        existingClient.setEnvioSilen(clientDto.getEnvioSilen());
        existingClient.setEmailPred(clientDto.getEmailPred());
        existingClient.setDiaRev(clientDto.getDiaRev());
        existingClient.setDiaPago(clientDto.getDiaPago());
        existingClient.setConCredito(clientDto.getConCredito());
        existingClient.setDiasCred(clientDto.getDiasCred());
        existingClient.setLimCred(clientDto.getLimCred());
        existingClient.setSaldo(clientDto.getSaldo());
        existingClient.setListaPrec(clientDto.getListaPrec());
        existingClient.setCveBita(clientDto.getCveBita());
        existingClient.setUltPagoD(clientDto.getUltPagoD());
        existingClient.setUltPagoM(clientDto.getUltPagoM());
        existingClient.setUltPagoF(clientDto.getUltPagoF());
        existingClient.setDescuento(clientDto.getDescuento());
        existingClient.setUltVentaD(clientDto.getUltVentaD());
        existingClient.setUltCompM(clientDto.getUltCompM());
        existingClient.setFchUltCom(clientDto.getFchUltCom());
        existingClient.setVentas(clientDto.getVentas());
        existingClient.setCveVend(clientDto.getCveVend());
        existingClient.setCveObs(clientDto.getCveObs());
        existingClient.setTipoEmpresa(clientDto.getTipoEmpresa());
        existingClient.setMatriz(clientDto.getMatriz());
        existingClient.setProspecto(clientDto.getProspecto());

        existingClient.setCalleEnvio(clientDto.getCalleEnvio());
        existingClient.setNumIntEnvio(clientDto.getNumIntEnvio());
        existingClient.setNumExtEnvio(clientDto.getNumExtEnvio());
        existingClient.setCruzamientosEnvio(clientDto.getCruzamientosEnvio());
        existingClient.setCruzamientosEnvio2(clientDto.getCruzamientosEnvio2());
        existingClient.setColoniaEnvio(clientDto.getColoniaEnvio());
        existingClient.setLocalidadEnvio(clientDto.getLocalidadEnvio());
        existingClient.setMunicipioEnvio(clientDto.getMunicipioEnvio());
        existingClient.setEstadoEnvio(clientDto.getEstadoEnvio());
        existingClient.setPaisEnvio(clientDto.getPaisEnvio());
        existingClient.setCodigoEnvio(clientDto.getCodigoEnvio());
        existingClient.setCveZonaEnvio(clientDto.getCveZonaEnvio());
        existingClient.setReferenciaEnvio(clientDto.getReferenciaEnvio());
        existingClient.setCuentaContable(clientDto.getCuentaContable());

        existingClient.setAddendaF(clientDto.getAddendaF());
        existingClient.setAddendaD(clientDto.getAddendaD());
        existingClient.setNamespace(clientDto.getNamespace());

        existingClient.setMetodoDePago(clientDto.getMetodoDePago());
        existingClient.setNumCtaPago(clientDto.getNumCtaPago());
        existingClient.setModelo(clientDto.getModelo());

        existingClient.setDesImpu1(clientDto.getDesImpu1());
        existingClient.setDesImpu2(clientDto.getDesImpu2());
        existingClient.setDesImpu3(clientDto.getDesImpu3());
        existingClient.setDesImpu4(clientDto.getDesImpu4());
        existingClient.setDesImpu5(clientDto.getDesImpu5());
        existingClient.setDesImpu6(clientDto.getDesImpu6());
        existingClient.setDesImpu7(clientDto.getDesImpu7());
        existingClient.setDesImpu8(clientDto.getDesImpu8());

        existingClient.setLatGeneral(clientDto.getLatGeneral());
        existingClient.setLonGeneral(clientDto.getLonGeneral());
        existingClient.setLatEnvio(clientDto.getLatEnvio());
        existingClient.setLonEnvio(clientDto.getLonEnvio());

        existingClient.setUuid(clientDto.getUuid());
        existingClient.setVersionSinc(clientDto.getVersionSinc());
        existingClient.setUsoCfdi(clientDto.getUsoCfdi());
        existingClient.setCvePaisSat(clientDto.getCvePaisSat());
        existingClient.setNumIdRegFiscal(clientDto.getNumIdRegFiscal());
        existingClient.setFormaDePagoSat(clientDto.getFormaDePagoSat());
        existingClient.setAddendaG(clientDto.getAddendaG());
        existingClient.setAddendaE(clientDto.getAddendaE());
        existingClient.setAddendaT(clientDto.getAddendaT());
        existingClient.setUbicacionR(clientDto.getUbicacionR());
        existingClient.setRegFiscal(clientDto.getRegFiscal());
        existingClient.setValRfc(clientDto.getValRfc());
        existingClient.setNombreComercial(clientDto.getNombreComercial());

        Client updatedClient = clientRepository.save(existingClient);
        ClientDto updatedClientDto = clientMapper.toDto(updatedClient);
        return ResponseEntity.ok(updatedClientDto);
    }

    @Override
    public ResponseEntity<ClientDto> getClientByClave(String clave) {
        Client client = clientRepository.findById(clave)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con clave: " + clave));
        ClientDto clientDto = clientMapper.toDto(client);
        return ResponseEntity.ok(clientDto);
    }

    @Override
    public ResponseEntity<String> getClientsByCveVend(String cveVend) throws JsonProcessingException {
    
        if (cveVend == null || cveVend.length() > 5) {
            return ResponseEntity.badRequest().body("cveVend must be max 5 characters");
        }
    
        List<ClientDto> clients = clientRepository.findByCveVend(cveVend);
    
        ObjectMapper mapper = new ObjectMapper();
        mapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
    
        String json = mapper.writeValueAsString(clients);
    
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(json);
    }


    @Override
    public ResponseEntity<List<ClientDto>> getAllClients() {
        List<Client> clients = clientRepository.findAll();
        List<ClientDto> clientDtos = clients.stream()
                .map(clientMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(clientDtos);
    }

    @Override
    public ResponseEntity<Void> deleteClient(String clave) {
        Client client = clientRepository.findById(clave)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con clave: " + clave));
        clientRepository.delete(client);
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<String> allClients() throws JsonProcessingException {
        List<ClientDto> entity = clientRepository.allCLients();

        ObjectMapper mapper = new ObjectMapper();
        mapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);

        String json = mapper.writeValueAsString(entity);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(json);
    }
}

