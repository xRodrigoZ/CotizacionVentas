package com.mx.global.project.mapper;

import com.mx.global.project.dto.FacturaDto;
import com.mx.global.project.entity.Factura;
import java.time.LocalDateTime;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-07T15:01:40-0600",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.12 (Oracle Corporation)"
)
@Component
public class FacturaMapperImpl implements FacturaMapper {

    @Override
    public FacturaDto toDto(Factura factura) {
        if ( factura == null ) {
            return null;
        }

        String cveDoc = null;
        String tipDoc = null;
        String cveClpv = null;
        String status = null;
        LocalDateTime fechaDoc = null;
        Double canTot = null;
        String rfc = null;

        cveDoc = factura.getCveDoc();
        tipDoc = factura.getTipDoc();
        cveClpv = factura.getCveClpv();
        status = factura.getStatus();
        fechaDoc = factura.getFechaDoc();
        canTot = factura.getCanTot();
        rfc = factura.getRfc();

        FacturaDto facturaDto = new FacturaDto( cveDoc, tipDoc, cveClpv, status, fechaDoc, canTot, rfc );

        facturaDto.setDatMostr( factura.getDatMostr() );
        facturaDto.setCveVend( factura.getCveVend() );
        facturaDto.setCvePedi( factura.getCvePedi() );
        facturaDto.setFechaEnt( factura.getFechaEnt() );
        facturaDto.setFechaVen( factura.getFechaVen() );
        facturaDto.setFechaCancela( factura.getFechaCancela() );
        facturaDto.setImpTot1( factura.getImpTot1() );
        facturaDto.setImpTot2( factura.getImpTot2() );
        facturaDto.setImpTot3( factura.getImpTot3() );
        facturaDto.setImpTot4( factura.getImpTot4() );
        facturaDto.setImpTot5( factura.getImpTot5() );
        facturaDto.setImpTot6( factura.getImpTot6() );
        facturaDto.setImpTot7( factura.getImpTot7() );
        facturaDto.setImpTot8( factura.getImpTot8() );
        facturaDto.setDesTot( factura.getDesTot() );
        facturaDto.setDesFin( factura.getDesFin() );
        facturaDto.setComTot( factura.getComTot() );
        facturaDto.setCondicion( factura.getCondicion() );
        facturaDto.setCveObs( factura.getCveObs() );
        facturaDto.setNumAlma( factura.getNumAlma() );
        facturaDto.setActCxc( factura.getActCxc() );
        facturaDto.setActCoi( factura.getActCoi() );
        facturaDto.setEnlazado( factura.getEnlazado() );
        facturaDto.setTipDocE( factura.getTipDocE() );
        facturaDto.setNumMoned( factura.getNumMoned() );
        facturaDto.setTipCamb( factura.getTipCamb() );
        facturaDto.setNumPagos( factura.getNumPagos() );
        facturaDto.setFechaElab( factura.getFechaElab() );
        facturaDto.setPrimerPago( factura.getPrimerPago() );
        facturaDto.setCtlPol( factura.getCtlPol() );
        facturaDto.setEscfd( factura.getEscfd() );
        facturaDto.setAutoriza( factura.getAutoriza() );
        facturaDto.setSerie( factura.getSerie() );
        facturaDto.setFolio( factura.getFolio() );
        facturaDto.setAutoAnio( factura.getAutoAnio() );
        facturaDto.setDatEnvio( factura.getDatEnvio() );
        facturaDto.setContado( factura.getContado() );
        facturaDto.setCveBita( factura.getCveBita() );
        facturaDto.setBloq( factura.getBloq() );
        facturaDto.setFormaEnvio( factura.getFormaEnvio() );
        facturaDto.setDesFinPorc( factura.getDesFinPorc() );
        facturaDto.setDesTotPorc( factura.getDesTotPorc() );
        facturaDto.setImporte( factura.getImporte() );
        facturaDto.setComTotPorc( factura.getComTotPorc() );
        facturaDto.setMetodoDePago( factura.getMetodoDePago() );
        facturaDto.setNumCtaPago( factura.getNumCtaPago() );
        facturaDto.setTipDocAnt( factura.getTipDocAnt() );
        facturaDto.setDocAnt( factura.getDocAnt() );
        facturaDto.setTipDocSig( factura.getTipDocSig() );
        facturaDto.setDocSig( factura.getDocSig() );
        facturaDto.setUuid( factura.getUuid() );
        facturaDto.setVersionSinc( factura.getVersionSinc() );
        facturaDto.setFormaDePagoSat( factura.getFormaDePagoSat() );
        facturaDto.setUsoCfdi( factura.getUsoCfdi() );
        facturaDto.setNumAlmDes( factura.getNumAlmDes() );
        facturaDto.setTipTraslado( factura.getTipTraslado() );
        facturaDto.setTipFac( factura.getTipFac() );
        facturaDto.setRegFisc( factura.getRegFisc() );

        return facturaDto;
    }

    @Override
    public Factura toEntity(FacturaDto facturaDto) {
        if ( facturaDto == null ) {
            return null;
        }

        Factura factura = new Factura();

        factura.setCveDoc( facturaDto.getCveDoc() );
        factura.setTipDoc( facturaDto.getTipDoc() );
        factura.setCveClpv( facturaDto.getCveClpv() );
        factura.setStatus( facturaDto.getStatus() );
        factura.setDatMostr( facturaDto.getDatMostr() );
        factura.setCveVend( facturaDto.getCveVend() );
        factura.setCvePedi( facturaDto.getCvePedi() );
        factura.setFechaDoc( facturaDto.getFechaDoc() );
        factura.setFechaEnt( facturaDto.getFechaEnt() );
        factura.setFechaVen( facturaDto.getFechaVen() );
        factura.setFechaCancela( facturaDto.getFechaCancela() );
        factura.setCanTot( facturaDto.getCanTot() );
        factura.setImpTot1( facturaDto.getImpTot1() );
        factura.setImpTot2( facturaDto.getImpTot2() );
        factura.setImpTot3( facturaDto.getImpTot3() );
        factura.setImpTot4( facturaDto.getImpTot4() );
        factura.setImpTot5( facturaDto.getImpTot5() );
        factura.setImpTot6( facturaDto.getImpTot6() );
        factura.setImpTot7( facturaDto.getImpTot7() );
        factura.setImpTot8( facturaDto.getImpTot8() );
        factura.setDesTot( facturaDto.getDesTot() );
        factura.setDesFin( facturaDto.getDesFin() );
        factura.setComTot( facturaDto.getComTot() );
        factura.setCondicion( facturaDto.getCondicion() );
        factura.setCveObs( facturaDto.getCveObs() );
        factura.setNumAlma( facturaDto.getNumAlma() );
        factura.setActCxc( facturaDto.getActCxc() );
        factura.setActCoi( facturaDto.getActCoi() );
        factura.setEnlazado( facturaDto.getEnlazado() );
        factura.setTipDocE( facturaDto.getTipDocE() );
        factura.setNumMoned( facturaDto.getNumMoned() );
        factura.setTipCamb( facturaDto.getTipCamb() );
        factura.setNumPagos( facturaDto.getNumPagos() );
        factura.setFechaElab( facturaDto.getFechaElab() );
        factura.setPrimerPago( facturaDto.getPrimerPago() );
        factura.setRfc( facturaDto.getRfc() );
        factura.setCtlPol( facturaDto.getCtlPol() );
        factura.setEscfd( facturaDto.getEscfd() );
        factura.setAutoriza( facturaDto.getAutoriza() );
        factura.setSerie( facturaDto.getSerie() );
        factura.setFolio( facturaDto.getFolio() );
        factura.setAutoAnio( facturaDto.getAutoAnio() );
        factura.setDatEnvio( facturaDto.getDatEnvio() );
        factura.setContado( facturaDto.getContado() );
        factura.setCveBita( facturaDto.getCveBita() );
        factura.setBloq( facturaDto.getBloq() );
        factura.setFormaEnvio( facturaDto.getFormaEnvio() );
        factura.setDesFinPorc( facturaDto.getDesFinPorc() );
        factura.setDesTotPorc( facturaDto.getDesTotPorc() );
        factura.setImporte( facturaDto.getImporte() );
        factura.setComTotPorc( facturaDto.getComTotPorc() );
        factura.setMetodoDePago( facturaDto.getMetodoDePago() );
        factura.setNumCtaPago( facturaDto.getNumCtaPago() );
        factura.setTipDocAnt( facturaDto.getTipDocAnt() );
        factura.setDocAnt( facturaDto.getDocAnt() );
        factura.setTipDocSig( facturaDto.getTipDocSig() );
        factura.setDocSig( facturaDto.getDocSig() );
        factura.setUuid( facturaDto.getUuid() );
        factura.setVersionSinc( facturaDto.getVersionSinc() );
        factura.setFormaDePagoSat( facturaDto.getFormaDePagoSat() );
        factura.setUsoCfdi( facturaDto.getUsoCfdi() );
        factura.setNumAlmDes( facturaDto.getNumAlmDes() );
        factura.setTipTraslado( facturaDto.getTipTraslado() );
        factura.setTipFac( facturaDto.getTipFac() );
        factura.setRegFisc( facturaDto.getRegFisc() );

        return factura;
    }
}
