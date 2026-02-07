package com.mx.global.project.mapper;

import com.mx.global.project.dto.ClientDto;
import com.mx.global.project.entity.Client;
import java.util.Arrays;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-07T15:01:39-0600",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.12 (Oracle Corporation)"
)
@Component
public class ClientMapperImpl implements ClientMapper {

    @Override
    public ClientDto toDto(Client client) {
        if ( client == null ) {
            return null;
        }

        ClientDto clientDto = new ClientDto();

        clientDto.setClave( client.getClave() );
        clientDto.setStatus( client.getStatus() );
        clientDto.setNombre( client.getNombre() );
        clientDto.setRfc( client.getRfc() );
        clientDto.setCalle( client.getCalle() );
        clientDto.setNumInt( client.getNumInt() );
        clientDto.setColonia( client.getColonia() );
        clientDto.setCodigo( client.getCodigo() );
        clientDto.setEstado( client.getEstado() );
        clientDto.setTelefono( client.getTelefono() );
        clientDto.setLatEnvio( client.getLatEnvio() );
        clientDto.setLonEnvio( client.getLonEnvio() );
        clientDto.setNumExt( client.getNumExt() );
        clientDto.setCruzamientos( client.getCruzamientos() );
        clientDto.setCruzamientos2( client.getCruzamientos2() );
        clientDto.setLocalidad( client.getLocalidad() );
        clientDto.setMunicipio( client.getMunicipio() );
        clientDto.setPais( client.getPais() );
        clientDto.setNacionalidad( client.getNacionalidad() );
        clientDto.setReferDir( client.getReferDir() );
        clientDto.setClasific( client.getClasific() );
        clientDto.setFax( client.getFax() );
        clientDto.setPagWeb( client.getPagWeb() );
        clientDto.setCurp( client.getCurp() );
        clientDto.setCveZona( client.getCveZona() );
        clientDto.setImprimir( client.getImprimir() );
        clientDto.setMail( client.getMail() );
        clientDto.setNivelSec( client.getNivelSec() );
        clientDto.setEnvioSilen( client.getEnvioSilen() );
        clientDto.setEmailPred( client.getEmailPred() );
        clientDto.setDiaRev( client.getDiaRev() );
        clientDto.setDiaPago( client.getDiaPago() );
        clientDto.setConCredito( client.getConCredito() );
        clientDto.setDiasCred( client.getDiasCred() );
        clientDto.setLimCred( client.getLimCred() );
        clientDto.setSaldo( client.getSaldo() );
        clientDto.setListaPrec( client.getListaPrec() );
        clientDto.setCveBita( client.getCveBita() );
        clientDto.setUltPagoD( client.getUltPagoD() );
        clientDto.setUltPagoM( client.getUltPagoM() );
        clientDto.setUltPagoF( client.getUltPagoF() );
        clientDto.setDescuento( client.getDescuento() );
        clientDto.setUltVentaD( client.getUltVentaD() );
        clientDto.setUltCompM( client.getUltCompM() );
        clientDto.setFchUltCom( client.getFchUltCom() );
        clientDto.setVentas( client.getVentas() );
        clientDto.setCveVend( client.getCveVend() );
        clientDto.setCveObs( client.getCveObs() );
        clientDto.setTipoEmpresa( client.getTipoEmpresa() );
        clientDto.setMatriz( client.getMatriz() );
        clientDto.setProspecto( client.getProspecto() );
        clientDto.setCalleEnvio( client.getCalleEnvio() );
        clientDto.setNumIntEnvio( client.getNumIntEnvio() );
        clientDto.setNumExtEnvio( client.getNumExtEnvio() );
        clientDto.setCruzamientosEnvio( client.getCruzamientosEnvio() );
        clientDto.setCruzamientosEnvio2( client.getCruzamientosEnvio2() );
        clientDto.setColoniaEnvio( client.getColoniaEnvio() );
        clientDto.setLocalidadEnvio( client.getLocalidadEnvio() );
        clientDto.setMunicipioEnvio( client.getMunicipioEnvio() );
        clientDto.setEstadoEnvio( client.getEstadoEnvio() );
        clientDto.setPaisEnvio( client.getPaisEnvio() );
        clientDto.setCodigoEnvio( client.getCodigoEnvio() );
        clientDto.setCveZonaEnvio( client.getCveZonaEnvio() );
        clientDto.setReferenciaEnvio( client.getReferenciaEnvio() );
        clientDto.setCuentaContable( client.getCuentaContable() );
        clientDto.setAddendaF( client.getAddendaF() );
        clientDto.setAddendaD( client.getAddendaD() );
        clientDto.setNamespace( client.getNamespace() );
        clientDto.setMetodoDePago( client.getMetodoDePago() );
        clientDto.setNumCtaPago( client.getNumCtaPago() );
        clientDto.setModelo( client.getModelo() );
        clientDto.setDesImpu1( client.getDesImpu1() );
        clientDto.setDesImpu2( client.getDesImpu2() );
        clientDto.setDesImpu3( client.getDesImpu3() );
        clientDto.setDesImpu4( client.getDesImpu4() );
        clientDto.setDesImpu5( client.getDesImpu5() );
        clientDto.setDesImpu6( client.getDesImpu6() );
        clientDto.setDesImpu7( client.getDesImpu7() );
        clientDto.setDesImpu8( client.getDesImpu8() );
        clientDto.setDesPer( client.getDesPer() );
        clientDto.setLatGeneral( client.getLatGeneral() );
        clientDto.setLonGeneral( client.getLonGeneral() );
        clientDto.setUuid( client.getUuid() );
        clientDto.setVersionSinc( client.getVersionSinc() );
        clientDto.setUsoCfdi( client.getUsoCfdi() );
        clientDto.setCvePaisSat( client.getCvePaisSat() );
        clientDto.setNumIdRegFiscal( client.getNumIdRegFiscal() );
        clientDto.setFormaDePagoSat( client.getFormaDePagoSat() );
        clientDto.setAddendaG( client.getAddendaG() );
        clientDto.setAddendaE( client.getAddendaE() );
        clientDto.setAddendaT( client.getAddendaT() );
        byte[] ubicacionR = client.getUbicacionR();
        if ( ubicacionR != null ) {
            clientDto.setUbicacionR( Arrays.copyOf( ubicacionR, ubicacionR.length ) );
        }
        clientDto.setRegFiscal( client.getRegFiscal() );
        clientDto.setValRfc( client.getValRfc() );
        clientDto.setNombreComercial( client.getNombreComercial() );

        return clientDto;
    }

    @Override
    public Client toEntity(ClientDto clientDto) {
        if ( clientDto == null ) {
            return null;
        }

        Client.ClientBuilder client = Client.builder();

        client.clave( clientDto.getClave() );
        client.status( clientDto.getStatus() );
        client.nombre( clientDto.getNombre() );
        client.rfc( clientDto.getRfc() );
        client.calle( clientDto.getCalle() );
        client.numInt( clientDto.getNumInt() );
        client.colonia( clientDto.getColonia() );
        client.codigo( clientDto.getCodigo() );
        client.estado( clientDto.getEstado() );
        client.telefono( clientDto.getTelefono() );
        client.latEnvio( clientDto.getLatEnvio() );
        client.lonEnvio( clientDto.getLonEnvio() );
        client.numExt( clientDto.getNumExt() );
        client.cruzamientos( clientDto.getCruzamientos() );
        client.cruzamientos2( clientDto.getCruzamientos2() );
        client.localidad( clientDto.getLocalidad() );
        client.municipio( clientDto.getMunicipio() );
        client.pais( clientDto.getPais() );
        client.nacionalidad( clientDto.getNacionalidad() );
        client.referDir( clientDto.getReferDir() );
        client.clasific( clientDto.getClasific() );
        client.fax( clientDto.getFax() );
        client.pagWeb( clientDto.getPagWeb() );
        client.curp( clientDto.getCurp() );
        client.cveZona( clientDto.getCveZona() );
        client.imprimir( clientDto.getImprimir() );
        client.mail( clientDto.getMail() );
        client.nivelSec( clientDto.getNivelSec() );
        client.envioSilen( clientDto.getEnvioSilen() );
        client.emailPred( clientDto.getEmailPred() );
        client.diaRev( clientDto.getDiaRev() );
        client.diaPago( clientDto.getDiaPago() );
        client.conCredito( clientDto.getConCredito() );
        client.diasCred( clientDto.getDiasCred() );
        client.limCred( clientDto.getLimCred() );
        client.saldo( clientDto.getSaldo() );
        client.listaPrec( clientDto.getListaPrec() );
        client.cveBita( clientDto.getCveBita() );
        client.ultPagoD( clientDto.getUltPagoD() );
        client.ultPagoM( clientDto.getUltPagoM() );
        client.ultPagoF( clientDto.getUltPagoF() );
        client.descuento( clientDto.getDescuento() );
        client.ultVentaD( clientDto.getUltVentaD() );
        client.ultCompM( clientDto.getUltCompM() );
        client.fchUltCom( clientDto.getFchUltCom() );
        client.ventas( clientDto.getVentas() );
        client.cveVend( clientDto.getCveVend() );
        client.cveObs( clientDto.getCveObs() );
        client.tipoEmpresa( clientDto.getTipoEmpresa() );
        client.matriz( clientDto.getMatriz() );
        client.prospecto( clientDto.getProspecto() );
        client.calleEnvio( clientDto.getCalleEnvio() );
        client.numIntEnvio( clientDto.getNumIntEnvio() );
        client.numExtEnvio( clientDto.getNumExtEnvio() );
        client.cruzamientosEnvio( clientDto.getCruzamientosEnvio() );
        client.cruzamientosEnvio2( clientDto.getCruzamientosEnvio2() );
        client.coloniaEnvio( clientDto.getColoniaEnvio() );
        client.localidadEnvio( clientDto.getLocalidadEnvio() );
        client.municipioEnvio( clientDto.getMunicipioEnvio() );
        client.estadoEnvio( clientDto.getEstadoEnvio() );
        client.paisEnvio( clientDto.getPaisEnvio() );
        client.codigoEnvio( clientDto.getCodigoEnvio() );
        client.cveZonaEnvio( clientDto.getCveZonaEnvio() );
        client.referenciaEnvio( clientDto.getReferenciaEnvio() );
        client.cuentaContable( clientDto.getCuentaContable() );
        client.addendaF( clientDto.getAddendaF() );
        client.addendaD( clientDto.getAddendaD() );
        client.namespace( clientDto.getNamespace() );
        client.metodoDePago( clientDto.getMetodoDePago() );
        client.numCtaPago( clientDto.getNumCtaPago() );
        client.modelo( clientDto.getModelo() );
        client.desImpu1( clientDto.getDesImpu1() );
        client.desImpu2( clientDto.getDesImpu2() );
        client.desImpu3( clientDto.getDesImpu3() );
        client.desImpu4( clientDto.getDesImpu4() );
        client.desImpu5( clientDto.getDesImpu5() );
        client.desImpu6( clientDto.getDesImpu6() );
        client.desImpu7( clientDto.getDesImpu7() );
        client.desImpu8( clientDto.getDesImpu8() );
        client.desPer( clientDto.getDesPer() );
        client.latGeneral( clientDto.getLatGeneral() );
        client.lonGeneral( clientDto.getLonGeneral() );
        client.uuid( clientDto.getUuid() );
        client.versionSinc( clientDto.getVersionSinc() );
        client.usoCfdi( clientDto.getUsoCfdi() );
        client.cvePaisSat( clientDto.getCvePaisSat() );
        client.numIdRegFiscal( clientDto.getNumIdRegFiscal() );
        client.formaDePagoSat( clientDto.getFormaDePagoSat() );
        client.addendaG( clientDto.getAddendaG() );
        client.addendaE( clientDto.getAddendaE() );
        client.addendaT( clientDto.getAddendaT() );
        byte[] ubicacionR = clientDto.getUbicacionR();
        if ( ubicacionR != null ) {
            client.ubicacionR( Arrays.copyOf( ubicacionR, ubicacionR.length ) );
        }
        client.regFiscal( clientDto.getRegFiscal() );
        client.valRfc( clientDto.getValRfc() );
        client.nombreComercial( clientDto.getNombreComercial() );

        return client.build();
    }
}
