package com.mx.global.project.mapper;

import com.mx.global.project.dto.ParFactP01Dto;
import com.mx.global.project.entity.ParFactP01;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-07T15:01:40-0600",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.12 (Oracle Corporation)"
)
@Component
public class ParFactP01MapperImpl implements ParFactP01Mapper {

    @Override
    public ParFactP01Dto toDto(ParFactP01 parFactP01) {
        if ( parFactP01 == null ) {
            return null;
        }

        String cveDoc = null;
        Integer numPar = null;
        String cveArt = null;
        Double cant = null;
        Double pxs = null;
        Double prec = null;

        cveDoc = parFactP01.getCveDoc();
        numPar = parFactP01.getNumPar();
        cveArt = parFactP01.getCveArt();
        cant = parFactP01.getCant();
        pxs = parFactP01.getPxs();
        prec = parFactP01.getPrec();

        ParFactP01Dto parFactP01Dto = new ParFactP01Dto( cveDoc, numPar, cveArt, cant, pxs, prec );

        parFactP01Dto.setCost( parFactP01.getCost() );
        parFactP01Dto.setImpu1( parFactP01.getImpu1() );
        parFactP01Dto.setImpu2( parFactP01.getImpu2() );
        parFactP01Dto.setImpu3( parFactP01.getImpu3() );
        parFactP01Dto.setImpu4( parFactP01.getImpu4() );
        parFactP01Dto.setImpu5( parFactP01.getImpu5() );
        parFactP01Dto.setImpu6( parFactP01.getImpu6() );
        parFactP01Dto.setImpu7( parFactP01.getImpu7() );
        parFactP01Dto.setImpu8( parFactP01.getImpu8() );
        parFactP01Dto.setImp1Apla( parFactP01.getImp1Apla() );
        parFactP01Dto.setImp2Apla( parFactP01.getImp2Apla() );
        parFactP01Dto.setImp3Apla( parFactP01.getImp3Apla() );
        parFactP01Dto.setImp4Apla( parFactP01.getImp4Apla() );
        parFactP01Dto.setImp5Apla( parFactP01.getImp5Apla() );
        parFactP01Dto.setImp6Apla( parFactP01.getImp6Apla() );
        parFactP01Dto.setImp7Apla( parFactP01.getImp7Apla() );
        parFactP01Dto.setImp8Apla( parFactP01.getImp8Apla() );
        parFactP01Dto.setTotimp1( parFactP01.getTotimp1() );
        parFactP01Dto.setTotimp2( parFactP01.getTotimp2() );
        parFactP01Dto.setTotimp3( parFactP01.getTotimp3() );
        parFactP01Dto.setTotimp4( parFactP01.getTotimp4() );
        parFactP01Dto.setTotimp5( parFactP01.getTotimp5() );
        parFactP01Dto.setTotimp6( parFactP01.getTotimp6() );
        parFactP01Dto.setTotimp7( parFactP01.getTotimp7() );
        parFactP01Dto.setTotimp8( parFactP01.getTotimp8() );
        parFactP01Dto.setDesc1( parFactP01.getDesc1() );
        parFactP01Dto.setDesc2( parFactP01.getDesc2() );
        parFactP01Dto.setDesc3( parFactP01.getDesc3() );
        parFactP01Dto.setComi( parFactP01.getComi() );
        parFactP01Dto.setApar( parFactP01.getApar() );
        parFactP01Dto.setActInv( parFactP01.getActInv() );
        parFactP01Dto.setNumAlm( parFactP01.getNumAlm() );
        parFactP01Dto.setPolitApli( parFactP01.getPolitApli() );
        parFactP01Dto.setTipCam( parFactP01.getTipCam() );
        parFactP01Dto.setUniVenta( parFactP01.getUniVenta() );
        parFactP01Dto.setTipoProd( parFactP01.getTipoProd() );
        parFactP01Dto.setCveObs( parFactP01.getCveObs() );
        parFactP01Dto.setRegSerie( parFactP01.getRegSerie() );
        parFactP01Dto.seteLtpd( parFactP01.geteLtpd() );
        parFactP01Dto.setTipoElem( parFactP01.getTipoElem() );
        parFactP01Dto.setNumMov( parFactP01.getNumMov() );
        parFactP01Dto.setTotPartida( parFactP01.getTotPartida() );
        parFactP01Dto.setImprimir( parFactP01.getImprimir() );
        parFactP01Dto.setManIeps( parFactP01.getManIeps() );
        parFactP01Dto.setAplManImp( parFactP01.getAplManImp() );
        parFactP01Dto.setCuotaIeps( parFactP01.getCuotaIeps() );
        parFactP01Dto.setAplManIeps( parFactP01.getAplManIeps() );
        parFactP01Dto.setMtoPorc( parFactP01.getMtoPorc() );
        parFactP01Dto.setMtoCuota( parFactP01.getMtoCuota() );
        parFactP01Dto.setCveEsq( parFactP01.getCveEsq() );
        parFactP01Dto.setDescrArt( parFactP01.getDescrArt() );
        parFactP01Dto.setUuid( parFactP01.getUuid() );
        parFactP01Dto.setVersionSinc( parFactP01.getVersionSinc() );
        parFactP01Dto.setPrecNeto( parFactP01.getPrecNeto() );
        parFactP01Dto.setIdRelacion( parFactP01.getIdRelacion() );
        parFactP01Dto.setCveProdserv( parFactP01.getCveProdserv() );
        parFactP01Dto.setCveUnidad( parFactP01.getCveUnidad() );

        return parFactP01Dto;
    }

    @Override
    public ParFactP01 toEntity(ParFactP01Dto parFactP01Dto) {
        if ( parFactP01Dto == null ) {
            return null;
        }

        ParFactP01 parFactP01 = new ParFactP01();

        parFactP01.setCveDoc( parFactP01Dto.getCveDoc() );
        parFactP01.setNumPar( parFactP01Dto.getNumPar() );
        parFactP01.setCveArt( parFactP01Dto.getCveArt() );
        parFactP01.setCant( parFactP01Dto.getCant() );
        parFactP01.setPxs( parFactP01Dto.getPxs() );
        parFactP01.setPrec( parFactP01Dto.getPrec() );
        parFactP01.setCost( parFactP01Dto.getCost() );
        parFactP01.setImpu1( parFactP01Dto.getImpu1() );
        parFactP01.setImpu2( parFactP01Dto.getImpu2() );
        parFactP01.setImpu3( parFactP01Dto.getImpu3() );
        parFactP01.setImpu4( parFactP01Dto.getImpu4() );
        parFactP01.setImpu5( parFactP01Dto.getImpu5() );
        parFactP01.setImpu6( parFactP01Dto.getImpu6() );
        parFactP01.setImpu7( parFactP01Dto.getImpu7() );
        parFactP01.setImpu8( parFactP01Dto.getImpu8() );
        parFactP01.setImp1Apla( parFactP01Dto.getImp1Apla() );
        parFactP01.setImp2Apla( parFactP01Dto.getImp2Apla() );
        parFactP01.setImp3Apla( parFactP01Dto.getImp3Apla() );
        parFactP01.setImp4Apla( parFactP01Dto.getImp4Apla() );
        parFactP01.setImp5Apla( parFactP01Dto.getImp5Apla() );
        parFactP01.setImp6Apla( parFactP01Dto.getImp6Apla() );
        parFactP01.setImp7Apla( parFactP01Dto.getImp7Apla() );
        parFactP01.setImp8Apla( parFactP01Dto.getImp8Apla() );
        parFactP01.setTotimp1( parFactP01Dto.getTotimp1() );
        parFactP01.setTotimp2( parFactP01Dto.getTotimp2() );
        parFactP01.setTotimp3( parFactP01Dto.getTotimp3() );
        parFactP01.setTotimp4( parFactP01Dto.getTotimp4() );
        parFactP01.setTotimp5( parFactP01Dto.getTotimp5() );
        parFactP01.setTotimp6( parFactP01Dto.getTotimp6() );
        parFactP01.setTotimp7( parFactP01Dto.getTotimp7() );
        parFactP01.setTotimp8( parFactP01Dto.getTotimp8() );
        parFactP01.setDesc1( parFactP01Dto.getDesc1() );
        parFactP01.setDesc2( parFactP01Dto.getDesc2() );
        parFactP01.setDesc3( parFactP01Dto.getDesc3() );
        parFactP01.setComi( parFactP01Dto.getComi() );
        parFactP01.setApar( parFactP01Dto.getApar() );
        parFactP01.setActInv( parFactP01Dto.getActInv() );
        parFactP01.setNumAlm( parFactP01Dto.getNumAlm() );
        parFactP01.setPolitApli( parFactP01Dto.getPolitApli() );
        parFactP01.setTipCam( parFactP01Dto.getTipCam() );
        parFactP01.setUniVenta( parFactP01Dto.getUniVenta() );
        parFactP01.setTipoProd( parFactP01Dto.getTipoProd() );
        parFactP01.setCveObs( parFactP01Dto.getCveObs() );
        parFactP01.setRegSerie( parFactP01Dto.getRegSerie() );
        parFactP01.seteLtpd( parFactP01Dto.geteLtpd() );
        parFactP01.setTipoElem( parFactP01Dto.getTipoElem() );
        parFactP01.setNumMov( parFactP01Dto.getNumMov() );
        parFactP01.setTotPartida( parFactP01Dto.getTotPartida() );
        parFactP01.setImprimir( parFactP01Dto.getImprimir() );
        parFactP01.setManIeps( parFactP01Dto.getManIeps() );
        parFactP01.setAplManImp( parFactP01Dto.getAplManImp() );
        parFactP01.setCuotaIeps( parFactP01Dto.getCuotaIeps() );
        parFactP01.setAplManIeps( parFactP01Dto.getAplManIeps() );
        parFactP01.setMtoPorc( parFactP01Dto.getMtoPorc() );
        parFactP01.setMtoCuota( parFactP01Dto.getMtoCuota() );
        parFactP01.setCveEsq( parFactP01Dto.getCveEsq() );
        parFactP01.setDescrArt( parFactP01Dto.getDescrArt() );
        parFactP01.setUuid( parFactP01Dto.getUuid() );
        parFactP01.setVersionSinc( parFactP01Dto.getVersionSinc() );
        parFactP01.setPrecNeto( parFactP01Dto.getPrecNeto() );
        parFactP01.setIdRelacion( parFactP01Dto.getIdRelacion() );
        parFactP01.setCveProdserv( parFactP01Dto.getCveProdserv() );
        parFactP01.setCveUnidad( parFactP01Dto.getCveUnidad() );

        return parFactP01;
    }
}
