package com.mx.global.project.dto;

import java.io.Serializable;
import java.time.LocalDateTime;
import jakarta.validation.constraints.*;

public class ArticuloDto implements Serializable {

    @NotNull
    @Size(max = 16)
    private String cveArt;

    @Size(max = 40)
    private String descr;

    @Size(max = 5)
    private String linProd;

    @Size(max = 1)
    private String conSerie;

    @Size(max = 10)
    private String uniMed;

    private Double uniEmp;
    private String ctrlAlm;
    private Integer tiemSurt;
    private Double stockMin;
    private Double stockMax;
    private String tipCosteo;
    private Integer numMon;
    private LocalDateTime fchUltcom;
    private Double compXRec;
    private LocalDateTime fchUlvtta;
    private Double pendSurt;
    private Double exist;
    private Double costoProm;
    private Double ultCosto;
    private Integer cveObs;
    private String tipoEle;
    private Double altura;
    private Double facConv;
    private Double apart;
    private String conLote;
    private String conPedimento;
    private Double peso;
    private Double volumen;
    private Integer cveEsqimpu;
    private Integer cveBita;
    private Double vtasAnlC;
    private Double vtasAnlM;
    private Double compAnlC;
    private Double compAnlM;
    private String prefijo;
    private String talla;
    private String color;
    private String cuentCont;
    private String cveImagen;
    private String blkCstArt;
    private String status;
    private Integer aplManIeps;
    private Integer aplManImp;
    private Double cuotaIeps;
    private String uuid;
    private LocalDateTime versionSinc;
    private LocalDateTime versionSincFechaImg;
    private String cveProdserv;
    private String cveUnidad;
    private String edoPublMl;
    private String cvePublMl;
    private String condicionMl;
    private String tipoPublMl;
    private String modoEnvioMl;
    private Double largoMl;
    private Double altoMl;
    private Double anchoMl;
    private String envioMl;
    private String categMl;
    private String camposCategMl;
    private String disponiblePubl;
    private String cveCateMl;
    private String lastUpdateMl;
    private LocalDateTime fCreaMl;
    private String imagenMl;
    private String enCatalogo;
    private String idCatalogo;
    private String tituloMl;
    private String matPeli;
    private String fraccAranc;
    private String uniAduana;
    private Double facUnidCce;
    private String descEspecifica;

    public String getCveArt() { return cveArt; }
    public void setCveArt(String cveArt) { this.cveArt = cveArt; }
    public String getDescr() { return descr; }
    public void setDescr(String descr) { this.descr = descr; }
    public String getLinProd() { return linProd; }
    public void setLinProd(String linProd) { this.linProd = linProd; }
    public String getConSerie() { return conSerie; }
    public void setConSerie(String conSerie) { this.conSerie = conSerie; }
    public String getUniMed() { return uniMed; }
    public void setUniMed(String uniMed) { this.uniMed = uniMed; }
    public Double getUniEmp() { return uniEmp; }
    public void setUniEmp(Double uniEmp) { this.uniEmp = uniEmp; }
    public String getCtrlAlm() { return ctrlAlm; }
    public void setCtrlAlm(String ctrlAlm) { this.ctrlAlm = ctrlAlm; }
    public Integer getTiemSurt() { return tiemSurt; }
    public void setTiemSurt(Integer tiemSurt) { this.tiemSurt = tiemSurt; }
    public Double getStockMin() { return stockMin; }
    public void setStockMin(Double stockMin) { this.stockMin = stockMin; }
    public Double getStockMax() { return stockMax; }
    public void setStockMax(Double stockMax) { this.stockMax = stockMax; }
    public String getTipCosteo() { return tipCosteo; }
    public void setTipCosteo(String tipCosteo) { this.tipCosteo = tipCosteo; }
    public Integer getNumMon() { return numMon; }
    public void setNumMon(Integer numMon) { this.numMon = numMon; }
    public LocalDateTime getFchUltcom() { return fchUltcom; }
    public void setFchUltcom(LocalDateTime fchUltcom) { this.fchUltcom = fchUltcom; }
    public Double getCompXRec() { return compXRec; }
    public void setCompXRec(Double compXRec) { this.compXRec = compXRec; }
    public LocalDateTime getFchUlvtta() { return fchUlvtta; }
    public void setFchUlvtta(LocalDateTime fchUlvtta) { this.fchUlvtta = fchUlvtta; }
    public Double getPendSurt() { return pendSurt; }
    public void setPendSurt(Double pendSurt) { this.pendSurt = pendSurt; }
    public Double getExist() { return exist; }
    public void setExist(Double exist) { this.exist = exist; }
    public Double getCostoProm() { return costoProm; }
    public void setCostoProm(Double costoProm) { this.costoProm = costoProm; }
    public Double getUltCosto() { return ultCosto; }
    public void setUltCosto(Double ultCosto) { this.ultCosto = ultCosto; }
    public Integer getCveObs() { return cveObs; }
    public void setCveObs(Integer cveObs) { this.cveObs = cveObs; }
    public String getTipoEle() { return tipoEle; }
    public void setTipoEle(String tipoEle) { this.tipoEle = tipoEle; }
    public Double getAltura() { return altura; }
    public void setAltura(Double altura) { this.altura = altura; }
    public Double getFacConv() { return facConv; }
    public void setFacConv(Double facConv) { this.facConv = facConv; }
    public Double getApart() { return apart; }
    public void setApart(Double apart) { this.apart = apart; }
    public String getConLote() { return conLote; }
    public void setConLote(String conLote) { this.conLote = conLote; }
    public String getConPedimento() { return conPedimento; }
    public void setConPedimento(String conPedimento) { this.conPedimento = conPedimento; }
    public Double getPeso() { return peso; }
    public void setPeso(Double peso) { this.peso = peso; }
    public Double getVolumen() { return volumen; }
    public void setVolumen(Double volumen) { this.volumen = volumen; }
    public Integer getCveEsqimpu() { return cveEsqimpu; }
    public void setCveEsqimpu(Integer cveEsqimpu) { this.cveEsqimpu = cveEsqimpu; }
    public Integer getCveBita() { return cveBita; }
    public void setCveBita(Integer cveBita) { this.cveBita = cveBita; }
    public Double getVtasAnlC() { return vtasAnlC; }
    public void setVtasAnlC(Double vtasAnlC) { this.vtasAnlC = vtasAnlC; }
    public Double getVtasAnlM() { return vtasAnlM; }
    public void setVtasAnlM(Double vtasAnlM) { this.vtasAnlM = vtasAnlM; }
    public Double getCompAnlC() { return compAnlC; }
    public void setCompAnlC(Double compAnlC) { this.compAnlC = compAnlC; }
    public Double getCompAnlM() { return compAnlM; }
    public void setCompAnlM(Double compAnlM) { this.compAnlM = compAnlM; }
    public String getPrefijo() { return prefijo; }
    public void setPrefijo(String prefijo) { this.prefijo = prefijo; }
    public String getTalla() { return talla; }
    public void setTalla(String talla) { this.talla = talla; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    public String getCuentCont() { return cuentCont; }
    public void setCuentCont(String cuentCont) { this.cuentCont = cuentCont; }
    public String getCveImagen() { return cveImagen; }
    public void setCveImagen(String cveImagen) { this.cveImagen = cveImagen; }
    public String getBlkCstArt() { return blkCstArt; }
    public void setBlkCstArt(String blkCstArt) { this.blkCstArt = blkCstArt; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Integer getAplManIeps() { return aplManIeps; }
    public void setAplManIeps(Integer aplManIeps) { this.aplManIeps = aplManIeps; }
    public Integer getAplManImp() { return aplManImp; }
    public void setAplManImp(Integer aplManImp) { this.aplManImp = aplManImp; }
    public Double getCuotaIeps() { return cuotaIeps; }
    public void setCuotaIeps(Double cuotaIeps) { this.cuotaIeps = cuotaIeps; }
    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
    public LocalDateTime getVersionSinc() { return versionSinc; }
    public void setVersionSinc(LocalDateTime versionSinc) { this.versionSinc = versionSinc; }
    public LocalDateTime getVersionSincFechaImg() { return versionSincFechaImg; }
    public void setVersionSincFechaImg(LocalDateTime versionSincFechaImg) { this.versionSincFechaImg = versionSincFechaImg; }
    public String getCveProdserv() { return cveProdserv; }
    public void setCveProdserv(String cveProdserv) { this.cveProdserv = cveProdserv; }
    public String getCveUnidad() { return cveUnidad; }
    public void setCveUnidad(String cveUnidad) { this.cveUnidad = cveUnidad; }
    public String getEdoPublMl() { return edoPublMl; }
    public void setEdoPublMl(String edoPublMl) { this.edoPublMl = edoPublMl; }
    public String getCvePublMl() { return cvePublMl; }
    public void setCvePublMl(String cvePublMl) { this.cvePublMl = cvePublMl; }
    public String getCondicionMl() { return condicionMl; }
    public void setCondicionMl(String condicionMl) { this.condicionMl = condicionMl; }
    public String getTipoPublMl() { return tipoPublMl; }
    public void setTipoPublMl(String tipoPublMl) { this.tipoPublMl = tipoPublMl; }
    public String getModoEnvioMl() { return modoEnvioMl; }
    public void setModoEnvioMl(String modoEnvioMl) { this.modoEnvioMl = modoEnvioMl; }
    public Double getLargoMl() { return largoMl; }
    public void setLargoMl(Double largoMl) { this.largoMl = largoMl; }
    public Double getAltoMl() { return altoMl; }
    public void setAltoMl(Double altoMl) { this.altoMl = altoMl; }
    public Double getAnchoMl() { return anchoMl; }
    public void setAnchoMl(Double anchoMl) { this.anchoMl = anchoMl; }
    public String getEnvioMl() { return envioMl; }
    public void setEnvioMl(String envioMl) { this.envioMl = envioMl; }
    public String getCategMl() { return categMl; }
    public void setCategMl(String categMl) { this.categMl = categMl; }
    public String getCamposCategMl() { return camposCategMl; }
    public void setCamposCategMl(String camposCategMl) { this.camposCategMl = camposCategMl; }
    public String getDisponiblePubl() { return disponiblePubl; }
    public void setDisponiblePubl(String disponiblePubl) { this.disponiblePubl = disponiblePubl; }
    public String getCveCateMl() { return cveCateMl; }
    public void setCveCateMl(String cveCateMl) { this.cveCateMl = cveCateMl; }
    public String getLastUpdateMl() { return lastUpdateMl; }
    public void setLastUpdateMl(String lastUpdateMl) { this.lastUpdateMl = lastUpdateMl; }
    public LocalDateTime getFCreaMl() { return fCreaMl; }
    public void setFCreaMl(LocalDateTime fCreaMl) { this.fCreaMl = fCreaMl; }
    public String getImagenMl() { return imagenMl; }
    public void setImagenMl(String imagenMl) { this.imagenMl = imagenMl; }
    public String getEnCatalogo() { return enCatalogo; }
    public void setEnCatalogo(String enCatalogo) { this.enCatalogo = enCatalogo; }
    public String getIdCatalogo() { return idCatalogo; }
    public void setIdCatalogo(String idCatalogo) { this.idCatalogo = idCatalogo; }
    public String getTituloMl() { return tituloMl; }
    public void setTituloMl(String tituloMl) { this.tituloMl = tituloMl; }
    public String getMatPeli() { return matPeli; }
    public void setMatPeli(String matPeli) { this.matPeli = matPeli; }
    public String getFraccAranc() { return fraccAranc; }
    public void setFraccAranc(String fraccAranc) { this.fraccAranc = fraccAranc; }
    public String getUniAduana() { return uniAduana; }
    public void setUniAduana(String uniAduana) { this.uniAduana = uniAduana; }
    public Double getFacUnidCce() { return facUnidCce; }
    public void setFacUnidCce(Double facUnidCce) { this.facUnidCce = facUnidCce; }
    public String getDescEspecifica() { return descEspecifica; }
    public void setDescEspecifica(String descEspecifica) { this.descEspecifica = descEspecifica; }
}
