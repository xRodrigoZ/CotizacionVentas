package com.mx.global.project.service;

import com.mx.global.project.dto.ClientDto;
import com.mx.global.project.entity.Client;
import com.mx.global.project.mapper.ClientMapper;
import com.mx.global.project.repository.ClientRepository;
import com.mx.global.project.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClientServiceImpl implements ClientService {

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    @Autowired
    public ClientServiceImpl(ClientRepository clientRepository, ClientMapper clientMapper) {
        this.clientRepository = clientRepository;
        this.clientMapper = clientMapper;
    }

    @Override
    public ResponseEntity<ClientDto> createClient(ClientDto clientDto) {
        Client client = clientMapper.toEntity(clientDto);
        Client savedClient = clientRepository.save(client);
        ClientDto savedClientDto = clientMapper.toDto(savedClient);
        return ResponseEntity.ok(savedClientDto);
    }

    @Override
    public ResponseEntity<ClientDto> updateClient(String clave, ClientDto clientDto) {
        Client existingClient = clientRepository.findById(clave)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con clave: " + clave));

        existingClient.setClave(clientDto.getClave());
        existingClient.setStatus(clientDto.getStatus());
        existingClient.setNombre(clientDto.getNombre());
        existingClient.setRFC(clientDto.getRFC());
        existingClient.setCalle(clientDto.getCalle());
        existingClient.setNumInterior(clientDto.getNumInterior());
        existingClient.setNumExterior(clientDto.getNumExterior());
        existingClient.setCruzamiento1(clientDto.getCruzamiento1());
        existingClient.setCruzamiento2(clientDto.getCruzamiento2());
        existingClient.setColonia(clientDto.getColonia());
        existingClient.setCodigo(clientDto.getCodigo());
        existingClient.setLocalidad(clientDto.getLocalidad());
        existingClient.setMunicipio(clientDto.getMunicipio());
        existingClient.setEstado(clientDto.getEstado());
        existingClient.setPais(clientDto.getPais());
        existingClient.setNacionalidad(clientDto.getNacionalidad());
        existingClient.setReferdir(clientDto.getReferdir());
        existingClient.setTelefono(clientDto.getTelefono());
        existingClient.setClasificacion(clientDto.getClasificacion());
        existingClient.setFax(clientDto.getFax());
        existingClient.setPaginaWeb(clientDto.getPaginaWeb());
        existingClient.setCURP(clientDto.getCURP());
        existingClient.setCveZona(clientDto.getCveZona());
        existingClient.setImprimir(clientDto.getImprimir());
        existingClient.setMail(clientDto.getMail());
        existingClient.setNivelSec(clientDto.getNivelSec());
        existingClient.setEnvioSilencio(clientDto.getEnvioSilencio());
        existingClient.setEmailPred(clientDto.getEmailPred());
        existingClient.setDiaRev(clientDto.getDiaRev());
        existingClient.setDiaPago(clientDto.getDiaPago());
        existingClient.setConCredito(clientDto.getConCredito());
        existingClient.setDiasCredito(clientDto.getDiasCredito());
        existingClient.setLimCredito(clientDto.getLimCredito());
        existingClient.setSaldo(clientDto.getSaldo());
        existingClient.setListaPrecio(clientDto.getListaPrecio());
        existingClient.setCveBita(clientDto.getCveBita());
        existingClient.setUltPagoD(clientDto.getUltPagoD());
        existingClient.setUltPagoM(clientDto.getUltPagoM());
        existingClient.setUltPagoF(clientDto.getUltPagoF());
        existingClient.setDescuento(clientDto.getDescuento());
        existingClient.setUltVentaD(clientDto.getUltVentaD());
        existingClient.setUltCompM(clientDto.getUltCompM());
        existingClient.setFchUltComp(clientDto.getFchUltComp());
        existingClient.setVentas(clientDto.getVentas());
        existingClient.setCveVendedor(clientDto.getCveVendedor());
        existingClient.setCveObservacion(clientDto.getCveObservacion());
        existingClient.setTipoEmpresa(clientDto.getTipoEmpresa());
        existingClient.setMatriz(clientDto.getMatriz());
        existingClient.setProspecto(clientDto.getProspecto());

        existingClient.setCalleEnvio(clientDto.getCalleEnvio());
        existingClient.setNumIntEnvio(clientDto.getNumIntEnvio());
        existingClient.setNumExtEnvio(clientDto.getNumExtEnvio());
        existingClient.setCruzamientoEnvio1(clientDto.getCruzamientoEnvio1());
        existingClient.setCruzamientoEnvio2(clientDto.getCruzamientoEnvio2());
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
        existingClient.setUsoCFDI(clientDto.getUsoCFDI());
        existingClient.setCvePaisSat(clientDto.getCvePaisSat());
        existingClient.setNumIdRegFiscal(clientDto.getNumIdRegFiscal());
        existingClient.setFormaDePagoSat(clientDto.getFormaDePagoSat());
        existingClient.setAddendaG(clientDto.getAddendaG());
        existingClient.setAddendaE(clientDto.getAddendaE());
        existingClient.setAddendaT(clientDto.getAddendaT());
        existingClient.setUbicacionR(clientDto.getUbicacionR());
        existingClient.setRegFiscal(clientDto.getRegFiscal());
        existingClient.setValRFC(clientDto.getValRFC());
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
}
