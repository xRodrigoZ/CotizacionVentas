package com.mx.global.project.dto;


import javax.validation.constraints.*;
import java.io.Serializable;
import java.sql.Timestamp;

public class ClientDto implements Serializable {

    public ClientDto() {
    }
    
    

    public ClientDto(String clave, String nombre, String calle, String numInt, String numExt, String cruzamientos, String cruzamientos2, String colonia, String codigo, String localidad, String municipio) {
        this.clave = clave;
        this.nombre = nombre;
        this.calle = calle;
        this.numInt = numInt;
        this.numExt = numExt;
	this.cruzamientos = cruzamientos;
	this.cruzamientos2 = cruzamientos2;
        this.colonia = colonia;
        this.codigo = codigo;
        this.localidad = localidad;
        this.municipio = municipio;
    }

    public ClientDto(String clave,String status, String nombre, String rfc, String calle, String numInt, String colonia, String codigo, String estado, String telefono, Double latEnvio, Double lonEnvio) {
        this.nombre = nombre;
        this.status = status;
        this.rfc = rfc;
        this.calle = calle;
        this.numInt = numInt;
        this.colonia = colonia;
        this.codigo = codigo;
        this.estado = estado;
        this.telefono = telefono;
        this.latEnvio = latEnvio;
        this.lonEnvio = lonEnvio;
        this.clave = clave;
    }

    public ClientDto(String clave, String status, String nombre, String rfc, String calle, String numInt, String numExt, String cruzamientos, String cruzamientos2, String colonia, String codigo, String localidad, String municipio, String estado, String pais, String nacionalidad, String referDir, String telefono, String clasific, String fax, String pagWeb, String curp, String cveZona, String imprimir, String mail, Integer nivelSec, String envioSilen, String emailPred, String diaRev, String diaPago, String conCredito, Integer diasCred, Double limCred, Double saldo, Integer listaPrec, Integer cveBita, String ultPagoD, Double ultPagoM, Timestamp ultPagoF, Double descuento, String ultVentaD, Double ultCompM, Timestamp fchUltCom, Double ventas, String cveVend, Integer cveObs, String tipoEmpresa, String matriz, String prospecto, String calleEnvio, String numIntEnvio, String numExtEnvio, String cruzamientosEnvio, String cruzamientosEnvio2, String coloniaEnvio, String localidadEnvio, String municipioEnvio, String estadoEnvio, String paisEnvio, String codigoEnvio, String cveZonaEnvio, String referenciaEnvio, String cuentaContable, String addendaF, String addendaD, String namespace, String metodoDePago, String numCtaPago, String modelo, String desImpu1, String desImpu2, String desImpu3, String desImpu4, String desImpu5, String desImpu6, String desImpu7, String desImpu8, String desPer, Double latGeneral, Double lonGeneral, Double latEnvio, Double lonEnvio, String uuid, Timestamp versionSinc, String usoCfdi, String cvePaisSat, String numIdRegFiscal, String formaDePagoSat, String addendaG, String addendaE, String addendaT, byte[] ubicacionR, String regFiscal, Integer valRfc, String nombreComercial) {
        this.clave = clave;
        this.status = status;
        this.nombre = nombre;
        this.rfc = rfc;
        this.calle = calle;
        this.numInt = numInt;
        this.numExt = numExt;
        this.cruzamientos = cruzamientos;
        this.cruzamientos2 = cruzamientos2;
        this.colonia = colonia;
        this.codigo = codigo;
        this.localidad = localidad;
        this.municipio = municipio;
        this.estado = estado;
        this.pais = pais;
        this.nacionalidad = nacionalidad;
        this.referDir = referDir;
        this.telefono = telefono;
        this.clasific = clasific;
        this.fax = fax;
        this.pagWeb = pagWeb;
        this.curp = curp;
        this.cveZona = cveZona;
        this.imprimir = imprimir;
        this.mail = mail;
        this.nivelSec = nivelSec;
        this.envioSilen = envioSilen;
        this.emailPred = emailPred;
        this.diaRev = diaRev;
        this.diaPago = diaPago;
        this.conCredito = conCredito;
        this.diasCred = diasCred;
        this.limCred = limCred;
        this.saldo = saldo;
        this.listaPrec = listaPrec;
        this.cveBita = cveBita;
        this.ultPagoD = ultPagoD;
        this.ultPagoM = ultPagoM;
        this.ultPagoF = ultPagoF;
        this.descuento = descuento;
        this.ultVentaD = ultVentaD;
        this.ultCompM = ultCompM;
        this.fchUltCom = fchUltCom;
        this.ventas = ventas;
        this.cveVend = cveVend;
        this.cveObs = cveObs;
        this.tipoEmpresa = tipoEmpresa;
        this.matriz = matriz;
        this.prospecto = prospecto;
        this.calleEnvio = calleEnvio;
        this.numIntEnvio = numIntEnvio;
        this.numExtEnvio = numExtEnvio;
        this.cruzamientosEnvio = cruzamientosEnvio;
        this.cruzamientosEnvio2 = cruzamientosEnvio2;
        this.coloniaEnvio = coloniaEnvio;
        this.localidadEnvio = localidadEnvio;
        this.municipioEnvio = municipioEnvio;
        this.estadoEnvio = estadoEnvio;
        this.paisEnvio = paisEnvio;
        this.codigoEnvio = codigoEnvio;
        this.cveZonaEnvio = cveZonaEnvio;
        this.referenciaEnvio = referenciaEnvio;
        this.cuentaContable = cuentaContable;
        this.addendaF = addendaF;
        this.addendaD = addendaD;
        this.namespace = namespace;
        this.metodoDePago = metodoDePago;
        this.numCtaPago = numCtaPago;
        this.modelo = modelo;
        this.desImpu1 = desImpu1;
        this.desImpu2 = desImpu2;
        this.desImpu3 = desImpu3;
        this.desImpu4 = desImpu4;
        this.desImpu5 = desImpu5;
        this.desImpu6 = desImpu6;
        this.desImpu7 = desImpu7;
        this.desImpu8 = desImpu8;
        this.desPer = desPer;
        this.latGeneral = latGeneral;
        this.lonGeneral = lonGeneral;
        this.latEnvio = latEnvio;
        this.lonEnvio = lonEnvio;
        this.uuid = uuid;
        this.versionSinc = versionSinc;
        this.usoCfdi = usoCfdi;
        this.cvePaisSat = cvePaisSat;
        this.numIdRegFiscal = numIdRegFiscal;
        this.formaDePagoSat = formaDePagoSat;
        this.addendaG = addendaG;
        this.addendaE = addendaE;
        this.addendaT = addendaT;
        this.ubicacionR = ubicacionR;
        this.regFiscal = regFiscal;
        this.valRfc = valRfc;
        this.nombreComercial = nombreComercial;
    }
    
    
    
    
    

  @NotNull(message = "La clave no puede ser nula")
    @Size(max = 10, message = "La clave no puede exceder los 10 caracteres")
    private String clave;

    @NotNull(message = "El estatus no puede ser nulo")
    @Size(max = 1, message = "El estatus no puede exceder 1 caracter")
    private String status;

    @Size(max = 254, message = "El nombre no puede exceder los 254 caracteres")
    private String nombre;

    @Size(max = 15, message = "El RFC no puede exceder los 15 caracteres")
    private String rfc;

    @Size(max = 80, message = "La calle no puede exceder los 80 caracteres")
    private String calle;

    @Size(max = 15, message = "El número interior no puede exceder los 15 caracteres")
    private String numInt;

    @Size(max = 15, message = "El número exterior no puede exceder los 15 caracteres")
    private String numExt;

    @Size(max = 40, message = "El cruzamiento no puede exceder los 40 caracteres")
    private String cruzamientos;

    @Size(max = 40, message = "El cruzamiento 2 no puede exceder los 40 caracteres")
    private String cruzamientos2;

    @Size(max = 50, message = "La colonia no puede exceder los 50 caracteres")
    private String colonia;

    @Size(max = 5, message = "El código postal no puede exceder los 5 caracteres")
    private String codigo;

    @Size(max = 50, message = "La localidad no puede exceder los 50 caracteres")
    private String localidad;

    @Size(max = 50, message = "El municipio no puede exceder los 50 caracteres")
    private String municipio;

    @Size(max = 50, message = "El estado no puede exceder los 50 caracteres")
    private String estado;

    @Size(max = 50, message = "El país no puede exceder los 50 caracteres")
    private String pais;

    @Size(max = 40, message = "La nacionalidad no puede exceder los 40 caracteres")
    private String nacionalidad;

    @Size(max = 255, message = "La referencia de dirección no puede exceder los 255 caracteres")
    private String referDir;

    @Size(max = 25, message = "El teléfono no puede exceder los 25 caracteres")
    private String telefono;

    @Size(max = 5, message = "La clasificación no puede exceder los 5 caracteres")
    private String clasific;

    @Size(max = 25, message = "El fax no puede exceder los 25 caracteres")
    private String fax;

    @Size(max = 60, message = "La página web no puede exceder los 60 caracteres")
    private String pagWeb;

    @Size(max = 18, message = "El CURP no puede exceder los 18 caracteres")
    private String curp;

    @Size(max = 6, message = "La clave de zona no puede exceder los 6 caracteres")
    private String cveZona;

    @Size(max = 1, message = "El campo Imprimir debe ser un solo caracter")
    private String imprimir;

    @Size(max = 1, message = "El mail debe ser un solo caracter")
    private String mail;

    private Integer nivelSec;

    @NotNull(message = "El campo Envio Silencio no puede ser nulo")
    @Size(max = 1, message = "EnvioSilencio debe ser un solo caracter")
    private String envioSilen;

    @Size(max = 512, message = "El email predeterminado no puede exceder los 512 caracteres")
    private String emailPred;

    @Size(max = 2, message = "El día de revisión no puede exceder los 2 caracteres")
    private String diaRev;

    @Size(max = 2, message = "El día de pago no puede exceder los 2 caracteres")
    private String diaPago;

    @NotNull(message = "El campo con crédito no puede ser nulo")
    @Size(max = 1, message = "conCredito debe ser un solo caracter")
    private String conCredito;

    private Integer diasCred;

    private Double limCred;

    private Double saldo;

    private Integer listaPrec;

    private Integer cveBita;

    @Size(max = 20, message = "El último pago no puede exceder los 20 caracteres")
    private String ultPagoD;

    private Double ultPagoM;

    private Timestamp ultPagoF;

    private Double descuento;

    @Size(max = 20, message = "La última venta no puede exceder los 20 caracteres")
    private String ultVentaD;

    private Double ultCompM;

    private Timestamp fchUltCom;

    private Double ventas;

    @Size(max = 5, message = "La clave del vendedor no puede exceder los 5 caracteres")
    private String cveVend;

    private Integer cveObs;

    @Size(max = 1, message = "El tipo de empresa debe ser un solo caracter")
    private String tipoEmpresa;

    @Size(max = 10, message = "La matriz no puede exceder los 10 caracteres")
    private String matriz;

    @Size(max = 1, message = "El prospecto debe ser un solo caracter")
    private String prospecto;

    @Size(max = 80, message = "La calle de envío no puede exceder los 80 caracteres")
    private String calleEnvio;

    @Size(max = 15, message = "El número interior de envío no puede exceder los 15 caracteres")
    private String numIntEnvio;

    @Size(max = 15, message = "El número exterior de envío no puede exceder los 15 caracteres")
    private String numExtEnvio;

    @Size(max = 40, message = "El cruzamiento de envío no puede exceder los 40 caracteres")
    private String cruzamientosEnvio;

    @Size(max = 40, message = "El cruzamiento 2 de envío no puede exceder los 40 caracteres")
    private String cruzamientosEnvio2;

    @Size(max = 50, message = "La colonia de envío no puede exceder los 50 caracteres")
    private String coloniaEnvio;

    @Size(max = 50, message = "La localidad de envío no puede exceder los 50 caracteres")
    private String localidadEnvio;

    @Size(max = 50, message = "El municipio de envío no puede exceder los 50 caracteres")
    private String municipioEnvio;

    @Size(max = 50, message = "El estado de envío no puede exceder los 50 caracteres")
    private String estadoEnvio;

    @Size(max = 50, message = "El país de envío no puede exceder los 50 caracteres")
    private String paisEnvio;

    @Size(max = 5, message = "El código de envío no puede exceder los 5 caracteres")
    private String codigoEnvio;

    @Size(max = 6, message = "La clave de zona de envío no puede exceder los 6 caracteres")
    private String cveZonaEnvio;

    @Size(max = 255, message = "La referencia de envío no puede exceder los 255 caracteres")
    private String referenciaEnvio;

    @Size(max = 28, message = "La cuenta contable no puede exceder los 28 caracteres")
    private String cuentaContable;

    @Size(max = 255, message = "La addenda F no puede exceder los 255 caracteres")
    private String addendaF;

    @Size(max = 255, message = "La addenda D no puede exceder los 255 caracteres")
    private String addendaD;

    @Size(max = 255, message = "El namespace no puede exceder los 255 caracteres")
    private String namespace;

    @Size(max = 255, message = "El método de pago no puede exceder los 255 caracteres")
    private String metodoDePago;

    @Size(max = 255, message = "El número de cuenta de pago no puede exceder los 255 caracteres")
    private String numCtaPago;

    @Size(max = 255, message = "El modelo no puede exceder los 255 caracteres")
    private String modelo;

    @Pattern(regexp = "[SN]", message = "El descuento de impuestos debe ser 'S' o 'N'")
    private String desImpu1;

    @Pattern(regexp = "[SN]", message = "El descuento de impuestos debe ser 'S' o 'N'")
    private String desImpu2;

    @Pattern(regexp = "[SN]", message = "El descuento de impuestos debe ser 'S' o 'N'")
    private String desImpu3;

    @Pattern(regexp = "[SN]", message = "El descuento de impuestos debe ser 'S' o 'N'")
    private String desImpu4;

    @Pattern(regexp = "[SN]", message = "El descuento de impuestos debe ser 'S' o 'N'")
    private String desImpu5;

    @Pattern(regexp = "[SN]", message = "El descuento de impuestos debe ser 'S' o 'N'")
    private String desImpu6;

    @Pattern(regexp = "[SN]", message = "El descuento de impuestos debe ser 'S' o 'N'")
    private String desImpu7;

    @Pattern(regexp = "[SN]", message = "El descuento de impuestos debe ser 'S' o 'N'")
    private String desImpu8;

    @Pattern(regexp = "[SN]", message = "El descuento personal debe ser 'S' o 'N'")
    private String desPer;

    @DecimalMin(value = "0.0", message = "La latitud general no puede ser negativa")
    private Double latGeneral;

    @DecimalMin(value = "0.0", message = "La longitud general no puede ser negativa")
    private Double lonGeneral;

    @DecimalMin(value = "0.0", message = "La latitud de envío no puede ser negativa")
    private Double latEnvio;

    @DecimalMin(value = "0.0", message = "La longitud de envío no puede ser negativa")
    private Double lonEnvio;

    @Size(max = 50, message = "El UUID no puede exceder los 50 caracteres")
    private String uuid;

    private Timestamp versionSinc;

    @Size(max = 5, message = "El uso CFDI no puede exceder los 5 caracteres")
    private String usoCfdi;

    @Size(max = 5, message = "La clave del país SAT no puede exceder los 5 caracteres")
    private String cvePaisSat;

    @Size(max = 128, message = "El ID de registro fiscal no puede exceder los 128 caracteres")
    private String numIdRegFiscal;

    @Size(max = 5, message = "La forma de pago SAT no puede exceder los 5 caracteres")
    private String formaDePagoSat;

    @Size(max = 255, message = "La addenda G no puede exceder los 255 caracteres")
    private String addendaG;

    @Size(max = 255, message = "La addenda E no puede exceder los 255 caracteres")
    private String addendaE;

    @Size(max = 255, message = "La addenda T no puede exceder los 255 caracteres")
    private String addendaT;

    private byte[] ubicacionR;

    @Size(max = 4, message = "El registro fiscal no puede exceder los 4 caracteres")
    private String regFiscal;

    private Integer valRfc;

    @Size(max = 254, message = "El nombre comercial no puede exceder los 254 caracteres")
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

    
    
}
