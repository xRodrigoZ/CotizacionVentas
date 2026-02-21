package com.mx.global.project.dto;

import java.io.Serializable;
import java.time.LocalDateTime;
import javax.validation.constraints.*;

public class ParFactP01Dto implements Serializable {

    public ParFactP01Dto(String cveDoc, Integer numPar, String cveArt, Double cant, Double pxs, Double prec) {
        this.cveDoc = cveDoc;
        this.numPar = numPar;
        this.cveArt = cveArt;
        this.cant = cant;
        this.pxs = pxs;
        this.prec = prec;
    }

    @NotNull(message = "La clave de documento es obligatoria.")
    @Size(max = 20, message = "La clave de documento no debe exceder los 20 caracteres.")
    private String cveDoc;

    @NotNull(message = "El número de partida es obligatorio.")
    private Integer numPar;

    @Size(max = 16, message = "La clave del artículo no debe exceder los 16 caracteres.")
    private String cveArt;

    private Double cant;

    private Double pxs;

    private Double prec;

    private Double cost;

    private Double impu1;

    private Double impu2;

    private Double impu3;

    private Double impu4;

    private Double impu5;

    private Double impu6;

    private Double impu7;

    private Double impu8;

    private Short imp1Apla;

    private Short imp2Apla;

    private Short imp3Apla;

    private Short imp4Apla;

    private Short imp5Apla;

    private Short imp6Apla;

    private Short imp7Apla;

    private Short imp8Apla;

    private Double totimp1;

    private Double totimp2;

    private Double totimp3;

    private Double totimp4;

    private Double totimp5;

    private Double totimp6;

    private Double totimp7;

    private Double totimp8;

    private Double desc1;

    private Double desc2;

    private Double desc3;

    private Double comi;

    private Double apar;

    @Size(max = 1, message = "El campo 'activo en inventario' debe ser de 1 carácter.")
    private String actInv;

    private Integer numAlm;

    @Size(max = 1, message = "La política de aplicación debe ser de 1 carácter.")
    private String politApli;

    private Double tipCam;

    @Size(max = 10, message = "La unidad de venta no debe exceder los 10 caracteres.")
    private String uniVenta;

    @Size(max = 1, message = "El tipo de producto debe ser de 1 carácter.")
    private String tipoProd;

    private Integer cveObs;

    private Integer regSerie;

    private Integer eLtpd;

    @Size(max = 1, message = "El tipo de elemento debe ser de 1 carácter.")
    private String tipoElem;

    private Integer numMov;

    private Double totPartida;

    @Size(max = 1, message = "El campo 'imprimir' debe ser de 1 carácter.")
    private String imprimir;

    @Size(max = 1, message = "El campo 'manipulación IEPS' debe ser de 1 carácter.")
    private String manIeps;

    private Integer aplManImp;

    private Double cuotaIeps;

    @Size(max = 1, message = "El campo 'aplicar manipulación IEPS' debe ser de 1 carácter.")
    private String aplManIeps;

    private Double mtoPorc;

    private Double mtoCuota;

    private Integer cveEsq;

    @Size(max = 40, message = "La descripción del artículo no debe exceder los 40 caracteres.")
    private String descrArt;

    @Size(max = 50, message = "El UUID no debe exceder los 50 caracteres.")
    private String uuid;

    private LocalDateTime versionSinc;

    private Double precNeto;

    @Size(max = 30, message = "El ID de relación no debe exceder los 30 caracteres.")
    private String idRelacion;

    @Size(max = 9, message = "La clave de producto/servicio no debe exceder los 9 caracteres.")
    private String cveProdserv;

    @Size(max = 4, message = "La clave de unidad no debe exceder los 4 caracteres.")
    private String cveUnidad;

    @Column(name = "PRECCIMP", length = 4)
    private String preccimp;


    public String getCveDoc() {
        return cveDoc;
    }

    public void setCveDoc(String cveDoc) {
        this.cveDoc = cveDoc;
    }

    public Integer getNumPar() {
        return numPar;
    }

    public void setNumPar(Integer numPar) {
        this.numPar = numPar;
    }

    public String getCveArt() {
        return cveArt;
    }

    public void setCveArt(String cveArt) {
        this.cveArt = cveArt;
    }

    public Double getCant() {
        return cant;
    }

    public void setCant(Double cant) {
        this.cant = cant;
    }

    public Double getPxs() {
        return pxs;
    }

    public void setPxs(Double pxs) {
        this.pxs = pxs;
    }

    public Double getPrec() {
        return prec;
    }

    public void setPrec(Double prec) {
        this.prec = prec;
    }

    public Double getCost() {
        return cost;
    }

    public void setCost(Double cost) {
        this.cost = cost;
    }

    public Double getImpu1() {
        return impu1;
    }

    public void setImpu1(Double impu1) {
        this.impu1 = impu1;
    }

    public Double getImpu2() {
        return impu2;
    }

    public void setImpu2(Double impu2) {
        this.impu2 = impu2;
    }

    public Double getImpu3() {
        return impu3;
    }

    public void setImpu3(Double impu3) {
        this.impu3 = impu3;
    }

    public Double getImpu4() {
        return impu4;
    }

    public void setImpu4(Double impu4) {
        this.impu4 = impu4;
    }

    public Double getImpu5() {
        return impu5;
    }

    public void setImpu5(Double impu5) {
        this.impu5 = impu5;
    }

    public Double getImpu6() {
        return impu6;
    }

    public void setImpu6(Double impu6) {
        this.impu6 = impu6;
    }

    public Double getImpu7() {
        return impu7;
    }

    public void setImpu7(Double impu7) {
        this.impu7 = impu7;
    }

    public Double getImpu8() {
        return impu8;
    }

    public void setImpu8(Double impu8) {
        this.impu8 = impu8;
    }

    public Short getImp1Apla() {
        return imp1Apla;
    }

    public void setImp1Apla(Short imp1Apla) {
        this.imp1Apla = imp1Apla;
    }

    public Short getImp2Apla() {
        return imp2Apla;
    }

    public void setImp2Apla(Short imp2Apla) {
        this.imp2Apla = imp2Apla;
    }

    public Short getImp3Apla() {
        return imp3Apla;
    }

    public void setImp3Apla(Short imp3Apla) {
        this.imp3Apla = imp3Apla;
    }

    public Short getImp4Apla() {
        return imp4Apla;
    }

    public void setImp4Apla(Short imp4Apla) {
        this.imp4Apla = imp4Apla;
    }

    public Short getImp5Apla() {
        return imp5Apla;
    }

    public void setImp5Apla(Short imp5Apla) {
        this.imp5Apla = imp5Apla;
    }

    public Short getImp6Apla() {
        return imp6Apla;
    }

    public void setImp6Apla(Short imp6Apla) {
        this.imp6Apla = imp6Apla;
    }

    public Short getImp7Apla() {
        return imp7Apla;
    }

    public void setImp7Apla(Short imp7Apla) {
        this.imp7Apla = imp7Apla;
    }

    public Short getImp8Apla() {
        return imp8Apla;
    }

    public void setImp8Apla(Short imp8Apla) {
        this.imp8Apla = imp8Apla;
    }

    public Double getTotimp1() {
        return totimp1;
    }

    public void setTotimp1(Double totimp1) {
        this.totimp1 = totimp1;
    }

    public Double getTotimp2() {
        return totimp2;
    }

    public void setTotimp2(Double totimp2) {
        this.totimp2 = totimp2;
    }

    public Double getTotimp3() {
        return totimp3;
    }

    public void setTotimp3(Double totimp3) {
        this.totimp3 = totimp3;
    }

    public Double getTotimp4() {
        return totimp4;
    }

    public void setTotimp4(Double totimp4) {
        this.totimp4 = totimp4;
    }

    public Double getTotimp5() {
        return totimp5;
    }

    public void setTotimp5(Double totimp5) {
        this.totimp5 = totimp5;
    }

    public Double getTotimp6() {
        return totimp6;
    }

    public void setTotimp6(Double totimp6) {
        this.totimp6 = totimp6;
    }

    public Double getTotimp7() {
        return totimp7;
    }

    public void setTotimp7(Double totimp7) {
        this.totimp7 = totimp7;
    }

    public Double getTotimp8() {
        return totimp8;
    }

    public void setTotimp8(Double totimp8) {
        this.totimp8 = totimp8;
    }

    public Double getDesc1() {
        return desc1;
    }

    public void setDesc1(Double desc1) {
        this.desc1 = desc1;
    }

    public Double getDesc2() {
        return desc2;
    }

    public void setDesc2(Double desc2) {
        this.desc2 = desc2;
    }

    public Double getDesc3() {
        return desc3;
    }

    public void setDesc3(Double desc3) {
        this.desc3 = desc3;
    }

    public Double getComi() {
        return comi;
    }

    public void setComi(Double comi) {
        this.comi = comi;
    }

    public Double getApar() {
        return apar;
    }

    public void setApar(Double apar) {
        this.apar = apar;
    }

    public String getActInv() {
        return actInv;
    }

    public void setActInv(String actInv) {
        this.actInv = actInv;
    }

    public Integer getNumAlm() {
        return numAlm;
    }

    public void setNumAlm(Integer numAlm) {
        this.numAlm = numAlm;
    }

    public String getPolitApli() {
        return politApli;
    }

    public void setPolitApli(String politApli) {
        this.politApli = politApli;
    }

    public Double getTipCam() {
        return tipCam;
    }

    public void setTipCam(Double tipCam) {
        this.tipCam = tipCam;
    }

    public String getUniVenta() {
        return uniVenta;
    }

    public void setUniVenta(String uniVenta) {
        this.uniVenta = uniVenta;
    }

    public String getTipoProd() {
        return tipoProd;
    }

    public void setTipoProd(String tipoProd) {
        this.tipoProd = tipoProd;
    }

    public Integer getCveObs() {
        return cveObs;
    }

    public void setCveObs(Integer cveObs) {
        this.cveObs = cveObs;
    }

    public Integer getRegSerie() {
        return regSerie;
    }

    public void setRegSerie(Integer regSerie) {
        this.regSerie = regSerie;
    }

    public Integer geteLtpd() {
        return eLtpd;
    }

    public void seteLtpd(Integer eLtpd) {
        this.eLtpd = eLtpd;
    }

    public String getTipoElem() {
        return tipoElem;
    }

    public void setTipoElem(String tipoElem) {
        this.tipoElem = tipoElem;
    }

    public Integer getNumMov() {
        return numMov;
    }

    public void setNumMov(Integer numMov) {
        this.numMov = numMov;
    }

    public Double getTotPartida() {
        return totPartida;
    }

    public void setTotPartida(Double totPartida) {
        this.totPartida = totPartida;
    }

    public String getImprimir() {
        return imprimir;
    }

    public void setImprimir(String imprimir) {
        this.imprimir = imprimir;
    }

    public String getManIeps() {
        return manIeps;
    }

    public void setManIeps(String manIeps) {
        this.manIeps = manIeps;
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

    public String getAplManIeps() {
        return aplManIeps;
    }

    public void setAplManIeps(String aplManIeps) {
        this.aplManIeps = aplManIeps;
    }

    public Double getMtoPorc() {
        return mtoPorc;
    }

    public void setMtoPorc(Double mtoPorc) {
        this.mtoPorc = mtoPorc;
    }

    public Double getMtoCuota() {
        return mtoCuota;
    }

    public void setMtoCuota(Double mtoCuota) {
        this.mtoCuota = mtoCuota;
    }

    public Integer getCveEsq() {
        return cveEsq;
    }

    public void setCveEsq(Integer cveEsq) {
        this.cveEsq = cveEsq;
    }

    public String getDescrArt() {
        return descrArt;
    }

    public void setDescrArt(String descrArt) {
        this.descrArt = descrArt;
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

    public Double getPrecNeto() {
        return precNeto;
    }

    public void setPrecNeto(Double precNeto) {
        this.precNeto = precNeto;
    }

    public String getIdRelacion() {
        return idRelacion;
    }

    public void setIdRelacion(String idRelacion) {
        this.idRelacion = idRelacion;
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

    public String getPreccimp() {
        return preccimp;
    }

     public void setPreccimp(String preccimp) {
        this.preccimp = preccimp;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ParFactP01Dto{");
        sb.append("cveDoc=").append(cveDoc);
        sb.append(", numPar=").append(numPar);
        sb.append(", cveArt=").append(cveArt);
        sb.append(", cant=").append(cant);
        sb.append(", pxs=").append(pxs);
        sb.append(", prec=").append(prec);
        sb.append(", cost=").append(cost);
        sb.append(", impu1=").append(impu1);
        sb.append(", impu2=").append(impu2);
        sb.append(", impu3=").append(impu3);
        sb.append(", impu4=").append(impu4);
        sb.append(", impu5=").append(impu5);
        sb.append(", impu6=").append(impu6);
        sb.append(", impu7=").append(impu7);
        sb.append(", impu8=").append(impu8);
        sb.append(", imp1Apla=").append(imp1Apla);
        sb.append(", imp2Apla=").append(imp2Apla);
        sb.append(", imp3Apla=").append(imp3Apla);
        sb.append(", imp4Apla=").append(imp4Apla);
        sb.append(", imp5Apla=").append(imp5Apla);
        sb.append(", imp6Apla=").append(imp6Apla);
        sb.append(", imp7Apla=").append(imp7Apla);
        sb.append(", imp8Apla=").append(imp8Apla);
        sb.append(", totimp1=").append(totimp1);
        sb.append(", totimp2=").append(totimp2);
        sb.append(", totimp3=").append(totimp3);
        sb.append(", totimp4=").append(totimp4);
        sb.append(", totimp5=").append(totimp5);
        sb.append(", totimp6=").append(totimp6);
        sb.append(", totimp7=").append(totimp7);
        sb.append(", totimp8=").append(totimp8);
        sb.append(", desc1=").append(desc1);
        sb.append(", desc2=").append(desc2);
        sb.append(", desc3=").append(desc3);
        sb.append(", comi=").append(comi);
        sb.append(", apar=").append(apar);
        sb.append(", actInv=").append(actInv);
        sb.append(", numAlm=").append(numAlm);
        sb.append(", politApli=").append(politApli);
        sb.append(", tipCam=").append(tipCam);
        sb.append(", uniVenta=").append(uniVenta);
        sb.append(", tipoProd=").append(tipoProd);
        sb.append(", cveObs=").append(cveObs);
        sb.append(", regSerie=").append(regSerie);
        sb.append(", eLtpd=").append(eLtpd);
        sb.append(", tipoElem=").append(tipoElem);
        sb.append(", numMov=").append(numMov);
        sb.append(", totPartida=").append(totPartida);
        sb.append(", imprimir=").append(imprimir);
        sb.append(", manIeps=").append(manIeps);
        sb.append(", aplManImp=").append(aplManImp);
        sb.append(", cuotaIeps=").append(cuotaIeps);
        sb.append(", aplManIeps=").append(aplManIeps);
        sb.append(", mtoPorc=").append(mtoPorc);
        sb.append(", mtoCuota=").append(mtoCuota);
        sb.append(", cveEsq=").append(cveEsq);
        sb.append(", descrArt=").append(descrArt);
        sb.append(", uuid=").append(uuid);
        sb.append(", versionSinc=").append(versionSinc);
        sb.append(", precNeto=").append(precNeto);
        sb.append(", idRelacion=").append(idRelacion);
        sb.append(", cveProdserv=").append(cveProdserv);
        sb.append(", cveUnidad=").append(cveUnidad);
        sb.append(", preccimp=").append(preccimp);
        sb.append('}');
        return sb.toString();
    }

    
    
}
