package com.mx.global.project.dto;

import java.io.Serializable;
import java.time.LocalDateTime;
import javax.validation.constraints.*;

public class ArticuloDto implements Serializable {

    public ArticuloDto(String cveArt, String descr, Double ultCosto, String imagenMl, Double exist) {
        this.cveArt = cveArt;
        this.descr = descr;
        this.ultCosto = ultCosto;
        this.imagenMl = imagenMl;
        this.exist = exist;
    }



    @NotNull(message = "El código de artículo es obligatorio.")
    @Size(max = 16, message = "El código de artículo no debe exceder los 16 caracteres.")
    private String cveArt;

    @Size(max = 40, message = "La descripción no debe exceder los 40 caracteres.")
    private String descr;

    @Size(max = 5, message = "La línea de producto no debe exceder los 5 caracteres.")
    private String linProd;

    @Size(max = 1, message = "El campo de serie no debe exceder un carácter.")
    private String conSerie;

    @Size(max = 10, message = "La unidad de medida no debe exceder los 10 caracteres.")
    private String uniMed;

    @DecimalMin(value = "0.0", inclusive = false, message = "La unidad de empacado debe ser mayor que 0.")
    private Double uniEmp;

    @Size(max = 10, message = "El control de almacén no debe exceder los 10 caracteres.")
    private String ctrlAlm;

    private Integer tiemSurt;

    @DecimalMin(value = "0.0", inclusive = false, message = "El stock mínimo debe ser mayor que 0.")
    private Double stockMin;

    @DecimalMin(value = "0.0", inclusive = false, message = "El stock máximo debe ser mayor que 0.")
    private Double stockMax;

    @Size(max = 1, message = "El tipo de costeo no debe exceder un carácter.")
    private String tipCosteo;

    private Integer numMon;

    private LocalDateTime fchUltcom;

    @DecimalMin(value = "0.0", inclusive = false, message = "El componente por recepción debe ser mayor que 0.")
    private Double compXRec;

    private LocalDateTime fchUlvtta;

    @DecimalMin(value = "0.0", inclusive = false, message = "El pendiente de surtir debe ser mayor que 0.")
    private Double pendSurt;

    @DecimalMin(value = "0.0", inclusive = false, message = "La existencia debe ser mayor que 0.")
    private Double exist;

    @DecimalMin(value = "0.0", inclusive = false, message = "El costo promedio debe ser mayor que 0.")
    private Double costoProm;

    @DecimalMin(value = "0.0", inclusive = false, message = "El último costo debe ser mayor que 0.")
    private Double ultCosto;

    private Integer cveObs;

    @Size(max = 1, message = "El tipo de elemento no debe exceder un carácter.")
    private String tipoEle;

    @DecimalMin(value = "0.0", inclusive = false, message = "La altura debe ser mayor que 0.")
    private Double altura;

    @DecimalMin(value = "0.0", inclusive = false, message = "El factor de conversión debe ser mayor que 0.")
    private Double facConv;

    @DecimalMin(value = "0.0", inclusive = false, message = "El apartado debe ser mayor que 0.")
    private Double apart;

    @Size(max = 1, message = "El campo de lote no debe exceder un carácter.")
    private String conLote;

    @Size(max = 1, message = "El campo de pedimento no debe exceder un carácter.")
    private String conPedimento;

    @DecimalMin(value = "0.0", inclusive = false, message = "El peso debe ser mayor que 0.")
    private Double peso;

    @DecimalMin(value = "0.0", inclusive = false, message = "El volumen debe ser mayor que 0.")
    private Double volumen;

    private Integer cveEsqimpu;

    private Integer cveBita;

    @DecimalMin(value = "0.0", inclusive = false, message = "Las ventas anuales de costo deben ser mayores que 0.")
    private Double vtasAnlC;

    @DecimalMin(value = "0.0", inclusive = false, message = "Las ventas anuales de margen deben ser mayores que 0.")
    private Double vtasAnlM;

    @DecimalMin(value = "0.0", inclusive = false, message = "El componente anual de costo debe ser mayor que 0.")
    private Double compAnlC;

    @DecimalMin(value = "0.0", inclusive = false, message = "El componente anual de margen debe ser mayor que 0.")
    private Double compAnlM;

    @Size(max = 8, message = "El prefijo no debe exceder los 8 caracteres.")
    private String prefijo;

    @Size(max = 8, message = "La talla no debe exceder los 8 caracteres.")
    private String talla;

    @Size(max = 8, message = "El color no debe exceder los 8 caracteres.")
    private String color;

    @Size(max = 28, message = "La cuenta contable no debe exceder los 28 caracteres.")
    private String cuentCont;

    @Size(max = 16, message = "La clave de imagen no debe exceder los 16 caracteres.")
    private String cveImagen;

    @Size(max = 1, message = "El bloque de costo no debe exceder un carácter.")
    private String blkCstArt;

    @Size(max = 1, message = "El estado no debe exceder un carácter.")
    private String status;

    private Integer aplManImp;

    @DecimalMin(value = "0.0", inclusive = false, message = "La cuota de IEPS debe ser mayor que 0.")
    private Double cuotaIeps;

    @Size(max = 50, message = "El UUID no debe exceder los 50 caracteres.")
    private String uuid;

    private LocalDateTime versionSinc;

    private LocalDateTime versionSincFechaImg;

    @Size(max = 9, message = "La clave de producto/servicio no debe exceder los 9 caracteres.")
    private String cveProdserv;

    @Size(max = 4, message = "La clave de unidad no debe exceder los 4 caracteres.")
    private String cveUnidad;

    @Size(max = 1, message = "El estado público no debe exceder un carácter.")
    private String edoPublMl;

    @Size(max = 20, message = "La clave pública no debe exceder los 20 caracteres.")
    private String cvePublMl;

    @Size(max = 5, message = "La condición pública no debe exceder los 5 caracteres.")
    private String condicionMl;

    @Size(max = 12, message = "El tipo público no debe exceder los 12 caracteres.")
    private String tipoPublMl;

    @Size(max = 15, message = "El modo de envío no debe exceder los 15 caracteres.")
    private String modoEnvioMl;

    @DecimalMin(value = "0.0", inclusive = false, message = "El largo no debe ser menor que 0.")
    private Double largoMl;

    @DecimalMin(value = "0.0", inclusive = false, message = "El alto no debe ser menor que 0.")
    private Double altoMl;

    @DecimalMin(value = "0.0", inclusive = false, message = "El ancho no debe ser menor que 0.")
    private Double anchoMl;

    @Size(max = 2, message = "El envío no debe exceder los 2 caracteres.")
    private String envioMl;

    @Size(max = 30, message = "La categoría no debe exceder los 30 caracteres.")
    private String categMl;

    @Size(max = 3000, message = "Los campos de categoría no deben exceder los 3000 caracteres.")
    private String camposCategMl;

    @Size(max = 1, message = "La disponibilidad pública no debe exceder un carácter.")
    private String disponiblePubl;

    @Size(max = 20, message = "La clave de categoría no debe exceder los 20 caracteres.")
    private String cveCateMl;

    @Size(max = 30, message = "La última actualización no debe exceder los 30 caracteres.")
    private String lastUpdateMl;

    private LocalDateTime fCreaMl;

    private String imagenMl;

    @Size(max = 1, message = "El estado en catálogo no debe exceder un carácter.")
    private String enCatalogo;

    @Size(max = 30, message = "El ID de catálogo no debe exceder los 30 caracteres.")
    private String idCatalogo;

    @Size(max = 300, message = "El título del catálogo no debe exceder los 300 caracteres.")
    private String tituloMl;

    private String matPeli;

    @Size(max = 10, message = "El fraccionamiento no debe exceder los 10 caracteres.")
    private String fraccAranc;

    @Size(max = 2, message = "La unidad aduanera no debe exceder los 2 caracteres.")
    private String uniAduana;

    @DecimalMin(value = "0.0", inclusive = false, message = "El factor de unidad CCE debe ser mayor que 0.")
    private Double facUnidCce;

    private String descEspecifica;

    private String aplManIeps;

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

    public void setfCreaMl(LocalDateTime fCreaMl) {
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

    public String getAplManIeps() {
        return aplManIeps;
    }

    public void setAplManIeps(String aplManIeps) {
        this.aplManIeps = aplManIeps;
    }

}
