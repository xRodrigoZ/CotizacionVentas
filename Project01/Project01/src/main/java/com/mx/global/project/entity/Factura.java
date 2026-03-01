package com.mx.global.project.entity;

import java.time.LocalDateTime;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "FACTP01")
@Data
public class Factura {

    public Factura(String cveDoc, String tipDoc, String cveClpv, String status, Integer datMostr, String cveVend, String cvePedi, LocalDateTime fechaDoc, LocalDateTime fechaEnt, LocalDateTime fechaVen, LocalDateTime fechaCancela, Double canTot, Double impTot1, Double impTot2, Double impTot3, Double impTot4, Double impTot5, Double impTot6, Double impTot7, Double impTot8, Double desTot, Double desFin, Double comTot, String condicion, Integer cveObs, Integer numAlma, String actCxc, String actCoi, String enlazado, String tipDocE, Integer numMoned, Double tipCamb, Integer numPagos, LocalDateTime fechaElab, Double primerPago, String rfc, Integer ctlPol, String escfd, Integer autoriza, String serie, Integer folio, String autoAnio, Integer datEnvio, String contado, Integer cveBita, String bloq, String formaEnvio, Double desFinPorc, Double desTotPorc, Double importe, Double comTotPorc, String metodoDePago, String numCtaPago, String tipDocAnt, String docAnt, String tipDocSig, String docSig, String uuid, LocalDateTime versionSinc, String formaDePagoSat, String usoCfdi, Integer numAlmDes, String tipTraslado, String tipFac, String regFisc) {
        this.cveDoc = cveDoc;
        this.tipDoc = tipDoc;
        this.cveClpv = cveClpv;
        this.status = status;
        this.datMostr = datMostr;
        this.cveVend = cveVend;
        this.cvePedi = cvePedi;
        this.fechaDoc = fechaDoc;
        this.fechaEnt = fechaEnt;
        this.fechaVen = fechaVen;
        this.fechaCancela = fechaCancela;
        this.canTot = canTot;
        this.impTot1 = impTot1;
        this.impTot2 = impTot2;
        this.impTot3 = impTot3;
        this.impTot4 = impTot4;
        this.impTot5 = impTot5;
        this.impTot6 = impTot6;
        this.impTot7 = impTot7;
        this.impTot8 = impTot8;
        this.desTot = desTot;
        this.desFin = desFin;
        this.comTot = comTot;
        this.condicion = condicion;
        this.cveObs = cveObs;
        this.numAlma = numAlma;
        this.actCxc = actCxc;
        this.actCoi = actCoi;
        this.enlazado = enlazado;
        this.tipDocE = tipDocE;
        this.numMoned = numMoned;
        this.tipCamb = tipCamb;
        this.numPagos = numPagos;
        this.fechaElab = fechaElab;
        this.primerPago = primerPago;
        this.rfc = rfc;
        this.ctlPol = ctlPol;
        this.escfd = escfd;
        this.autoriza = autoriza;
        this.serie = serie;
        this.folio = folio;
        this.autoAnio = autoAnio;
        this.datEnvio = datEnvio;
        this.contado = contado;
        this.cveBita = cveBita;
        this.bloq = bloq;
        this.formaEnvio = formaEnvio;
        this.desFinPorc = desFinPorc;
        this.desTotPorc = desTotPorc;
        this.importe = importe;
        this.comTotPorc = comTotPorc;
        this.metodoDePago = metodoDePago;
        this.numCtaPago = numCtaPago;
        this.tipDocAnt = tipDocAnt;
        this.docAnt = docAnt;
        this.tipDocSig = tipDocSig;
        this.docSig = docSig;
        this.uuid = uuid;
        this.versionSinc = versionSinc;
        this.formaDePagoSat = formaDePagoSat;
        this.usoCfdi = usoCfdi;
        this.numAlmDes = numAlmDes;
        this.tipTraslado = tipTraslado;
        this.tipFac = tipFac;
        this.regFisc = regFisc;
    }

    
    

    @Id
    @Column(name = "CVE_DOC", length = 20, nullable = false)
    private String cveDoc;

    @Column(name = "TIP_DOC", length = 1)
    private String tipDoc;

    @Column(name = "CVE_CLPV", length = 10, nullable = false)
    private String cveClpv;

    @Column(name = "STATUS", length = 1, nullable = false)
    private String status;

    @Column(name = "DAT_MOSTR")
    private Integer datMostr;

    @Column(name = "CVE_VEND", length = 5)
    private String cveVend;

    @Column(name = "CVE_PEDI", length = 20)
    private String cvePedi;

    @Column(name = "FECHA_DOC")
    private LocalDateTime fechaDoc;

    @Column(name = "FECHA_ENT")
    private LocalDateTime fechaEnt;

    @Column(name = "FECHA_VEN")
    private LocalDateTime fechaVen;

    @Column(name = "FECHA_CANCELA")
    private LocalDateTime fechaCancela;

    @Column(name = "CAN_TOT")
    private Double canTot;

    @Column(name = "IMP_TOT1")
    private Double impTot1;

    @Column(name = "IMP_TOT2")
    private Double impTot2;

    @Column(name = "IMP_TOT3")
    private Double impTot3;

    @Column(name = "IMP_TOT4")
    private Double impTot4;

    @Column(name = "IMP_TOT5")
    private Double impTot5;

    @Column(name = "IMP_TOT6")
    private Double impTot6;

    @Column(name = "IMP_TOT7")
    private Double impTot7;

    @Column(name = "IMP_TOT8")
    private Double impTot8;

    @Column(name = "DES_TOT")
    private Double desTot;

    @Column(name = "DES_FIN")
    private Double desFin;

    @Column(name = "COM_TOT")
    private Double comTot;

    @Column(name = "CONDICION", length = 25)
    private String condicion;

    @Column(name = "CVE_OBS")
    private Integer cveObs;

    @Column(name = "NUM_ALMA")
    private Integer numAlma;

    @Column(name = "ACT_CXC", length = 1)
    private String actCxc;

    @Column(name = "ACT_COI", length = 1)
    private String actCoi;

    @Column(name = "ENLAZADO", length = 1)
    private String enlazado;

    @Column(name = "TIP_DOC_E", length = 1)
    private String tipDocE;

    @Column(name = "NUM_MONED")
    private Integer numMoned;

    @Column(name = "TIPCAMB")
    private Double tipCamb;

    @Column(name = "NUM_PAGOS")
    private Integer numPagos;

    @Column(name = "FECHAELAB")
    private LocalDateTime fechaElab;

    @Column(name = "PRIMERPAGO")
    private Double primerPago;

    @Column(name = "RFC", length = 15)
    private String rfc;

    @Column(name = "CTLPOL")
    private Integer ctlPol;

    @Column(name = "ESCFD", length = 1)
    private String escfd;

    @Column(name = "AUTORIZA")
    private Integer autoriza;

    @Column(name = "SERIE", length = 10)
    private String serie;

    @Column(name = "FOLIO")
    private Integer folio;

    @Column(name = "AUTOANIO", length = 4)
    private String autoAnio;

    @Column(name = "DAT_ENVIO")
    private Integer datEnvio;

    @Column(name = "CONTADO", length = 1)
    private String contado;

    @Column(name = "CVE_BITA")
    private Integer cveBita;

    @Column(name = "BLOQ", length = 1)
    private String bloq;

    @Column(name = "FORMAENVIO", length = 1)
    private String formaEnvio;

    @Column(name = "DES_FIN_PORC")
    private Double desFinPorc;

    @Column(name = "DES_TOT_PORC")
    private Double desTotPorc;

    @Column(name = "IMPORTE")
    private Double importe;

    @Column(name = "COM_TOT_PORC")
    private Double comTotPorc;

    @Column(name = "METODODEPAGO", length = 255)
    private String metodoDePago;

    @Column(name = "NUMCTAPAGO", length = 255)
    private String numCtaPago;

    @Column(name = "TIP_DOC_ANT", length = 1)
    private String tipDocAnt;

    @Column(name = "DOC_ANT", length = 20)
    private String docAnt;

    @Column(name = "TIP_DOC_SIG", length = 1)
    private String tipDocSig;

    @Column(name = "DOC_SIG", length = 20)
    private String docSig;

    @Column(name = "UUID", length = 50)
    private String uuid;

    @Column(name = "VERSION_SINC")
    private LocalDateTime versionSinc;

    @Column(name = "FORMADEPAGOSAT", length = 5)
    private String formaDePagoSat;

    @Column(name = "USO_CFDI", length = 5)
    private String usoCfdi;

    @Column(name = "NUM_ALM_DES")
    private Integer numAlmDes;

    @Column(name = "TIP_TRASLADO", length = 1)
    private String tipTraslado;

    @Column(name = "TIP_FAC", length = 1)
    private String tipFac;

    @Column(name = "REG_FISC", length = 4)
    private String regFisc;

    public Factura() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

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
