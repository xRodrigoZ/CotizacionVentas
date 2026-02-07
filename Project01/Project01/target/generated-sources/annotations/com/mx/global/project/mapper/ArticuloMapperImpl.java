package com.mx.global.project.mapper;

import com.mx.global.project.dto.ArticuloDto;
import com.mx.global.project.entity.Articulo;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-07T15:01:39-0600",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.12 (Oracle Corporation)"
)
@Component
public class ArticuloMapperImpl implements ArticuloMapper {

    @Override
    public ArticuloDto toDto(Articulo articulo) {
        if ( articulo == null ) {
            return null;
        }

        String cveArt = null;
        String descr = null;
        Double exist = null;
        Double ultCosto = null;
        String imagenMl = null;

        cveArt = articulo.getCveArt();
        descr = articulo.getDescr();
        exist = articulo.getExist();
        ultCosto = articulo.getUltCosto();
        imagenMl = articulo.getImagenMl();

        ArticuloDto articuloDto = new ArticuloDto( cveArt, descr, ultCosto, imagenMl, exist );

        articuloDto.setLinProd( articulo.getLinProd() );
        articuloDto.setConSerie( articulo.getConSerie() );
        articuloDto.setUniMed( articulo.getUniMed() );
        articuloDto.setUniEmp( articulo.getUniEmp() );
        articuloDto.setCtrlAlm( articulo.getCtrlAlm() );
        articuloDto.setTiemSurt( articulo.getTiemSurt() );
        articuloDto.setStockMin( articulo.getStockMin() );
        articuloDto.setStockMax( articulo.getStockMax() );
        articuloDto.setTipCosteo( articulo.getTipCosteo() );
        articuloDto.setNumMon( articulo.getNumMon() );
        articuloDto.setFchUltcom( articulo.getFchUltcom() );
        articuloDto.setCompXRec( articulo.getCompXRec() );
        articuloDto.setFchUlvtta( articulo.getFchUlvtta() );
        articuloDto.setPendSurt( articulo.getPendSurt() );
        articuloDto.setCostoProm( articulo.getCostoProm() );
        articuloDto.setCveObs( articulo.getCveObs() );
        articuloDto.setTipoEle( articulo.getTipoEle() );
        articuloDto.setAltura( articulo.getAltura() );
        articuloDto.setFacConv( articulo.getFacConv() );
        articuloDto.setApart( articulo.getApart() );
        articuloDto.setConLote( articulo.getConLote() );
        articuloDto.setConPedimento( articulo.getConPedimento() );
        articuloDto.setPeso( articulo.getPeso() );
        articuloDto.setVolumen( articulo.getVolumen() );
        articuloDto.setCveEsqimpu( articulo.getCveEsqimpu() );
        articuloDto.setCveBita( articulo.getCveBita() );
        articuloDto.setVtasAnlC( articulo.getVtasAnlC() );
        articuloDto.setVtasAnlM( articulo.getVtasAnlM() );
        articuloDto.setCompAnlC( articulo.getCompAnlC() );
        articuloDto.setCompAnlM( articulo.getCompAnlM() );
        articuloDto.setPrefijo( articulo.getPrefijo() );
        articuloDto.setTalla( articulo.getTalla() );
        articuloDto.setColor( articulo.getColor() );
        articuloDto.setCuentCont( articulo.getCuentCont() );
        articuloDto.setCveImagen( articulo.getCveImagen() );
        articuloDto.setBlkCstArt( articulo.getBlkCstArt() );
        articuloDto.setStatus( articulo.getStatus() );
        articuloDto.setAplManImp( articulo.getAplManImp() );
        articuloDto.setCuotaIeps( articulo.getCuotaIeps() );
        articuloDto.setUuid( articulo.getUuid() );
        articuloDto.setVersionSinc( articulo.getVersionSinc() );
        articuloDto.setVersionSincFechaImg( articulo.getVersionSincFechaImg() );
        articuloDto.setCveProdserv( articulo.getCveProdserv() );
        articuloDto.setCveUnidad( articulo.getCveUnidad() );
        articuloDto.setEdoPublMl( articulo.getEdoPublMl() );
        articuloDto.setCvePublMl( articulo.getCvePublMl() );
        articuloDto.setCondicionMl( articulo.getCondicionMl() );
        articuloDto.setTipoPublMl( articulo.getTipoPublMl() );
        articuloDto.setModoEnvioMl( articulo.getModoEnvioMl() );
        articuloDto.setLargoMl( articulo.getLargoMl() );
        articuloDto.setAltoMl( articulo.getAltoMl() );
        articuloDto.setAnchoMl( articulo.getAnchoMl() );
        articuloDto.setEnvioMl( articulo.getEnvioMl() );
        articuloDto.setCategMl( articulo.getCategMl() );
        articuloDto.setCamposCategMl( articulo.getCamposCategMl() );
        articuloDto.setDisponiblePubl( articulo.getDisponiblePubl() );
        articuloDto.setCveCateMl( articulo.getCveCateMl() );
        articuloDto.setLastUpdateMl( articulo.getLastUpdateMl() );
        articuloDto.setfCreaMl( articulo.getfCreaMl() );
        articuloDto.setEnCatalogo( articulo.getEnCatalogo() );
        articuloDto.setIdCatalogo( articulo.getIdCatalogo() );
        articuloDto.setTituloMl( articulo.getTituloMl() );
        articuloDto.setMatPeli( articulo.getMatPeli() );
        articuloDto.setFraccAranc( articulo.getFraccAranc() );
        articuloDto.setUniAduana( articulo.getUniAduana() );
        articuloDto.setFacUnidCce( articulo.getFacUnidCce() );
        articuloDto.setDescEspecifica( articulo.getDescEspecifica() );
        articuloDto.setAplManIeps( articulo.getAplManIeps() );

        return articuloDto;
    }

    @Override
    public Articulo toEntity(ArticuloDto articuloDto) {
        if ( articuloDto == null ) {
            return null;
        }

        Articulo.ArticuloBuilder articulo = Articulo.builder();

        articulo.cveArt( articuloDto.getCveArt() );
        articulo.descr( articuloDto.getDescr() );
        articulo.linProd( articuloDto.getLinProd() );
        articulo.conSerie( articuloDto.getConSerie() );
        articulo.uniMed( articuloDto.getUniMed() );
        articulo.uniEmp( articuloDto.getUniEmp() );
        articulo.ctrlAlm( articuloDto.getCtrlAlm() );
        articulo.tiemSurt( articuloDto.getTiemSurt() );
        articulo.stockMin( articuloDto.getStockMin() );
        articulo.stockMax( articuloDto.getStockMax() );
        articulo.tipCosteo( articuloDto.getTipCosteo() );
        articulo.numMon( articuloDto.getNumMon() );
        articulo.fchUltcom( articuloDto.getFchUltcom() );
        articulo.compXRec( articuloDto.getCompXRec() );
        articulo.fchUlvtta( articuloDto.getFchUlvtta() );
        articulo.pendSurt( articuloDto.getPendSurt() );
        articulo.exist( articuloDto.getExist() );
        articulo.costoProm( articuloDto.getCostoProm() );
        articulo.ultCosto( articuloDto.getUltCosto() );
        articulo.cveObs( articuloDto.getCveObs() );
        articulo.tipoEle( articuloDto.getTipoEle() );
        articulo.altura( articuloDto.getAltura() );
        articulo.facConv( articuloDto.getFacConv() );
        articulo.apart( articuloDto.getApart() );
        articulo.conLote( articuloDto.getConLote() );
        articulo.conPedimento( articuloDto.getConPedimento() );
        articulo.peso( articuloDto.getPeso() );
        articulo.volumen( articuloDto.getVolumen() );
        articulo.cveEsqimpu( articuloDto.getCveEsqimpu() );
        articulo.cveBita( articuloDto.getCveBita() );
        articulo.vtasAnlC( articuloDto.getVtasAnlC() );
        articulo.vtasAnlM( articuloDto.getVtasAnlM() );
        articulo.compAnlC( articuloDto.getCompAnlC() );
        articulo.compAnlM( articuloDto.getCompAnlM() );
        articulo.prefijo( articuloDto.getPrefijo() );
        articulo.talla( articuloDto.getTalla() );
        articulo.color( articuloDto.getColor() );
        articulo.cuentCont( articuloDto.getCuentCont() );
        articulo.cveImagen( articuloDto.getCveImagen() );
        articulo.blkCstArt( articuloDto.getBlkCstArt() );
        articulo.status( articuloDto.getStatus() );
        articulo.aplManIeps( articuloDto.getAplManIeps() );
        articulo.aplManImp( articuloDto.getAplManImp() );
        articulo.cuotaIeps( articuloDto.getCuotaIeps() );
        articulo.uuid( articuloDto.getUuid() );
        articulo.versionSinc( articuloDto.getVersionSinc() );
        articulo.versionSincFechaImg( articuloDto.getVersionSincFechaImg() );
        articulo.cveProdserv( articuloDto.getCveProdserv() );
        articulo.cveUnidad( articuloDto.getCveUnidad() );
        articulo.edoPublMl( articuloDto.getEdoPublMl() );
        articulo.cvePublMl( articuloDto.getCvePublMl() );
        articulo.condicionMl( articuloDto.getCondicionMl() );
        articulo.tipoPublMl( articuloDto.getTipoPublMl() );
        articulo.modoEnvioMl( articuloDto.getModoEnvioMl() );
        articulo.largoMl( articuloDto.getLargoMl() );
        articulo.altoMl( articuloDto.getAltoMl() );
        articulo.anchoMl( articuloDto.getAnchoMl() );
        articulo.envioMl( articuloDto.getEnvioMl() );
        articulo.categMl( articuloDto.getCategMl() );
        articulo.camposCategMl( articuloDto.getCamposCategMl() );
        articulo.disponiblePubl( articuloDto.getDisponiblePubl() );
        articulo.cveCateMl( articuloDto.getCveCateMl() );
        articulo.lastUpdateMl( articuloDto.getLastUpdateMl() );
        articulo.fCreaMl( articuloDto.getfCreaMl() );
        articulo.imagenMl( articuloDto.getImagenMl() );
        articulo.enCatalogo( articuloDto.getEnCatalogo() );
        articulo.idCatalogo( articuloDto.getIdCatalogo() );
        articulo.tituloMl( articuloDto.getTituloMl() );
        articulo.matPeli( articuloDto.getMatPeli() );
        articulo.fraccAranc( articuloDto.getFraccAranc() );
        articulo.uniAduana( articuloDto.getUniAduana() );
        articulo.facUnidCce( articuloDto.getFacUnidCce() );
        articulo.descEspecifica( articuloDto.getDescEspecifica() );

        return articulo.build();
    }
}
