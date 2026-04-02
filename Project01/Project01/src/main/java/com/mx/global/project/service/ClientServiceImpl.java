package com.mx.global.project.service;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mx.global.project.dto.ClientDto;
import com.mx.global.project.entity.Client;
import com.mx.global.project.mapper.ClientMapper;
import com.mx.global.project.repository.ClientRepository;
import java.sql.Timestamp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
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

    public List<Object[]> buscarClientesPorNombre(String term) {
        if (term == null || term.isEmpty()) {
            return List.of(); 
        }
        return clientRepository.buscarCveYNombre(term);
    }

    @Override
    public ResponseEntity<ClientDto> createClient(ClientDto clientDto) {

        // 1. Sanitizar los datos de entrada ANTES de mapear
        sanitizeClient(clientDto);

        // 2. Lógica de generación de clave (Secuencial Global a prueba de fallos)
        String prefix = (clientDto.getNombre() != null && clientDto.getNombre().length() >= 3)
                ? clientDto.getNombre().substring(0, 3).toUpperCase()
                : "CLI";

        String nextClave;

        try {
            List<String> claves = clientRepository.findClavesConFormato();
            int maxNumber = 0;

            for (String claveDb : claves) {
                try {
                    String numStr = claveDb.substring(4).trim();
                    int num = Integer.parseInt(numStr);
                    if (num > maxNumber) {
                        maxNumber = num;
                    }
                } catch (NumberFormatException | IndexOutOfBoundsException ex) {
                    // Ignorar basura
                }
            }

            int nextNumber = maxNumber + 1;
            nextClave = prefix + "-" + String.format("%03d", nextNumber);

        } catch (Exception e) {
            nextClave = generarClaveFallback(prefix);
        }

        // 3. Mapeo a entidad
        Client client = clientMapper.toEntity(clientDto);

        // --- Lógica de campos dependientes y obligatorios ---
        client.setClave(nextClave);
        client.setMatriz(nextClave);
        client.setUuid(UUID.randomUUID().toString().toUpperCase());
        client.setVersionSinc(new Timestamp(System.currentTimeMillis()));

        // --- Coordenadas y Sincronización ---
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

        // 4. Persistencia
        Client savedClient = clientRepository.save(client);
        return ResponseEntity.ok(clientMapper.toDto(savedClient));
    }

    @Override
    public ResponseEntity<ClientDto> updateClient(String clave, ClientDto clientDto) {
        Client existingClient = clientRepository.findById(clave)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con clave: " + clave));

        // Sanitizamos los datos antes de actualizar
        sanitizeClient(clientDto);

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
        return ResponseEntity.ok(clientMapper.toDto(updatedClient));
    }

    // --- EL MÉTODO DE SANITIZACIÓN RESTAURADO ---
    private void sanitizeClient(ClientDto dto) {

        // Cadenas de texto principales
        if (dto.getStatus() == null) {
            dto.setStatus("A");
        }
        if (dto.getNombre() == null) {
            dto.setNombre("");
        }
        if (dto.getRfc() == null) {
            dto.setRfc(null);
        }
        if (dto.getCalle() == null) {
            dto.setCalle(null);
        }
        if (dto.getNumInt() == null) {
            dto.setNumInt(null);
        }
        if (dto.getNumExt() == null) {
            dto.setNumExt(null);
        }
        if (dto.getCruzamientos() == null) {
            dto.setCruzamientos(null);
        }
        if (dto.getCruzamientos2() == null) {
            dto.setCruzamientos2(null);
        }
        if (dto.getColonia() == null) {
            dto.setColonia(null);
        }
        if (dto.getCodigo() == null) {
            dto.setCodigo(null);
        }
        if (dto.getLocalidad() == null) {
            dto.setLocalidad(null);
        }
        if (dto.getMunicipio() == null) {
            dto.setMunicipio(null);
        }
        if (dto.getEstado() == null) {
            dto.setEstado(null);
        }
        if (dto.getPais() == null) {
            dto.setPais("");
        }
        if (dto.getNacionalidad() == null) {
            dto.setNacionalidad(null);
        }
        if (dto.getReferDir() == null) {
            dto.setReferDir(null);
        }
        if (dto.getTelefono() == null) {
            dto.setTelefono(null);
        }
        if (dto.getClasific() == null) {
            dto.setClasific(null);
        }
        if (dto.getFax() == null) {
            dto.setFax(null);
        }
        if (dto.getPagWeb() == null) {
            dto.setPagWeb(null);
        }
        if (dto.getCurp() == null) {
            dto.setCurp(null);
        }
        if (dto.getCveZona() == null) {
            dto.setCveZona("");
        }

        // Configuraciones SAE
        if (dto.getImprimir() == null) {
            dto.setImprimir("S");
        }
        if (dto.getMail() == null || dto.getMail().trim().isEmpty()) {
            dto.setMail((dto.getEmailPred() != null && !dto.getEmailPred().isEmpty()) ? "S" : "N");
        }
        if (dto.getNivelSec() == null) {
            dto.setNivelSec(0);
        }
        if (dto.getEnvioSilen() == null) {
            dto.setEnvioSilen("N");
        }
        if (dto.getEmailPred() == null) {
            dto.setEmailPred(null);
        }
        if (dto.getDiaRev() == null) {
            dto.setDiaRev(null);
        }
        if (dto.getDiaPago() == null) {
            dto.setDiaPago(null);
        }
        if (dto.getConCredito() == null) {
            dto.setConCredito("S");
        }

        // Numéricos
        if (dto.getDiasCred() == null) {
            dto.setDiasCred(0);
        }
        if (dto.getLimCred() == null) {
            dto.setLimCred(0.0);
        }
        if (dto.getSaldo() == null) {
            dto.setSaldo(0.0);
        }
        if (dto.getListaPrec() == null) {
            dto.setListaPrec(null);
        }
        if (dto.getCveBita() == null) {
            dto.setCveBita(null);
        }
        if (dto.getUltPagoM() == null) {
            dto.setUltPagoM(0.0);
        }
        if (dto.getDescuento() == null) {
            dto.setDescuento(null);
        }
        if (dto.getUltCompM() == null) {
            dto.setUltCompM(null);
        }
        if (dto.getVentas() == null) {
            dto.setVentas(0.0);
        }
        if (dto.getCveObs() == null) {
            dto.setCveObs(0);
        }

        // Referencias SAE
        if (dto.getCveVend() == null) {
            dto.setCveVend("    1");
        }
        if (dto.getTipoEmpresa() == null) {
            dto.setTipoEmpresa("M");
        }
        if (dto.getMatriz() == null) {
            dto.setMatriz(dto.getClave());
        }
        if (dto.getProspecto() == null) {
            dto.setProspecto("N");
        }

        // Clonación de Dirección de Envío si no viene del frontend
        if (dto.getCalleEnvio() == null) {
            dto.setCalleEnvio(dto.getCalle());
        }
        if (dto.getNumIntEnvio() == null) {
            dto.setNumIntEnvio(dto.getNumInt());
        }
        if (dto.getNumExtEnvio() == null) {
            dto.setNumExtEnvio(dto.getNumExt());
        }
        if (dto.getCruzamientosEnvio() == null) {
            dto.setCruzamientosEnvio(dto.getCruzamientos());
        }
        if (dto.getCruzamientosEnvio2() == null) {
            dto.setCruzamientosEnvio2(dto.getCruzamientos2());
        }
        if (dto.getColoniaEnvio() == null) {
            dto.setColoniaEnvio(dto.getColonia());
        }
        if (dto.getLocalidadEnvio() == null) {
            dto.setLocalidadEnvio(dto.getLocalidad());
        }
        if (dto.getMunicipioEnvio() == null) {
            dto.setMunicipioEnvio(dto.getMunicipio());
        }
        if (dto.getEstadoEnvio() == null) {
            dto.setEstadoEnvio(dto.getEstado());
        }
        if (dto.getPaisEnvio() == null) {
            dto.setPaisEnvio(dto.getPais());
        }
        if (dto.getCodigoEnvio() == null) {
            dto.setCodigoEnvio(dto.getCodigo());
        }
        if (dto.getCveZonaEnvio() == null) {
            dto.setCveZonaEnvio("");
        }
        if (dto.getReferenciaEnvio() == null) {
            dto.setReferenciaEnvio(dto.getReferDir());
        }

        // Impuestos
        if (dto.getDesImpu1() == null) {
            dto.setDesImpu1("N");
        }
        if (dto.getDesImpu2() == null) {
            dto.setDesImpu2("N");
        }
        if (dto.getDesImpu3() == null) {
            dto.setDesImpu3("N");
        }
        if (dto.getDesImpu4() == null) {
            dto.setDesImpu4("N");
        }
        if (dto.getDesImpu5() == null) {
            dto.setDesImpu5("N");
        }
        if (dto.getDesImpu6() == null) {
            dto.setDesImpu6("N");
        }
        if (dto.getDesImpu7() == null) {
            dto.setDesImpu7("N");
        }
        if (dto.getDesImpu8() == null) {
            dto.setDesImpu8("N");
        }
        if (dto.getDesPer() == null) {
            dto.setDesPer("N");
        }

        // Facturación SAT
        if (dto.getUsoCfdi() == null) {
            dto.setUsoCfdi(null);
        }
        if (dto.getCvePaisSat() == null) {
            dto.setCvePaisSat(null);
        }
        if (dto.getNumIdRegFiscal() == null) {
            dto.setNumIdRegFiscal(null);
        }
        if (dto.getFormaDePagoSat() == null) {
            dto.setFormaDePagoSat(null);
        }
        if (dto.getAddendaG() == null) {
            dto.setAddendaG(null);
        }
        if (dto.getAddendaE() == null) {
            dto.setAddendaE(null);
        }
        if (dto.getAddendaT() == null) {
            dto.setAddendaT(null);
        }
        if (dto.getUbicacionR() == null) {
            dto.setUbicacionR(null);
        }
        if (dto.getRegFiscal() == null) {
            dto.setRegFiscal(null);
        }
        if (dto.getValRfc() == null) {
            dto.setValRfc(0);
        }
        if (dto.getNombreComercial() == null) {
            dto.setNombreComercial("");
        }
    }

    private String generarClaveFallback(String prefix) {
        return prefix + "-" + (System.currentTimeMillis() % 1000000);
    }

    // ... (El resto de tus métodos: getClientByClave, getClientsByCveVend, etc., se mantienen igual)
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
        return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body(json);
    }

    @Override
    public ResponseEntity<List<ClientDto>> getAllClients() {
        List<Client> clients = clientRepository.findAll();
        List<ClientDto> clientDtos = clients.stream().map(clientMapper::toDto).collect(Collectors.toList());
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
        return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body(json);
    }
}
