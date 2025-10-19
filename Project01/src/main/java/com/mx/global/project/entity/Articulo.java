package com.mx.global.project.entity;

import java.time.LocalDateTime;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Lob;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;


@Entity
@Table(name = "INVE01")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Articulo {

    @Id
    @Column(name = "CVE_ART", length = 16, nullable = false)
    private String cveArt;

    @Column(name = "DESCR", length = 40)
    private String descr;

    @Column(name = "LIN_PROD", length = 5)
    private String linProd;

    @Column(name = "CON_SERIE", length = 1)
    private String conSerie;

    @Column(name = "UNI_MED", length = 10)
    private String uniMed;

    @Column(name = "UNI_EMP")
    private Double uniEmp;

    @Column(name = "CTRL_ALM", length = 10)
    private String ctrlAlm;

    @Column(name = "TIEM_SURT")
    private Integer tiemSurt;

    @Column(name = "STOCK_MIN")
    private Double stockMin;

    @Column(name = "STOCK_MAX")
    private Double stockMax;

    @Column(name = "TIP_COSTEO", length = 1)
    private String tipCosteo;

    @Column(name = "NUM_MON")
    private Integer numMon;

    @Column(name = "FCH_ULTCOM")
    private LocalDateTime fchUltcom;

    @Column(name = "COMP_X_REC")
    private Double compXRec;

    @Column(name = "FCH_ULVTTA")
    private LocalDateTime fchUlvtta;

    @Column(name = "PEND_SURT")
    private Double pendSurt;

    @Column(name = "EXIST")
    private Double exist;

    @Column(name = "COSTO_PROM")
    private Double costoProm;

    @Column(name = "ULT_COSTO")
    private Double ultCosto;

    // El esquema reporta TIPO_ELE como INTEGER; renombrado a CVE_OBS según indicación
    @Column(name = "CVE_OBS")
    private Integer cveObs;

    // El segundo TIPO_ELE es VARCHAR(1)
    @Column(name = "TIPO_ELE", length = 1)
    private String tipoEle;

    @Column(name = "ALTURA")
    private Double altura;

    @Column(name = "FAC_CONV")
    private Double facConv;

    @Column(name = "APART")
    private Double apart;

    @Column(name = "CON_LOTE", length = 1)
    private String conLote;

    @Column(name = "CON_PEDIMENTO", length = 1)
    private String conPedimento;

    @Column(name = "PESO")
    private Double peso;

    @Column(name = "VOLUMEN")
    private Double volumen;

    @Column(name = "CVE_ESQIMPU")
    private Integer cveEsqimpu;

    @Column(name = "CVE_BITA")
    private Integer cveBita;

    @Column(name = "VTAS_ANL_C")
    private Double vtasAnlC;

    @Column(name = "VTAS_ANL_M")
    private Double vtasAnlM;

    @Column(name = "COMP_ANL_C")
    private Double compAnlC;

    @Column(name = "COMP_ANL_M")
    private Double compAnlM;

    @Column(name = "PREFIJO", length = 3)
    private String prefijo;

    @Column(name = "TALLA", length = 8)
    private String talla;

    @Column(name = "COLOR", length = 8)
    private String color;

    @Column(name = "CUENT_CONT", length = 28)
    private String cuentCont;

    @Column(name = "CVE_IMAGEN", length = 16)
    private String cveImagen;

    @Column(name = "BLK_CST_ART", length = 1)
    private String blkCstArt;

    @Column(name = "STATUS", length = 1)
    private String status;

    @Column(name = "APL_MAN_IEPS")
    private Integer aplManIeps;

    @Column(name = "APL_MAN_IMP")
    private Integer aplManImp;

    @Column(name = "CUOTA_IEPS")
    private Double cuotaIeps;

    @Column(name = "UUID", length = 50)
    private String uuid;

    @Column(name = "VERSION_SINC")
    private LocalDateTime versionSinc;

    @Column(name = "VERSION_SINC_FECHA_IMG")
    private LocalDateTime versionSincFechaImg;

    @Column(name = "CVE_PRODSERV", length = 8)
    private String cveProdserv;

    @Column(name = "CVE_UNIDAD", length = 4)
    private String cveUnidad;

    @Column(name = "EDO_PUBL_ML", length = 1)
    private String edoPublMl;

    @Column(name = "CVE_PUBL_ML", length = 20)
    private String cvePublMl;

    @Column(name = "CONDICION_ML", length = 5)
    private String condicionMl;

    @Column(name = "TIPO_PUBL_ML", length = 12)
    private String tipoPublMl;

    @Column(name = "MODO_ENVIO_ML", length = 5)
    private String modoEnvioMl;

    @Column(name = "LARGO_ML")
    private Double largoMl;

    @Column(name = "ALTO_ML")
    private Double altoMl;

    @Column(name = "ANCHO_ML")
    private Double anchoMl;

    @Column(name = "ENVIO_ML", length = 30)
    private String envioMl;

    @Column(name = "CATEG_ML", length = 60)
    private String categMl;

    @Column(name = "CAMPOS_CATEG_ML", length = 3000)
    private String camposCategMl;

    @Column(name = "DISPONIBLE_PUBL", length = 1)
    private String disponiblePubl;

    @Column(name = "CVE_CATE_ML", length = 20)
    private String cveCateMl;

    @Column(name = "LAST_UPDATE_ML", length = 30)
    private String lastUpdateMl;

    @Column(name = "F_CREA_ML")
    private LocalDateTime fCreaMl;

    @Lob
    @Column(name = "IMAGEN_ML")
    private String imagenMl;

    @Column(name = "EN_CATALOGO", length = 1)
    private String enCatalogo;

    @Column(name = "ID_CATALOGO", length = 30)
    private String idCatalogo;

    @Column(name = "TITULO_ML", length = 300)
    private String tituloMl;

    @Lob
    @Column(name = "MAT_PELI")
    private String matPeli;

    @Column(name = "FRACC_ARANC", length = 10)
    private String fraccAranc;

    @Column(name = "UNI_ADUANA", length = 2)
    private String uniAduana;

    @Column(name = "FAC_UNID_CCE")
    private Double facUnidCce;

    @Lob
    @Column(name = "DESC_ESPECIFICA")
    private String descEspecifica;

    public String getCveArt() {
        return cveArt;
    }

    public void setCveArt(String cveArt) {
        this.cveArt = cveArt;
    }

    public String getDescr() {
        return descr;
    }

    public void setDescr(String descr) {
        this.descr = descr;
    }

    public String getLinProd() {
        return linProd;
    }

    public void setLinProd(String linProd) {
        this.linProd = linProd;
    }

    public String getConSerie() {
        return conSerie;
    }

    public void setConSerie(String conSerie) {
        this.conSerie = conSerie;
    }

    public String getUniMed() {
        return uniMed;
    }

    public void setUniMed(String uniMed) {
        this.uniMed = uniMed;
    }

    public Double getUniEmp() {
        return uniEmp;
    }

    public void setUniEmp(Double uniEmp) {
        this.uniEmp = uniEmp;
    }

    public String getCtrlAlm() {
        return ctrlAlm;
    }

    public void setCtrlAlm(String ctrlAlm) {
        this.ctrlAlm = ctrlAlm;
    }

    public Integer getTiemSurt() {
        return tiemSurt;
    }

    public void setTiemSurt(Integer tiemSurt) {
        this.tiemSurt = tiemSurt;
    }

    public Double getStockMin() {
        return stockMin;
    }

    public void setStockMin(Double stockMin) {
        this.stockMin = stockMin;
    }

    public Double getStockMax() {
        return stockMax;
    }

    public void setStockMax(Double stockMax) {
        this.stockMax = stockMax;
    }

    public String getTipCosteo() {
        return tipCosteo;
    }

    public void setTipCosteo(String tipCosteo) {
        this.tipCosteo = tipCosteo;
    }

    public Integer getNumMon() {
        return numMon;
    }

    public void setNumMon(Integer numMon) {
        this.numMon = numMon;
    }

    public LocalDateTime getFchUltcom() {
        return fchUltcom;
    }

    public void setFchUltcom(LocalDateTime fchUltcom) {
        this.fchUltcom = fchUltcom;
    }

    public Double getCompXRec() {
        return compXRec;
    }

    public void setCompXRec(Double compXRec) {
        this.compXRec = compXRec;
    }

    public LocalDateTime getFchUlvtta() {
        return fchUlvtta;
    }

    public void setFchUlvtta(LocalDateTime fchUlvtta) {
        this.fchUlvtta = fchUlvtta;
    }

    public Double getPendSurt() {
        return pendSurt;
    }

    public void setPendSurt(Double pendSurt) {
        this.pendSurt = pendSurt;
    }

    public Double getExist() {
        return exist;
    }

    public void setExist(Double exist) {
        this.exist = exist;
    }

    public Double getCostoProm() {
        return costoProm;
    }

    public void setCostoProm(Double costoProm) {
        this.costoProm = costoProm;
    }

    public Double getUltCosto() {
        return ultCosto;
    }

    public void setUltCosto(Double ultCosto) {
        this.ultCosto = ultCosto;
    }

    public Integer getCveObs() {
        return cveObs;
    }

    public void setCveObs(Integer cveObs) {
        this.cveObs = cveObs;
    }

    public String getTipoEle() {
        return tipoEle;
    }

    public void setTipoEle(String tipoEle) {
        this.tipoEle = tipoEle;
    }

    public Double getAltura() {
        return altura;
    }

    public void setAltura(Double altura) {
        this.altura = altura;
    }

    public Double getFacConv() {
        return facConv;
    }

    public void setFacConv(Double facConv) {
        this.facConv = facConv;
    }

    public Double getApart() {
        return apart;
    }

    public void setApart(Double apart) {
        this.apart = apart;
    }

    public String getConLote() {
        return conLote;
    }

    public void setConLote(String conLote) {
        this.conLote = conLote;
    }

    public String getConPedimento() {
        return conPedimento;
    }

    public void setConPedimento(String conPedimento) {
        this.conPedimento = conPedimento;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

    public Double getVolumen() {
        return volumen;
    }

    public void setVolumen(Double volumen) {
        this.volumen = volumen;
    }

    public Integer getCveEsqimpu() {
        return cveEsqimpu;
    }

    public void setCveEsqimpu(Integer cveEsqimpu) {
        this.cveEsqimpu = cveEsqimpu;
    }

    public Integer getCveBita() {
        return cveBita;
    }

    public void setCveBita(Integer cveBita) {
        this.cveBita = cveBita;
    }

    public Double getVtasAnlC() {
        return vtasAnlC;
    }

    public void setVtasAnlC(Double vtasAnlC) {
        this.vtasAnlC = vtasAnlC;
    }

    public Double getVtasAnlM() {
        return vtasAnlM;
    }

    public void setVtasAnlM(Double vtasAnlM) {
        this.vtasAnlM = vtasAnlM;
    }

    public Double getCompAnlC() {
        return compAnlC;
    }

    public void setCompAnlC(Double compAnlC) {
        this.compAnlC = compAnlC;
    }

    public Double getCompAnlM() {
        return compAnlM;
    }

    public void setCompAnlM(Double compAnlM) {
        this.compAnlM = compAnlM;
    }

    public String getPrefijo() {
        return prefijo;
    }

    public void setPrefijo(String prefijo) {
        this.prefijo = prefijo;
    }

    public String getTalla() {
        return talla;
    }

    public void setTalla(String talla) {
        this.talla = talla;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getCuentCont() {
        return cuentCont;
    }

    public void setCuentCont(String cuentCont) {
        this.cuentCont = cuentCont;
    }

    public String getCveImagen() {
        return cveImagen;
    }

    public void setCveImagen(String cveImagen) {
        this.cveImagen = cveImagen;
    }

    public String getBlkCstArt() {
        return blkCstArt;
    }

    public void setBlkCstArt(String blkCstArt) {
        this.blkCstArt = blkCstArt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getAplManIeps() {
        return aplManIeps;
    }

    public void setAplManIeps(Integer aplManIeps) {
        this.aplManIeps = aplManIeps;
    }

    public Integer getAplManImp() {
        return aplManImp;
    }

    public void setAplManImp(Integer aplManImp) {
        this.aplManImp = aplManImp;
    }

    public Double getCuotaIeps() {
        return cuotaIeps;
    }

    public void setCuotaIeps(Double cuotaIeps) {
        this.cuotaIeps = cuotaIeps;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public LocalDateTime getVersionSinc() {
        return versionSinc;
    }

    public void setVersionSinc(LocalDateTime versionSinc) {
        this.versionSinc = versionSinc;
    }

    public LocalDateTime getVersionSincFechaImg() {
        return versionSincFechaImg;
    }

    public void setVersionSincFechaImg(LocalDateTime versionSincFechaImg) {
        this.versionSincFechaImg = versionSincFechaImg;
    }

    public String getCveProdserv() {
        return cveProdserv;
    }

    public void setCveProdserv(String cveProdserv) {
        this.cveProdserv = cveProdserv;
    }

    public String getCveUnidad() {
        return cveUnidad;
    }

    public void setCveUnidad(String cveUnidad) {
        this.cveUnidad = cveUnidad;
    }

    public String getEdoPublMl() {
        return edoPublMl;
    }

    public void setEdoPublMl(String edoPublMl) {
        this.edoPublMl = edoPublMl;
    }

    public String getCvePublMl() {
        return cvePublMl;
    }

    public void setCvePublMl(String cvePublMl) {
        this.cvePublMl = cvePublMl;
    }

    public String getCondicionMl() {
        return condicionMl;
    }

    public void setCondicionMl(String condicionMl) {
        this.condicionMl = condicionMl;
    }

    public String getTipoPublMl() {
        return tipoPublMl;
    }

    public void setTipoPublMl(String tipoPublMl) {
        this.tipoPublMl = tipoPublMl;
    }

    public String getModoEnvioMl() {
        return modoEnvioMl;
    }

    public void setModoEnvioMl(String modoEnvioMl) {
        this.modoEnvioMl = modoEnvioMl;
    }

    public Double getLargoMl() {
        return largoMl;
    }

    public void setLargoMl(Double largoMl) {
        this.largoMl = largoMl;
    }

    public Double getAltoMl() {
        return altoMl;
    }

    public void setAltoMl(Double altoMl) {
        this.altoMl = altoMl;
    }

    public Double getAnchoMl() {
        return anchoMl;
    }

    public void setAnchoMl(Double anchoMl) {
        this.anchoMl = anchoMl;
    }

    public String getEnvioMl() {
        return envioMl;
    }

    public void setEnvioMl(String envioMl) {
        this.envioMl = envioMl;
    }

    public String getCategMl() {
        return categMl;
    }

    public void setCategMl(String categMl) {
        this.categMl = categMl;
    }

    public String getCamposCategMl() {
        return camposCategMl;
    }

    public void setCamposCategMl(String camposCategMl) {
        this.camposCategMl = camposCategMl;
    }

    public String getDisponiblePubl() {
        return disponiblePubl;
    }

    public void setDisponiblePubl(String disponiblePubl) {
        this.disponiblePubl = disponiblePubl;
    }

    public String getCveCateMl() {
        return cveCateMl;
    }

    public void setCveCateMl(String cveCateMl) {
        this.cveCateMl = cveCateMl;
    }

    public String getLastUpdateMl() {
        return lastUpdateMl;
    }

    public void setLastUpdateMl(String lastUpdateMl) {
        this.lastUpdateMl = lastUpdateMl;
    }

    public LocalDateTime getfCreaMl() {
        return fCreaMl;
    }

    public void setFCreaMl(LocalDateTime fCreaMl) {
        this.fCreaMl = fCreaMl;
    }

    public String getImagenMl() {
        return imagenMl;
    }

    public void setImagenMl(String imagenMl) {
        this.imagenMl = imagenMl;
    }

    public String getEnCatalogo() {
        return enCatalogo;
    }

    public void setEnCatalogo(String enCatalogo) {
        this.enCatalogo = enCatalogo;
    }

    public String getIdCatalogo() {
        return idCatalogo;
    }

    public void setIdCatalogo(String idCatalogo) {
        this.idCatalogo = idCatalogo;
    }

    public String getTituloMl() {
        return tituloMl;
    }

    public void setTituloMl(String tituloMl) {
        this.tituloMl = tituloMl;
    }

    public String getMatPeli() {
        return matPeli;
    }

    public void setMatPeli(String matPeli) {
        this.matPeli = matPeli;
    }

    public String getFraccAranc() {
        return fraccAranc;
    }

    public void setFraccAranc(String fraccAranc) {
        this.fraccAranc = fraccAranc;
    }

    public String getUniAduana() {
        return uniAduana;
    }

    public void setUniAduana(String uniAduana) {
        this.uniAduana = uniAduana;
    }

    public Double getFacUnidCce() {
        return facUnidCce;
    }

    public void setFacUnidCce(Double facUnidCce) {
        this.facUnidCce = facUnidCce;
    }

    public String getDescEspecifica() {
        return descEspecifica;
    }

    public void setDescEspecifica(String descEspecifica) {
        this.descEspecifica = descEspecifica;
    }
    
    
    
}
