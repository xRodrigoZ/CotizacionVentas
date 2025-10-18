package com.mx.global.project.mapper;

import com.mx.global.project.dto.ClientDto;
import com.mx.global.project.entity.Client;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-17T22:24:09-0600",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 20.0.2 (Oracle Corporation)"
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
        clientDto.setRFC( client.getRFC() );
        clientDto.setCalle( client.getCalle() );
        clientDto.setNumInterior( client.getNumInterior() );
        clientDto.setNumExterior( client.getNumExterior() );
        clientDto.setCruzamiento1( client.getCruzamiento1() );
        clientDto.setCruzamiento2( client.getCruzamiento2() );
        clientDto.setColonia( client.getColonia() );
        clientDto.setCodigo( client.getCodigo() );
        clientDto.setLocalidad( client.getLocalidad() );
        clientDto.setMunicipio( client.getMunicipio() );
        clientDto.setEstado( client.getEstado() );
        clientDto.setPais( client.getPais() );
        clientDto.setNacionalidad( client.getNacionalidad() );
        clientDto.setReferdir( client.getReferdir() );
        clientDto.setTelefono( client.getTelefono() );
        clientDto.setClasificacion( client.getClasificacion() );
        clientDto.setFax( client.getFax() );
        clientDto.setPaginaWeb( client.getPaginaWeb() );
        clientDto.setCURP( client.getCURP() );
        clientDto.setCveZona( client.getCveZona() );
        clientDto.setImprimir( client.getImprimir() );
        clientDto.setMail( client.getMail() );
        clientDto.setNivelSec( client.getNivelSec() );
        clientDto.setEnvioSilencio( client.getEnvioSilencio() );
        clientDto.setEmailPred( client.getEmailPred() );
        clientDto.setDiaRev( client.getDiaRev() );
        clientDto.setDiaPago( client.getDiaPago() );
        clientDto.setConCredito( client.getConCredito() );
        clientDto.setDiasCredito( client.getDiasCredito() );
        clientDto.setLimCredito( client.getLimCredito() );
        clientDto.setSaldo( client.getSaldo() );
        clientDto.setListaPrecio( client.getListaPrecio() );
        clientDto.setCveBita( client.getCveBita() );
        clientDto.setUltPagoD( client.getUltPagoD() );
        clientDto.setUltPagoM( client.getUltPagoM() );
        clientDto.setUltPagoF( client.getUltPagoF() );
        clientDto.setDescuento( client.getDescuento() );
        clientDto.setUltVentaD( client.getUltVentaD() );
        clientDto.setUltCompM( client.getUltCompM() );
        clientDto.setFchUltComp( client.getFchUltComp() );
        clientDto.setVentas( client.getVentas() );
        clientDto.setCveVendedor( client.getCveVendedor() );
        clientDto.setCveObservacion( client.getCveObservacion() );
        clientDto.setTipoEmpresa( client.getTipoEmpresa() );
        clientDto.setMatriz( client.getMatriz() );
        clientDto.setProspecto( client.getProspecto() );
        clientDto.setCalleEnvio( client.getCalleEnvio() );
        clientDto.setNumIntEnvio( client.getNumIntEnvio() );
        clientDto.setNumExtEnvio( client.getNumExtEnvio() );
        clientDto.setCruzamientoEnvio1( client.getCruzamientoEnvio1() );
        clientDto.setCruzamientoEnvio2( client.getCruzamientoEnvio2() );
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
        clientDto.setLatEnvio( client.getLatEnvio() );
        clientDto.setLonEnvio( client.getLonEnvio() );
        clientDto.setUuid( client.getUuid() );
        clientDto.setVersionSinc( client.getVersionSinc() );
        clientDto.setUsoCFDI( client.getUsoCFDI() );
        clientDto.setCvePaisSat( client.getCvePaisSat() );
        clientDto.setNumIdRegFiscal( client.getNumIdRegFiscal() );
        clientDto.setFormaDePagoSat( client.getFormaDePagoSat() );
        clientDto.setAddendaG( client.getAddendaG() );
        clientDto.setAddendaE( client.getAddendaE() );
        clientDto.setAddendaT( client.getAddendaT() );
        clientDto.setUbicacionR( client.getUbicacionR() );
        clientDto.setRegFiscal( client.getRegFiscal() );
        clientDto.setValRFC( client.getValRFC() );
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
        client.RFC( clientDto.getRFC() );
        client.calle( clientDto.getCalle() );
        client.numInterior( clientDto.getNumInterior() );
        client.numExterior( clientDto.getNumExterior() );
        client.cruzamiento1( clientDto.getCruzamiento1() );
        client.cruzamiento2( clientDto.getCruzamiento2() );
        client.colonia( clientDto.getColonia() );
        client.codigo( clientDto.getCodigo() );
        client.localidad( clientDto.getLocalidad() );
        client.municipio( clientDto.getMunicipio() );
        client.estado( clientDto.getEstado() );
        client.pais( clientDto.getPais() );
        client.nacionalidad( clientDto.getNacionalidad() );
        client.referdir( clientDto.getReferdir() );
        client.telefono( clientDto.getTelefono() );
        client.clasificacion( clientDto.getClasificacion() );
        client.fax( clientDto.getFax() );
        client.paginaWeb( clientDto.getPaginaWeb() );
        client.CURP( clientDto.getCURP() );
        client.cveZona( clientDto.getCveZona() );
        client.imprimir( clientDto.getImprimir() );
        client.mail( clientDto.getMail() );
        client.nivelSec( clientDto.getNivelSec() );
        client.envioSilencio( clientDto.getEnvioSilencio() );
        client.emailPred( clientDto.getEmailPred() );
        client.diaRev( clientDto.getDiaRev() );
        client.diaPago( clientDto.getDiaPago() );
        client.conCredito( clientDto.getConCredito() );
        client.diasCredito( clientDto.getDiasCredito() );
        client.limCredito( clientDto.getLimCredito() );
        client.saldo( clientDto.getSaldo() );
        client.listaPrecio( clientDto.getListaPrecio() );
        client.cveBita( clientDto.getCveBita() );
        client.ultPagoD( clientDto.getUltPagoD() );
        client.ultPagoM( clientDto.getUltPagoM() );
        client.ultPagoF( clientDto.getUltPagoF() );
        client.descuento( clientDto.getDescuento() );
        client.ultVentaD( clientDto.getUltVentaD() );
        client.ultCompM( clientDto.getUltCompM() );
        client.fchUltComp( clientDto.getFchUltComp() );
        client.ventas( clientDto.getVentas() );
        client.cveVendedor( clientDto.getCveVendedor() );
        client.cveObservacion( clientDto.getCveObservacion() );
        client.tipoEmpresa( clientDto.getTipoEmpresa() );
        client.matriz( clientDto.getMatriz() );
        client.prospecto( clientDto.getProspecto() );
        client.calleEnvio( clientDto.getCalleEnvio() );
        client.numIntEnvio( clientDto.getNumIntEnvio() );
        client.numExtEnvio( clientDto.getNumExtEnvio() );
        client.cruzamientoEnvio1( clientDto.getCruzamientoEnvio1() );
        client.cruzamientoEnvio2( clientDto.getCruzamientoEnvio2() );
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
        client.latEnvio( clientDto.getLatEnvio() );
        client.lonEnvio( clientDto.getLonEnvio() );
        client.uuid( clientDto.getUuid() );
        client.versionSinc( clientDto.getVersionSinc() );
        client.usoCFDI( clientDto.getUsoCFDI() );
        client.cvePaisSat( clientDto.getCvePaisSat() );
        client.numIdRegFiscal( clientDto.getNumIdRegFiscal() );
        client.formaDePagoSat( clientDto.getFormaDePagoSat() );
        client.addendaG( clientDto.getAddendaG() );
        client.addendaE( clientDto.getAddendaE() );
        client.addendaT( clientDto.getAddendaT() );
        client.ubicacionR( clientDto.getUbicacionR() );
        client.regFiscal( clientDto.getRegFiscal() );
        client.valRFC( clientDto.getValRFC() );
        client.nombreComercial( clientDto.getNombreComercial() );

        return client.build();
    }
}
