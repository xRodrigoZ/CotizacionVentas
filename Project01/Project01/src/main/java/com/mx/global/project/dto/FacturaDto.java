package com.mx.global.project.dto;

import java.io.Serializable;
import java.time.LocalDateTime;
import javax.validation.constraints.*;

public class FacturaDto implements Serializable {

    public FacturaDto(String cveDoc, String tipDoc, String cveClpv, String status, LocalDateTime fechaDoc, Double canTot, String rfc) {
        this.cveDoc = cveDoc;
        this.tipDoc = tipDoc;
        this.cveClpv = cveClpv;
        this.status = status;
        this.fechaDoc = fechaDoc;
        this.canTot = canTot;
        this.rfc = rfc;
    }
    
    
    
    

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FacturaDto{");
        sb.append("cveDoc=").append(cveDoc);
        sb.append(", tipDoc=").append(tipDoc);
        sb.append(", cveClpv=").append(cveClpv);
        sb.append(", status=").append(status);
        sb.append(", datMostr=").append(datMostr);
        sb.append(", cveVend=").append(cveVend);
        sb.append(", cvePedi=").append(cvePedi);
        sb.append(", fechaDoc=").append(fechaDoc);
        sb.append(", fechaEnt=").append(fechaEnt);
        sb.append(", fechaVen=").append(fechaVen);
        sb.append(", fechaCancela=").append(fechaCancela);
        sb.append(", canTot=").append(canTot);
        sb.append(", impTot1=").append(impTot1);
        sb.append(", impTot2=").append(impTot2);
        sb.append(", impTot3=").append(impTot3);
        sb.append(", impTot4=").append(impTot4);
        sb.append(", impTot5=").append(impTot5);
        sb.append(", impTot6=").append(impTot6);
        sb.append(", impTot7=").append(impTot7);
        sb.append(", impTot8=").append(impTot8);
        sb.append(", desTot=").append(desTot);
        sb.append(", desFin=").append(desFin);
        sb.append(", comTot=").append(comTot);
        sb.append(", condicion=").append(condicion);
        sb.append(", cveObs=").append(cveObs);
        sb.append(", numAlma=").append(numAlma);
        sb.append(", actCxc=").append(actCxc);
        sb.append(", actCoi=").append(actCoi);
        sb.append(", enlazado=").append(enlazado);
        sb.append(", tipDocE=").append(tipDocE);
        sb.append(", numMoned=").append(numMoned);
        sb.append(", tipCamb=").append(tipCamb);
        sb.append(", numPagos=").append(numPagos);
        sb.append(", fechaElab=").append(fechaElab);
        sb.append(", primerPago=").append(primerPago);
        sb.append(", rfc=").append(rfc);
        sb.append(", ctlPol=").append(ctlPol);
        sb.append(", escfd=").append(escfd);
        sb.append(", autoriza=").append(autoriza);
        sb.append(", serie=").append(serie);
        sb.append(", folio=").append(folio);
        sb.append(", autoAnio=").append(autoAnio);
        sb.append(", datEnvio=").append(datEnvio);
        sb.append(", contado=").append(contado);
        sb.append(", cveBita=").append(cveBita);
        sb.append(", bloq=").append(bloq);
        sb.append(", formaEnvio=").append(formaEnvio);
        sb.append(", desFinPorc=").append(desFinPorc);
        sb.append(", desTotPorc=").append(desTotPorc);
        sb.append(", importe=").append(importe);
        sb.append(", comTotPorc=").append(comTotPorc);
        sb.append(", metodoDePago=").append(metodoDePago);
        sb.append(", numCtaPago=").append(numCtaPago);
        sb.append(", tipDocAnt=").append(tipDocAnt);
        sb.append(", docAnt=").append(docAnt);
        sb.append(", tipDocSig=").append(tipDocSig);
        sb.append(", docSig=").append(docSig);
        sb.append(", uuid=").append(uuid);
        sb.append(", versionSinc=").append(versionSinc);
        sb.append(", formaDePagoSat=").append(formaDePagoSat);
        sb.append(", usoCfdi=").append(usoCfdi);
        sb.append(", numAlmDes=").append(numAlmDes);
        sb.append(", tipTraslado=").append(tipTraslado);
        sb.append(", tipFac=").append(tipFac);
        sb.append(", regFisc=").append(regFisc);
        sb.append('}');
        return sb.toString();
    }

    @NotNull(message = "La clave de documento es obligatoria.")
    @Size(max = 20, message = "La clave de documento no debe exceder los 20 caracteres.")
    private String cveDoc;

    @Size(max = 1, message = "El tipo de documento debe ser de 1 carácter.")
    private String tipDoc;

    @NotNull(message = "La clave del cliente es obligatoria.")
    @Size(max = 10, message = "La clave del cliente no debe exceder los 10 caracteres.")
    private String cveClpv;

    @NotNull(message = "El estado de la factura es obligatorio.")
    @Size(max = 1, message = "El estado de la factura debe ser de 1 carácter.")
    private String status;

    private Integer datMostr;

    @Size(max = 5, message = "La clave de vendedor no debe exceder los 5 caracteres.")
    private String cveVend;

    @Size(max = 20, message = "La clave de pedido no debe exceder los 20 caracteres.")
    private String cvePedi;

    @NotNull(message = "La fecha del documento es obligatoria.")
    private LocalDateTime fechaDoc;

    private LocalDateTime fechaEnt;

    private LocalDateTime fechaVen;

    private LocalDateTime fechaCancela;

    private Double canTot;

    private Double impTot1;

    private Double impTot2;

    private Double impTot3;

    private Double impTot4;

    private Double impTot5;

    private Double impTot6;

    private Double impTot7;

    private Double impTot8;

    private Double desTot;

    private Double desFin;

    private Double comTot;

    @Size(max = 25, message = "La condición de pago no debe exceder los 25 caracteres.")
    private String condicion;

    private Integer cveObs;

    private Integer numAlma;

    @Size(max = 1, message = "El campo 'activo en cuentas por cobrar' debe ser de 1 carácter.")
    private String actCxc;

    @Size(max = 1, message = "El campo 'activo en contabilidad' debe ser de 1 carácter.")
    private String actCoi;

    @Size(max = 1, message = "El campo 'enlazado' debe ser de 1 carácter.")
    private String enlazado;

    @Size(max = 1, message = "El tipo de documento electrónico debe ser de 1 carácter.")
    private String tipDocE;

    private Integer numMoned;

    private Double tipCamb;

    private Integer numPagos;

    private LocalDateTime fechaElab;

    private Double primerPago;

    @Size(max = 15, message = "El RFC debe tener un máximo de 15 caracteres.")
    private String rfc;

    private Integer ctlPol;

    @Size(max = 1, message = "El campo 'escfd' debe ser de 1 carácter.")
    private String escfd;

    private Integer autoriza;

    @Size(max = 10, message = "La serie debe tener un máximo de 10 caracteres.")
    private String serie;

    private Integer folio;

    @Size(max = 4, message = "El año de auto debe tener 4 caracteres.")
    private String autoAnio;

    private Integer datEnvio;

    @Size(max = 1, message = "El campo 'contado' debe ser de 1 carácter.")
    private String contado;

    private Integer cveBita;

    @Size(max = 1, message = "El campo 'bloqueado' debe ser de 1 carácter.")
    private String bloq;

    @Size(max = 1, message = "La forma de envío debe ser de 1 carácter.")
    private String formaEnvio;

    private Double desFinPorc;

    private Double desTotPorc;

    private Double importe;

    private Double comTotPorc;

    @Size(max = 255, message = "El método de pago debe tener un máximo de 255 caracteres.")
    private String metodoDePago;

    @Size(max = 255, message = "El número de cuenta de pago debe tener un máximo de 255 caracteres.")
    private String numCtaPago;

    @Size(max = 1, message = "El tipo de documento anterior debe ser de 1 carácter.")
    private String tipDocAnt;

    @Size(max = 20, message = "El documento anterior debe tener un máximo de 20 caracteres.")
    private String docAnt;

    @Size(max = 1, message = "El tipo de documento siguiente debe ser de 1 carácter.")
    private String tipDocSig;

    @Size(max = 20, message = "El documento siguiente debe tener un máximo de 20 caracteres.")
    private String docSig;

    @Size(max = 50, message = "El UUID debe tener un máximo de 50 caracteres.")
    private String uuid;

    private LocalDateTime versionSinc;

    @Size(max = 5, message = "La forma de pago SAT debe tener un máximo de 5 caracteres.")
    private String formaDePagoSat;

    @Size(max = 5, message = "El uso de CFDI debe tener un máximo de 5 caracteres.")
    private String usoCfdi;

    private Integer numAlmDes;

    @Size(max = 1, message = "El tipo de traslado debe ser de 1 carácter.")
    private String tipTraslado;

    @Size(max = 1, message = "El tipo de factura debe ser de 1 carácter.")
    private String tipFac;

    @Size(max = 4, message = "El registro fiscal debe tener un máximo de 4 caracteres.")
    private String regFisc;

    public String getCveDoc() {
        return cveDoc;
    }

    public void setCveDoc(String cveDoc) {
        this.cveDoc = cveDoc;
    }

    public String getTipDoc() {
        return tipDoc;
    }

    public void setTipDoc(String tipDoc) {
        this.tipDoc = tipDoc;
    }

    public String getCveClpv() {
        return cveClpv;
    }

    public void setCveClpv(String cveClpv) {
        this.cveClpv = cveClpv;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getDatMostr() {
        return datMostr;
    }

    public void setDatMostr(Integer datMostr) {
        this.datMostr = datMostr;
    }

    public String getCveVend() {
        return cveVend;
    }

    public void setCveVend(String cveVend) {
        this.cveVend = cveVend;
    }

    public String getCvePedi() {
        return cvePedi;
    }

    public void setCvePedi(String cvePedi) {
        this.cvePedi = cvePedi;
    }

    public LocalDateTime getFechaDoc() {
        return fechaDoc;
    }

    public void setFechaDoc(LocalDateTime fechaDoc) {
        this.fechaDoc = fechaDoc;
    }

    public LocalDateTime getFechaEnt() {
        return fechaEnt;
    }

    public void setFechaEnt(LocalDateTime fechaEnt) {
        this.fechaEnt = fechaEnt;
    }

    public LocalDateTime getFechaVen() {
        return fechaVen;
    }

    public void setFechaVen(LocalDateTime fechaVen) {
        this.fechaVen = fechaVen;
    }

    public LocalDateTime getFechaCancela() {
        return fechaCancela;
    }

    public void setFechaCancela(LocalDateTime fechaCancela) {
        this.fechaCancela = fechaCancela;
    }

    public Double getCanTot() {
        return canTot;
    }

    public void setCanTot(Double canTot) {
        this.canTot = canTot;
    }

    public Double getImpTot1() {
        return impTot1;
    }

    public void setImpTot1(Double impTot1) {
        this.impTot1 = impTot1;
    }

    public Double getImpTot2() {
        return impTot2;
    }

    public void setImpTot2(Double impTot2) {
        this.impTot2 = impTot2;
    }

    public Double getImpTot3() {
        return impTot3;
    }

    public void setImpTot3(Double impTot3) {
        this.impTot3 = impTot3;
    }

    public Double getImpTot4() {
        return impTot4;
    }

    public void setImpTot4(Double impTot4) {
        this.impTot4 = impTot4;
    }

    public Double getImpTot5() {
        return impTot5;
    }

    public void setImpTot5(Double impTot5) {
        this.impTot5 = impTot5;
    }

    public Double getImpTot6() {
        return impTot6;
    }

    public void setImpTot6(Double impTot6) {
        this.impTot6 = impTot6;
    }

    public Double getImpTot7() {
        return impTot7;
    }

    public void setImpTot7(Double impTot7) {
        this.impTot7 = impTot7;
    }

    public Double getImpTot8() {
        return impTot8;
    }

    public void setImpTot8(Double impTot8) {
        this.impTot8 = impTot8;
    }

    public Double getDesTot() {
        return desTot;
    }

    public void setDesTot(Double desTot) {
        this.desTot = desTot;
    }

    public Double getDesFin() {
        return desFin;
    }

    public void setDesFin(Double desFin) {
        this.desFin = desFin;
    }

    public Double getComTot() {
        return comTot;
    }

    public void setComTot(Double comTot) {
        this.comTot = comTot;
    }

    public String getCondicion() {
        return condicion;
    }

    public void setCondicion(String condicion) {
        this.condicion = condicion;
    }

    public Integer getCveObs() {
        return cveObs;
    }

    public void setCveObs(Integer cveObs) {
        this.cveObs = cveObs;
    }

    public Integer getNumAlma() {
        return numAlma;
    }

    public void setNumAlma(Integer numAlma) {
        this.numAlma = numAlma;
    }

    public String getActCxc() {
        return actCxc;
    }

    public void setActCxc(String actCxc) {
        this.actCxc = actCxc;
    }

    public String getActCoi() {
        return actCoi;
    }

    public void setActCoi(String actCoi) {
        this.actCoi = actCoi;
    }

    public String getEnlazado() {
        return enlazado;
    }

    public void setEnlazado(String enlazado) {
        this.enlazado = enlazado;
    }

    public String getTipDocE() {
        return tipDocE;
    }

    public void setTipDocE(String tipDocE) {
        this.tipDocE = tipDocE;
    }

    public Integer getNumMoned() {
        return numMoned;
    }

    public void setNumMoned(Integer numMoned) {
        this.numMoned = numMoned;
    }

    public Double getTipCamb() {
        return tipCamb;
    }

    public void setTipCamb(Double tipCamb) {
        this.tipCamb = tipCamb;
    }

    public Integer getNumPagos() {
        return numPagos;
    }

    public void setNumPagos(Integer numPagos) {
        this.numPagos = numPagos;
    }

    public LocalDateTime getFechaElab() {
        return fechaElab;
    }

    public void setFechaElab(LocalDateTime fechaElab) {
        this.fechaElab = fechaElab;
    }

    public Double getPrimerPago() {
        return primerPago;
    }

    public void setPrimerPago(Double primerPago) {
        this.primerPago = primerPago;
    }

    public String getRfc() {
        return rfc;
    }

    public void setRfc(String rfc) {
        this.rfc = rfc;
    }

    public Integer getCtlPol() {
        return ctlPol;
    }

    public void setCtlPol(Integer ctlPol) {
        this.ctlPol = ctlPol;
    }

    public String getEscfd() {
        return escfd;
    }

    public void setEscfd(String escfd) {
        this.escfd = escfd;
    }

    public Integer getAutoriza() {
        return autoriza;
    }

    public void setAutoriza(Integer autoriza) {
        this.autoriza = autoriza;
    }

    public String getSerie() {
        return serie;
    }

    public void setSerie(String serie) {
        this.serie = serie;
    }

    public Integer getFolio() {
        return folio;
    }

    public void setFolio(Integer folio) {
        this.folio = folio;
    }

    public String getAutoAnio() {
        return autoAnio;
    }

    public void setAutoAnio(String autoAnio) {
        this.autoAnio = autoAnio;
    }

    public Integer getDatEnvio() {
        return datEnvio;
    }

    public void setDatEnvio(Integer datEnvio) {
        this.datEnvio = datEnvio;
    }

    public String getContado() {
        return contado;
    }

    public void setContado(String contado) {
        this.contado = contado;
    }

    public Integer getCveBita() {
        return cveBita;
    }

    public void setCveBita(Integer cveBita) {
        this.cveBita = cveBita;
    }

    public String getBloq() {
        return bloq;
    }

    public void setBloq(String bloq) {
        this.bloq = bloq;
    }

    public String getFormaEnvio() {
        return formaEnvio;
    }

    public void setFormaEnvio(String formaEnvio) {
        this.formaEnvio = formaEnvio;
    }

    public Double getDesFinPorc() {
        return desFinPorc;
    }

    public void setDesFinPorc(Double desFinPorc) {
        this.desFinPorc = desFinPorc;
    }

    public Double getDesTotPorc() {
        return desTotPorc;
    }

    public void setDesTotPorc(Double desTotPorc) {
        this.desTotPorc = desTotPorc;
    }

    public Double getImporte() {
        return importe;
    }

    public void setImporte(Double importe) {
        this.importe = importe;
    }

    public Double getComTotPorc() {
        return comTotPorc;
    }

    public void setComTotPorc(Double comTotPorc) {
        this.comTotPorc = comTotPorc;
    }

    public String getMetodoDePago() {
        return metodoDePago;
    }

    public void setMetodoDePago(String metodoDePago) {
        this.metodoDePago = metodoDePago;
    }

    public String getNumCtaPago() {
        return numCtaPago;
    }

    public void setNumCtaPago(String numCtaPago) {
        this.numCtaPago = numCtaPago;
    }

    public String getTipDocAnt() {
        return tipDocAnt;
    }

    public void setTipDocAnt(String tipDocAnt) {
        this.tipDocAnt = tipDocAnt;
    }

    public String getDocAnt() {
        return docAnt;
    }

    public void setDocAnt(String docAnt) {
        this.docAnt = docAnt;
    }

    public String getTipDocSig() {
        return tipDocSig;
    }

    public void setTipDocSig(String tipDocSig) {
        this.tipDocSig = tipDocSig;
    }

    public String getDocSig() {
        return docSig;
    }

    public void setDocSig(String docSig) {
        this.docSig = docSig;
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

    public String getFormaDePagoSat() {
        return formaDePagoSat;
    }

    public void setFormaDePagoSat(String formaDePagoSat) {
        this.formaDePagoSat = formaDePagoSat;
    }

    public String getUsoCfdi() {
        return usoCfdi;
    }

    public void setUsoCfdi(String usoCfdi) {
        this.usoCfdi = usoCfdi;
    }

    public Integer getNumAlmDes() {
        return numAlmDes;
    }

    public void setNumAlmDes(Integer numAlmDes) {
        this.numAlmDes = numAlmDes;
    }

    public String getTipTraslado() {
        return tipTraslado;
    }

    public void setTipTraslado(String tipTraslado) {
        this.tipTraslado = tipTraslado;
    }

    public String getTipFac() {
        return tipFac;
    }

    public void setTipFac(String tipFac) {
        this.tipFac = tipFac;
    }

    public String getRegFisc() {
        return regFisc;
    }

    public void setRegFisc(String regFisc) {
        this.regFisc = regFisc;
    }
    
    
}
