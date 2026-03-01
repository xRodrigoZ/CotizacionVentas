package com.mx.global.project.entity;

import javax.persistence.*;
import lombok.*;
import javax.validation.constraints.*;
import java.sql.Timestamp;

@Entity
@Table(name = "CLIE01")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Client {

    
    
    @Id
    @Column(name = "CLAVE", length = 10, nullable = false)
    private String clave;

    @Column(name = "STATUS", length = 1, nullable = false)
    private String status;

    @Column(name = "NOMBRE", length = 254)
    private String nombre;

    @Column(name = "RFC", length = 15)
    private String rfc;

    @Column(name = "CALLE", length = 80)
    private String calle;

    @Column(name = "NUMINT", length = 15)
    private String numInt;

    @Column(name = "NUMEXT", length = 15)
    private String numExt;

    @Column(name = "CRUZAMIENTOS", length = 40)
    private String cruzamientos;

    @Column(name = "CRUZAMIENTOS2", length = 40)
    private String cruzamientos2;

    @Column(name = "COLONIA", length = 50)
    private String colonia;

    @Column(name = "CODIGO", length = 5)
    private String codigo;

    @Column(name = "LOCALIDAD", length = 50)
    private String localidad;

    @Column(name = "MUNICIPIO", length = 50)
    private String municipio;

    @Column(name = "ESTADO", length = 50)
    private String estado;

    @Column(name = "PAIS", length = 50)
    private String pais;

    @Column(name = "NACIONALIDAD", length = 40)
    private String nacionalidad;

    @Column(name = "REFERDIR", length = 255)
    private String referDir;

    @Column(name = "TELEFONO", length = 25)
    private String telefono;

    @Column(name = "CLASIFIC", length = 5)
    private String clasific;

    @Column(name = "FAX", length = 25)
    private String fax;

    @Column(name = "PAG_WEB", length = 60)
    private String pagWeb;

    @Column(name = "CURP", length = 18)
    private String curp;

    @Column(name = "CVE_ZONA", length = 6)
    private String cveZona;

    @Column(name = "IMPRIR", length = 1)
    private String imprimir;

    @Column(name = "MAIL", length = 1)
    private String mail;

    @Column(name = "NIVELSEC")
    private Integer nivelSec;

    @Column(name = "ENVIOSILEN", length = 1)
    private String envioSilen;

    @Column(name = "EMAILPRED", length = 512)
    private String emailPred;

    @Column(name = "DIAREV", length = 2)
    private String diaRev;

    @Column(name = "DIAPAGO", length = 2)
    private String diaPago;

    @Column(name = "CON_CREDITO", length = 1)
    private String conCredito;

    @Column(name = "DIASCRED")
    private Integer diasCred;

    @Column(name = "LIMCRED")
    private Double limCred;

    @Column(name = "SALDO")
    private Double saldo;

    @Column(name = "LISTA_PREC")
    private Integer listaPrec;

    @Column(name = "CVE_BITA")
    private Integer cveBita;

    @Column(name = "ULT_PAGOD", length = 20)
    private String ultPagoD;

    @Column(name = "ULT_PAGOM")
    private Double ultPagoM;

    @Column(name = "ULT_PAGOF")
    private Timestamp ultPagoF;

    @Column(name = "DESCUENTO")
    private Double descuento;

    @Column(name = "ULT_VENTAD", length = 20)
    private String ultVentaD;

    @Column(name = "ULT_COMPM")
    private Double ultCompM;

    @Column(name = "FCH_ULTCOM")
    private Timestamp fchUltCom;

    @Column(name = "VENTAS")
    private Double ventas;

    @Column(name = "CVE_VEND", length = 5)
    private String cveVend;

    @Column(name = "CVE_OBS")
    private Integer cveObs;

    @Column(name = "TIPO_EMPRESA", length = 1)
    private String tipoEmpresa;

    @Column(name = "MATRIZ", length = 10)
    private String matriz;

    @Column(name = "PROSPECTO", length = 1)
    private String prospecto;

    @Column(name = "CALLE_ENVIO", length = 80)
    private String calleEnvio;

    @Column(name = "NUMINT_ENVIO", length = 15)
    private String numIntEnvio;

    @Column(name = "NUMEXT_ENVIO", length = 15)
    private String numExtEnvio;

    @Column(name = "CRUZAMIENTOS_ENVIO", length = 40)
    private String cruzamientosEnvio;

    @Column(name = "CRUZAMIENTOS_ENVIO2", length = 40)
    private String cruzamientosEnvio2;

    @Column(name = "COLONIA_ENVIO", length = 50)
    private String coloniaEnvio;

    @Column(name = "LOCALIDAD_ENVIO", length = 50)
    private String localidadEnvio;

    @Column(name = "MUNICIPIO_ENVIO", length = 50)
    private String municipioEnvio;

    @Column(name = "ESTADO_ENVIO", length = 50)
    private String estadoEnvio;

    @Column(name = "PAIS_ENVIO", length = 50)
    private String paisEnvio;

    @Column(name = "CODIGO_ENVIO", length = 5)
    private String codigoEnvio;

    @Column(name = "CVE_ZONA_ENVIO", length = 6)
    private String cveZonaEnvio;

    @Column(name = "REFERENCIA_ENVIO", length = 255)
    private String referenciaEnvio;

    @Column(name = "CUENTA_CONTABLE", length = 28)
    private String cuentaContable;

    @Column(name = "ADDENDAF", length = 255)
    private String addendaF;

    @Column(name = "ADDENDAD", length = 255)
    private String addendaD;

    @Column(name = "NAMESPACE", length = 255)
    private String namespace;

    @Column(name = "METODODEPAGO", length = 255)
    private String metodoDePago;

    @Column(name = "NUMCTAPAGO", length = 255)
    private String numCtaPago;

    @Column(name = "MODELO", length = 255)
    private String modelo;

    @Column(name = "DES_IMPU1", length = 1)
    private String desImpu1;

    @Column(name = "DES_IMPU2", length = 1)
    private String desImpu2;

    @Column(name = "DES_IMPU3", length = 1)
    private String desImpu3;

    @Column(name = "DES_IMPU4", length = 1)
    private String desImpu4;

    @Column(name = "DES_IMPU5", length = 1)
    private String desImpu5;

    @Column(name = "DES_IMPU6", length = 1)
    private String desImpu6;

    @Column(name = "DES_IMPU7", length = 1)
    private String desImpu7;

    @Column(name = "DES_IMPU8", length = 1)
    private String desImpu8;

    @Column(name = "DES_PER", length = 1)
    private String desPer;

    @Column(name = "LAT_GENERAL")
    private Double latGeneral;

    @Column(name = "LON_GENERAL")
    private Double lonGeneral;

    @Column(name = "LAT_ENVIO")
    private Double latEnvio;

    @Column(name = "LON_ENVIO")
    private Double lonEnvio;

    @Column(name = "UUID", length = 50)
    private String uuid;

    @Column(name = "VERSION_SINC")
    private Timestamp versionSinc;

    @Column(name = "USO_CFDI", length = 5)
    private String usoCfdi;

    @Column(name = "CVE_PAIS_SAT", length = 5)
    private String cvePaisSat;

    @Column(name = "NUMIDREGFISCAL", length = 128)
    private String numIdRegFiscal;

    @Column(name = "FORMADEPAGOSAT", length = 5)
    private String formaDePagoSat;

    @Column(name = "ADDENDAG", length = 255)
    private String addendaG;

    @Column(name = "ADDENDAE", length = 255)
    private String addendaE;

    @Column(name = "ADDENDAT", length = 255)
    private String addendaT;

    @Lob
    @Column(name = "UBICACION_R")
    private byte[] ubicacionR;

    @Column(name = "REG_FISC", length = 4)
    private String regFiscal;

    @Column(name = "VAL_RFC")
    private Integer valRfc;

    @Column(name = "NOMBRECOMERCIAL", length = 254)
    private String nombreComercial;

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRfc() {
        return rfc;
    }

    public void setRfc(String rfc) {
        this.rfc = rfc;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getNumInt() {
        return numInt;
    }

    public void setNumInt(String numInt) {
        this.numInt = numInt;
    }

    public String getNumExt() {
        return numExt;
    }

    public void setNumExt(String numExt) {
        this.numExt = numExt;
    }

    public String getCruzamientos() {
        return cruzamientos;
    }

    public void setCruzamientos(String cruzamientos) {
        this.cruzamientos = cruzamientos;
    }

    public String getCruzamientos2() {
        return cruzamientos2;
    }

    public void setCruzamientos2(String cruzamientos2) {
        this.cruzamientos2 = cruzamientos2;
    }

    public String getColonia() {
        return colonia;
    }

    public void setColonia(String colonia) {
        this.colonia = colonia;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public String getMunicipio() {
        return municipio;
    }

    public void setMunicipio(String municipio) {
        this.municipio = municipio;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    public String getReferDir() {
        return referDir;
    }

    public void setReferDir(String referDir) {
        this.referDir = referDir;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getClasific() {
        return clasific;
    }

    public void setClasific(String clasific) {
        this.clasific = clasific;
    }

    public String getFax() {
        return fax;
    }

    public void setFax(String fax) {
        this.fax = fax;
    }

    public String getPagWeb() {
        return pagWeb;
    }

    public void setPagWeb(String pagWeb) {
        this.pagWeb = pagWeb;
    }

    public String getCurp() {
        return curp;
    }

    public void setCurp(String curp) {
        this.curp = curp;
    }

    public String getCveZona() {
        return cveZona;
    }

    public void setCveZona(String cveZona) {
        this.cveZona = cveZona;
    }

    public String getImprimir() {
        return imprimir;
    }

    public void setImprimir(String imprimir) {
        this.imprimir = imprimir;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public Integer getNivelSec() {
        return nivelSec;
    }

    public void setNivelSec(Integer nivelSec) {
        this.nivelSec = nivelSec;
    }

    public String getEnvioSilen() {
        return envioSilen;
    }

    public void setEnvioSilen(String envioSilen) {
        this.envioSilen = envioSilen;
    }

    public String getEmailPred() {
        return emailPred;
    }

    public void setEmailPred(String emailPred) {
        this.emailPred = emailPred;
    }

    public String getDiaRev() {
        return diaRev;
    }

    public void setDiaRev(String diaRev) {
        this.diaRev = diaRev;
    }

    public String getDiaPago() {
        return diaPago;
    }

    public void setDiaPago(String diaPago) {
        this.diaPago = diaPago;
    }

    public String getConCredito() {
        return conCredito;
    }

    public void setConCredito(String conCredito) {
        this.conCredito = conCredito;
    }

    public Integer getDiasCred() {
        return diasCred;
    }

    public void setDiasCred(Integer diasCred) {
        this.diasCred = diasCred;
    }

    public Double getLimCred() {
        return limCred;
    }

    public void setLimCred(Double limCred) {
        this.limCred = limCred;
    }

    public Double getSaldo() {
        return saldo;
    }

    public void setSaldo(Double saldo) {
        this.saldo = saldo;
    }

    public Integer getListaPrec() {
        return listaPrec;
    }

    public void setListaPrec(Integer listaPrec) {
        this.listaPrec = listaPrec;
    }

    public Integer getCveBita() {
        return cveBita;
    }

    public void setCveBita(Integer cveBita) {
        this.cveBita = cveBita;
    }

    public String getUltPagoD() {
        return ultPagoD;
    }

    public void setUltPagoD(String ultPagoD) {
        this.ultPagoD = ultPagoD;
    }

    public Double getUltPagoM() {
        return ultPagoM;
    }

    public void setUltPagoM(Double ultPagoM) {
        this.ultPagoM = ultPagoM;
    }

    public Timestamp getUltPagoF() {
        return ultPagoF;
    }

    public void setUltPagoF(Timestamp ultPagoF) {
        this.ultPagoF = ultPagoF;
    }

    public Double getDescuento() {
        return descuento;
    }

    public void setDescuento(Double descuento) {
        this.descuento = descuento;
    }

    public String getUltVentaD() {
        return ultVentaD;
    }

    public void setUltVentaD(String ultVentaD) {
        this.ultVentaD = ultVentaD;
    }

    public Double getUltCompM() {
        return ultCompM;
    }

    public void setUltCompM(Double ultCompM) {
        this.ultCompM = ultCompM;
    }

    public Timestamp getFchUltCom() {
        return fchUltCom;
    }

    public void setFchUltCom(Timestamp fchUltCom) {
        this.fchUltCom = fchUltCom;
    }

    public Double getVentas() {
        return ventas;
    }

    public void setVentas(Double ventas) {
        this.ventas = ventas;
    }

    public String getCveVend() {
        return cveVend;
    }

    public void setCveVend(String cveVend) {
        this.cveVend = cveVend;
    }

    public Integer getCveObs() {
        return cveObs;
    }

    public void setCveObs(Integer cveObs) {
        this.cveObs = cveObs;
    }

    public String getTipoEmpresa() {
        return tipoEmpresa;
    }

    public void setTipoEmpresa(String tipoEmpresa) {
        this.tipoEmpresa = tipoEmpresa;
    }

    public String getMatriz() {
        return matriz;
    }

    public void setMatriz(String matriz) {
        this.matriz = matriz;
    }

    public String getProspecto() {
        return prospecto;
    }

    public void setProspecto(String prospecto) {
        this.prospecto = prospecto;
    }

    public String getCalleEnvio() {
        return calleEnvio;
    }

    public void setCalleEnvio(String calleEnvio) {
        this.calleEnvio = calleEnvio;
    }

    public String getNumIntEnvio() {
        return numIntEnvio;
    }

    public void setNumIntEnvio(String numIntEnvio) {
        this.numIntEnvio = numIntEnvio;
    }

    public String getNumExtEnvio() {
        return numExtEnvio;
    }

    public void setNumExtEnvio(String numExtEnvio) {
        this.numExtEnvio = numExtEnvio;
    }

    public String getCruzamientosEnvio() {
        return cruzamientosEnvio;
    }

    public void setCruzamientosEnvio(String cruzamientosEnvio) {
        this.cruzamientosEnvio = cruzamientosEnvio;
    }

    public String getCruzamientosEnvio2() {
        return cruzamientosEnvio2;
    }

    public void setCruzamientosEnvio2(String cruzamientosEnvio2) {
        this.cruzamientosEnvio2 = cruzamientosEnvio2;
    }

    public String getColoniaEnvio() {
        return coloniaEnvio;
    }

    public void setColoniaEnvio(String coloniaEnvio) {
        this.coloniaEnvio = coloniaEnvio;
    }

    public String getLocalidadEnvio() {
        return localidadEnvio;
    }

    public void setLocalidadEnvio(String localidadEnvio) {
        this.localidadEnvio = localidadEnvio;
    }

    public String getMunicipioEnvio() {
        return municipioEnvio;
    }

    public void setMunicipioEnvio(String municipioEnvio) {
        this.municipioEnvio = municipioEnvio;
    }

    public String getEstadoEnvio() {
        return estadoEnvio;
    }

    public void setEstadoEnvio(String estadoEnvio) {
        this.estadoEnvio = estadoEnvio;
    }

    public String getPaisEnvio() {
        return paisEnvio;
    }

    public void setPaisEnvio(String paisEnvio) {
        this.paisEnvio = paisEnvio;
    }

    public String getCodigoEnvio() {
        return codigoEnvio;
    }

    public void setCodigoEnvio(String codigoEnvio) {
        this.codigoEnvio = codigoEnvio;
    }

    public String getCveZonaEnvio() {
        return cveZonaEnvio;
    }

    public void setCveZonaEnvio(String cveZonaEnvio) {
        this.cveZonaEnvio = cveZonaEnvio;
    }

    public String getReferenciaEnvio() {
        return referenciaEnvio;
    }

    public void setReferenciaEnvio(String referenciaEnvio) {
        this.referenciaEnvio = referenciaEnvio;
    }

    public String getCuentaContable() {
        return cuentaContable;
    }

    public void setCuentaContable(String cuentaContable) {
        this.cuentaContable = cuentaContable;
    }

    public String getAddendaF() {
        return addendaF;
    }

    public void setAddendaF(String addendaF) {
        this.addendaF = addendaF;
    }

    public String getAddendaD() {
        return addendaD;
    }

    public void setAddendaD(String addendaD) {
        this.addendaD = addendaD;
    }

    public String getNamespace() {
        return namespace;
    }

    public void setNamespace(String namespace) {
        this.namespace = namespace;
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

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getDesImpu1() {
        return desImpu1;
    }

    public void setDesImpu1(String desImpu1) {
        this.desImpu1 = desImpu1;
    }

    public String getDesImpu2() {
        return desImpu2;
    }

    public void setDesImpu2(String desImpu2) {
        this.desImpu2 = desImpu2;
    }

    public String getDesImpu3() {
        return desImpu3;
    }

    public void setDesImpu3(String desImpu3) {
        this.desImpu3 = desImpu3;
    }

    public String getDesImpu4() {
        return desImpu4;
    }

    public void setDesImpu4(String desImpu4) {
        this.desImpu4 = desImpu4;
    }

    public String getDesImpu5() {
        return desImpu5;
    }

    public void setDesImpu5(String desImpu5) {
        this.desImpu5 = desImpu5;
    }

    public String getDesImpu6() {
        return desImpu6;
    }

    public void setDesImpu6(String desImpu6) {
        this.desImpu6 = desImpu6;
    }

    public String getDesImpu7() {
        return desImpu7;
    }

    public void setDesImpu7(String desImpu7) {
        this.desImpu7 = desImpu7;
    }

    public String getDesImpu8() {
        return desImpu8;
    }

    public void setDesImpu8(String desImpu8) {
        this.desImpu8 = desImpu8;
    }

    public String getDesPer() {
        return desPer;
    }

    public void setDesPer(String desPer) {
        this.desPer = desPer;
    }

    public Double getLatGeneral() {
        return latGeneral;
    }

    public void setLatGeneral(Double latGeneral) {
        this.latGeneral = latGeneral;
    }

    public Double getLonGeneral() {
        return lonGeneral;
    }

    public void setLonGeneral(Double lonGeneral) {
        this.lonGeneral = lonGeneral;
    }

    public Double getLatEnvio() {
        return latEnvio;
    }

    public void setLatEnvio(Double latEnvio) {
        this.latEnvio = latEnvio;
    }

    public Double getLonEnvio() {
        return lonEnvio;
    }

    public void setLonEnvio(Double lonEnvio) {
        this.lonEnvio = lonEnvio;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public Timestamp getVersionSinc() {
        return versionSinc;
    }

    public void setVersionSinc(Timestamp versionSinc) {
        this.versionSinc = versionSinc;
    }

    public String getUsoCfdi() {
        return usoCfdi;
    }

    public void setUsoCfdi(String usoCfdi) {
        this.usoCfdi = usoCfdi;
    }

    public String getCvePaisSat() {
        return cvePaisSat;
    }

    public void setCvePaisSat(String cvePaisSat) {
        this.cvePaisSat = cvePaisSat;
    }

    public String getNumIdRegFiscal() {
        return numIdRegFiscal;
    }

    public void setNumIdRegFiscal(String numIdRegFiscal) {
        this.numIdRegFiscal = numIdRegFiscal;
    }

    public String getFormaDePagoSat() {
        return formaDePagoSat;
    }

    public void setFormaDePagoSat(String formaDePagoSat) {
        this.formaDePagoSat = formaDePagoSat;
    }

    public String getAddendaG() {
        return addendaG;
    }

    public void setAddendaG(String addendaG) {
        this.addendaG = addendaG;
    }

    public String getAddendaE() {
        return addendaE;
    }

    public void setAddendaE(String addendaE) {
        this.addendaE = addendaE;
    }

    public String getAddendaT() {
        return addendaT;
    }

    public void setAddendaT(String addendaT) {
        this.addendaT = addendaT;
    }

    public byte[] getUbicacionR() {
        return ubicacionR;
    }

    public void setUbicacionR(byte[] ubicacionR) {
        this.ubicacionR = ubicacionR;
    }

    public String getRegFiscal() {
        return regFiscal;
    }

    public void setRegFiscal(String regFiscal) {
        this.regFiscal = regFiscal;
    }

    public Integer getValRfc() {
        return valRfc;
    }

    public void setValRfc(Integer valRfc) {
        this.valRfc = valRfc;
    }

    public String getNombreComercial() {
        return nombreComercial;
    }

    public void setNombreComercial(String nombreComercial) {
        this.nombreComercial = nombreComercial;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Client{");
        sb.append("clave=").append(clave);
        sb.append(", status=").append(status);
        sb.append(", nombre=").append(nombre);
        sb.append(", rfc=").append(rfc);
        sb.append(", calle=").append(calle);
        sb.append(", numInt=").append(numInt);
        sb.append(", numExt=").append(numExt);
        sb.append(", cruzamientos=").append(cruzamientos);
        sb.append(", cruzamientos2=").append(cruzamientos2);
        sb.append(", colonia=").append(colonia);
        sb.append(", codigo=").append(codigo);
        sb.append(", localidad=").append(localidad);
        sb.append(", municipio=").append(municipio);
        sb.append(", estado=").append(estado);
        sb.append(", pais=").append(pais);
        sb.append(", nacionalidad=").append(nacionalidad);
        sb.append(", referDir=").append(referDir);
        sb.append(", telefono=").append(telefono);
        sb.append(", clasific=").append(clasific);
        sb.append(", fax=").append(fax);
        sb.append(", pagWeb=").append(pagWeb);
        sb.append(", curp=").append(curp);
        sb.append(", cveZona=").append(cveZona);
        sb.append(", imprimir=").append(imprimir);
        sb.append(", mail=").append(mail);
        sb.append(", nivelSec=").append(nivelSec);
        sb.append(", envioSilen=").append(envioSilen);
        sb.append(", emailPred=").append(emailPred);
        sb.append(", diaRev=").append(diaRev);
        sb.append(", diaPago=").append(diaPago);
        sb.append(", conCredito=").append(conCredito);
        sb.append(", diasCred=").append(diasCred);
        sb.append(", limCred=").append(limCred);
        sb.append(", saldo=").append(saldo);
        sb.append(", listaPrec=").append(listaPrec);
        sb.append(", cveBita=").append(cveBita);
        sb.append(", ultPagoD=").append(ultPagoD);
        sb.append(", ultPagoM=").append(ultPagoM);
        sb.append(", ultPagoF=").append(ultPagoF);
        sb.append(", descuento=").append(descuento);
        sb.append(", ultVentaD=").append(ultVentaD);
        sb.append(", ultCompM=").append(ultCompM);
        sb.append(", fchUltCom=").append(fchUltCom);
        sb.append(", ventas=").append(ventas);
        sb.append(", cveVend=").append(cveVend);
        sb.append(", cveObs=").append(cveObs);
        sb.append(", tipoEmpresa=").append(tipoEmpresa);
        sb.append(", matriz=").append(matriz);
        sb.append(", prospecto=").append(prospecto);
        sb.append(", calleEnvio=").append(calleEnvio);
        sb.append(", numIntEnvio=").append(numIntEnvio);
        sb.append(", numExtEnvio=").append(numExtEnvio);
        sb.append(", cruzamientosEnvio=").append(cruzamientosEnvio);
        sb.append(", cruzamientosEnvio2=").append(cruzamientosEnvio2);
        sb.append(", coloniaEnvio=").append(coloniaEnvio);
        sb.append(", localidadEnvio=").append(localidadEnvio);
        sb.append(", municipioEnvio=").append(municipioEnvio);
        sb.append(", estadoEnvio=").append(estadoEnvio);
        sb.append(", paisEnvio=").append(paisEnvio);
        sb.append(", codigoEnvio=").append(codigoEnvio);
        sb.append(", cveZonaEnvio=").append(cveZonaEnvio);
        sb.append(", referenciaEnvio=").append(referenciaEnvio);
        sb.append(", cuentaContable=").append(cuentaContable);
        sb.append(", addendaF=").append(addendaF);
        sb.append(", addendaD=").append(addendaD);
        sb.append(", namespace=").append(namespace);
        sb.append(", metodoDePago=").append(metodoDePago);
        sb.append(", numCtaPago=").append(numCtaPago);
        sb.append(", modelo=").append(modelo);
        sb.append(", desImpu1=").append(desImpu1);
        sb.append(", desImpu2=").append(desImpu2);
        sb.append(", desImpu3=").append(desImpu3);
        sb.append(", desImpu4=").append(desImpu4);
        sb.append(", desImpu5=").append(desImpu5);
        sb.append(", desImpu6=").append(desImpu6);
        sb.append(", desImpu7=").append(desImpu7);
        sb.append(", desImpu8=").append(desImpu8);
        sb.append(", desPer=").append(desPer);
        sb.append(", latGeneral=").append(latGeneral);
        sb.append(", lonGeneral=").append(lonGeneral);
        sb.append(", latEnvio=").append(latEnvio);
        sb.append(", lonEnvio=").append(lonEnvio);
        sb.append(", uuid=").append(uuid);
        sb.append(", versionSinc=").append(versionSinc);
        sb.append(", usoCfdi=").append(usoCfdi);
        sb.append(", cvePaisSat=").append(cvePaisSat);
        sb.append(", numIdRegFiscal=").append(numIdRegFiscal);
        sb.append(", formaDePagoSat=").append(formaDePagoSat);
        sb.append(", addendaG=").append(addendaG);
        sb.append(", addendaE=").append(addendaE);
        sb.append(", addendaT=").append(addendaT);
        sb.append(", ubicacionR=").append(ubicacionR);
        sb.append(", regFiscal=").append(regFiscal);
        sb.append(", valRfc=").append(valRfc);
        sb.append(", nombreComercial=").append(nombreComercial);
        sb.append('}');
        return sb.toString();
    }
    
    


}
