package com.mx.global.project.entity;

import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Column;
import javax.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

@Entity
@Table(name = "CLIE01")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Client {

    @Id
    @Column(name = "CLAVE", length = 50, nullable = false)
    private String clave;

    @Column(name = "STATUS", length = 20, nullable = false)
    private String status;

    @Column(name = "NOMBRE", length = 100, nullable = false)
    private String nombre;

    @Column(name = "RFC", length = 13, nullable = false)
    private String RFC;

    @Column(name = "CALLE", length = 150, nullable = true)
    private String calle;

    @Column(name = "NUMINT", length = 20, nullable = true)
    private String numInterior;

    @Column(name = "NUMEXT", length = 20, nullable = true)
    private String numExterior;

    @Column(name = "CRUZAMIENTOS", length = 100, nullable = true)
    private String cruzamiento1;

    @Column(name = "CRUZAMIENTOS2", length = 100, nullable = true)
    private String cruzamiento2;

    @Column(name = "COLONIA", length = 100, nullable = true)
    private String colonia;

    @Column(name = "CODIGO", length = 10, nullable = true)
    private String codigo;

    @Column(name = "LOCALIDAD", length = 100, nullable = true)
    private String localidad;

    @Column(name = "MUNICIPIO", length = 100, nullable = true)
    private String municipio;

    @Column(name = "ESTADO", length = 100, nullable = true)
    private String estado;

    @Column(name = "PAIS", length = 50, nullable = true)
    private String pais;

    @Column(name = "NACIONALIDAD", length = 50, nullable = true)
    private String nacionalidad;

    @Column(name = "REFERDIR", length = 150, nullable = true)
    private String referdir;

    @Column(name = "TELEFONO", length = 15, nullable = true)
    private String telefono;

    @Column(name = "CLASIFIC", length = 50, nullable = true)
    private String clasificacion;

    @Column(name = "FAX", length = 20, nullable = true)
    private String fax;

    @Column(name = "PAG_WEB", length = 100, nullable = true)
    private String paginaWeb;

    @Column(name = "CURP", length = 18, nullable = true)
    private String CURP;

    @Column(name = "CVE_ZONA", length = 10, nullable = true)
    private String cveZona;

    @Column(name = "IMPRIR", length = 10, nullable = true)
    private String imprimir;

    @Column(name = "MAIL", length = 100, nullable = true)
    private String mail;

    @Column(name = "NIVELSEC", length = 50, nullable = true)
    private String nivelSec;

    @Column(name = "ENVIOSILEN", nullable = true)
    private Boolean envioSilencio;

    @Column(name = "EMAILPRED", length = 100, nullable = true)
    private String emailPred;

    @Column(name = "DIAREV", length = 10, nullable = true)
    private String diaRev;

    @Column(name = "DIAPAGO", length = 10, nullable = true)
    private String diaPago;

    @Column(name = "CON_CREDITO", nullable = true)
    private Boolean conCredito;

    @Column(name = "DIASCRED", nullable = true)
    private Integer diasCredito;

    @Column(name = "LIMCRED", nullable = true)
    private Double limCredito;

    @Column(name = "SALDO", nullable = true)
    private Double saldo;

    @Column(name = "LISTA_PREC", nullable = true)
    private Double listaPrecio;

    @Column(name = "CVE_BITA", length = 50, nullable = true)
    private String cveBita;

    @Column(name = "ULT_PAGOD", length = 20, nullable = true)
    private String ultPagoD;

    @Column(name = "ULT_PAGOM", length = 20, nullable = true)
    private String ultPagoM;

    @Column(name = "ULT_PAGOF", length = 20, nullable = true)
    private String ultPagoF;

    @Column(name = "DESCUENTO", nullable = true)
    private Double descuento;

    @Column(name = "ULT_VENTAD", length = 20, nullable = true)
    private String ultVentaD;

    @Column(name = "ULT_COMPM", length = 20, nullable = true)
    private String ultCompM;

    @Column(name = "FCH_ULTCOM", nullable = true)
    private String fchUltComp;

    @Column(name = "VENTAS", nullable = true)
    private Double ventas;

    @Column(name = "CVE_VEND", length = 50, nullable = true)
    private String cveVendedor;

    @Column(name = "CVE_OBS", length = 50, nullable = true)
    private String cveObservacion;

    @Column(name = "TIPO_EMPRESA", length = 50, nullable = true)
    private String tipoEmpresa;

    @Column(name = "MATRIZ", length = 50, nullable = true)
    private String matriz;

    @Column(name = "PROSPECTO", length = 50, nullable = true)
    private String prospecto;

    // Dirección de envío
    @Column(name = "CALLE_ENVIO", length = 150, nullable = true)
    private String calleEnvio;

    @Column(name = "NUMINT_ENVIO", length = 20, nullable = true)
    private String numIntEnvio;

    @Column(name = "NUMEXT_ENVIO", length = 20, nullable = true)
    private String numExtEnvio;

    @Column(name = "CRUZAMIENTOS_ENVIO", length = 100, nullable = true)
    private String cruzamientoEnvio1;

    @Column(name = "CRUZAMIENTOS_ENVIO2", length = 100, nullable = true)
    private String cruzamientoEnvio2;

    @Column(name = "COLONIA_ENVIO", length = 100, nullable = true)
    private String coloniaEnvio;

    @Column(name = "LOCALIDAD_ENVIO", length = 100, nullable = true)
    private String localidadEnvio;

    @Column(name = "MUNICIPIO_ENVIO", length = 100, nullable = true)
    private String municipioEnvio;

    @Column(name = "ESTADO_ENVIO", length = 100, nullable = true)
    private String estadoEnvio;

    @Column(name = "PAIS_ENVIO", length = 50, nullable = true)
    private String paisEnvio;

    @Column(name = "CODIGO_ENVIO", length = 10, nullable = true)
    private String codigoEnvio;

    @Column(name = "CVE_ZONA_ENVIO", length = 10, nullable = true)
    private String cveZonaEnvio;

    @Column(name = "REFERENCIA_ENVIO", length = 100, nullable = true)
    private String referenciaEnvio;

    @Column(name = "CUENTA_CONTABLE", length = 50, nullable = true)
    private String cuentaContable;

    // Addendas
    @Column(name = "ADDENDAF", length = 100, nullable = true)
    private String addendaF;

    @Column(name = "ADDENDAD", length = 100, nullable = true)
    private String addendaD;

    @Column(name = "NAMESPACE", length = 50, nullable = true)
    private String namespace;

    // Método de pago
    @Column(name = "METODODEPAGO", length = 50, nullable = true)
    private String metodoDePago;

    @Column(name = "NUMCTAPAGO", length = 50, nullable = true)
    private String numCtaPago;

    @Column(name = "MODELO", length = 50, nullable = true)
    private String modelo;

    // Descuentos de impuestos
    @Column(name = "DES_IMPU1", nullable = true)
    private Double desImpu1;

    @Column(name = "DES_IMPU2", nullable = true)
    private Double desImpu2;

    @Column(name = "DES_IMPU3", nullable = true)
    private Double desImpu3;

    @Column(name = "DES_IMPU4", nullable = true)
    private Double desImpu4;

    @Column(name = "DES_IMPU5", nullable = true)
    private Double desImpu5;

    @Column(name = "DES_IMPU6", nullable = true)
    private Double desImpu6;

    @Column(name = "DES_IMPU7", nullable = true)
    private Double desImpu7;

    @Column(name = "DES_IMPU8", nullable = true)
    private Double desImpu8;

    @Column(name = "DES_PER", nullable = true)
    private Double desPer;

    // Ubicación geográfica
    @Column(name = "LAT_GENERAL", nullable = true)
    private Double latGeneral;

    @Column(name = "LON_GENERAL", nullable = true)
    private Double lonGeneral;

    @Column(name = "LAT_ENVIO", nullable = true)
    private Double latEnvio;

    @Column(name = "LON_ENVIO", nullable = true)
    private Double lonEnvio;

    // Información adicional de registro fiscal y pagos
    @Column(name = "UUID", length = 36, nullable = true)
    private String uuid;

    @Column(name = "VERSION_SINC", length = 10, nullable = true)
    private String versionSinc;

    @Column(name = "USO_CFDI", length = 10, nullable = true)
    private String usoCFDI;

    @Column(name = "CVE_PAIS_SAT", length = 3, nullable = true)
    private String cvePaisSat;

    @Column(name = "NUMIDREGFISCAL", length = 50, nullable = true)
    private String numIdRegFiscal;

    @Column(name = "FORMADEPAGOSAT", length = 50, nullable = true)
    private String formaDePagoSat;

    @Column(name = "ADDENDAG", length = 100, nullable = true)
    private String addendaG;

    @Column(name = "ADDENDAE", length = 100, nullable = true)
    private String addendaE;

    @Column(name = "ADDENDAT", length = 100, nullable = true)
    private String addendaT;

    @Column(name = "UBICACION_R", length = 100, nullable = true)
    private String ubicacionR;

    @Column(name = "REG_FISC", length = 100, nullable = true)
    private String regFiscal;

    @Column(name = "VAL_RFC", length = 100, nullable = true)
    private String valRFC;

    @Column(name = "NOMBRECOMERCIAL", length = 100, nullable = true)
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

    public String getRFC() {
        return RFC;
    }

    public void setRFC(String RFC) {
        this.RFC = RFC;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getNumInterior() {
        return numInterior;
    }

    public void setNumInterior(String numInterior) {
        this.numInterior = numInterior;
    }

    public String getNumExterior() {
        return numExterior;
    }

    public void setNumExterior(String numExterior) {
        this.numExterior = numExterior;
    }

    public String getCruzamiento1() {
        return cruzamiento1;
    }

    public void setCruzamiento1(String cruzamiento1) {
        this.cruzamiento1 = cruzamiento1;
    }

    public String getCruzamiento2() {
        return cruzamiento2;
    }

    public void setCruzamiento2(String cruzamiento2) {
        this.cruzamiento2 = cruzamiento2;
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

    public String getReferdir() {
        return referdir;
    }

    public void setReferdir(String referdir) {
        this.referdir = referdir;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(String clasificacion) {
        this.clasificacion = clasificacion;
    }

    public String getFax() {
        return fax;
    }

    public void setFax(String fax) {
        this.fax = fax;
    }

    public String getPaginaWeb() {
        return paginaWeb;
    }

    public void setPaginaWeb(String paginaWeb) {
        this.paginaWeb = paginaWeb;
    }

    public String getCURP() {
        return CURP;
    }

    public void setCURP(String CURP) {
        this.CURP = CURP;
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

    public String getNivelSec() {
        return nivelSec;
    }

    public void setNivelSec(String nivelSec) {
        this.nivelSec = nivelSec;
    }

    public Boolean getEnvioSilencio() {
        return envioSilencio;
    }

    public void setEnvioSilencio(Boolean envioSilencio) {
        this.envioSilencio = envioSilencio;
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

    public Boolean getConCredito() {
        return conCredito;
    }

    public void setConCredito(Boolean conCredito) {
        this.conCredito = conCredito;
    }

    public Integer getDiasCredito() {
        return diasCredito;
    }

    public void setDiasCredito(Integer diasCredito) {
        this.diasCredito = diasCredito;
    }

    public Double getLimCredito() {
        return limCredito;
    }

    public void setLimCredito(Double limCredito) {
        this.limCredito = limCredito;
    }

    public Double getSaldo() {
        return saldo;
    }

    public void setSaldo(Double saldo) {
        this.saldo = saldo;
    }

    public Double getListaPrecio() {
        return listaPrecio;
    }

    public void setListaPrecio(Double listaPrecio) {
        this.listaPrecio = listaPrecio;
    }

    public String getCveBita() {
        return cveBita;
    }

    public void setCveBita(String cveBita) {
        this.cveBita = cveBita;
    }

    public String getUltPagoD() {
        return ultPagoD;
    }

    public void setUltPagoD(String ultPagoD) {
        this.ultPagoD = ultPagoD;
    }

    public String getUltPagoM() {
        return ultPagoM;
    }

    public void setUltPagoM(String ultPagoM) {
        this.ultPagoM = ultPagoM;
    }

    public String getUltPagoF() {
        return ultPagoF;
    }

    public void setUltPagoF(String ultPagoF) {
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

    public String getUltCompM() {
        return ultCompM;
    }

    public void setUltCompM(String ultCompM) {
        this.ultCompM = ultCompM;
    }

    public String getFchUltComp() {
        return fchUltComp;
    }

    public void setFchUltComp(String fchUltComp) {
        this.fchUltComp = fchUltComp;
    }

    public Double getVentas() {
        return ventas;
    }

    public void setVentas(Double ventas) {
        this.ventas = ventas;
    }

    public String getCveVendedor() {
        return cveVendedor;
    }

    public void setCveVendedor(String cveVendedor) {
        this.cveVendedor = cveVendedor;
    }

    public String getCveObservacion() {
        return cveObservacion;
    }

    public void setCveObservacion(String cveObservacion) {
        this.cveObservacion = cveObservacion;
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

    public String getCruzamientoEnvio1() {
        return cruzamientoEnvio1;
    }

    public void setCruzamientoEnvio1(String cruzamientoEnvio1) {
        this.cruzamientoEnvio1 = cruzamientoEnvio1;
    }

    public String getCruzamientoEnvio2() {
        return cruzamientoEnvio2;
    }

    public void setCruzamientoEnvio2(String cruzamientoEnvio2) {
        this.cruzamientoEnvio2 = cruzamientoEnvio2;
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

    public Double getDesImpu1() {
        return desImpu1;
    }

    public void setDesImpu1(Double desImpu1) {
        this.desImpu1 = desImpu1;
    }

    public Double getDesImpu2() {
        return desImpu2;
    }

    public void setDesImpu2(Double desImpu2) {
        this.desImpu2 = desImpu2;
    }

    public Double getDesImpu3() {
        return desImpu3;
    }

    public void setDesImpu3(Double desImpu3) {
        this.desImpu3 = desImpu3;
    }

    public Double getDesImpu4() {
        return desImpu4;
    }

    public void setDesImpu4(Double desImpu4) {
        this.desImpu4 = desImpu4;
    }

    public Double getDesImpu5() {
        return desImpu5;
    }

    public void setDesImpu5(Double desImpu5) {
        this.desImpu5 = desImpu5;
    }

    public Double getDesImpu6() {
        return desImpu6;
    }

    public void setDesImpu6(Double desImpu6) {
        this.desImpu6 = desImpu6;
    }

    public Double getDesImpu7() {
        return desImpu7;
    }

    public void setDesImpu7(Double desImpu7) {
        this.desImpu7 = desImpu7;
    }

    public Double getDesImpu8() {
        return desImpu8;
    }

    public void setDesImpu8(Double desImpu8) {
        this.desImpu8 = desImpu8;
    }

    public Double getDesPer() {
        return desPer;
    }

    public void setDesPer(Double desPer) {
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

    public String getVersionSinc() {
        return versionSinc;
    }

    public void setVersionSinc(String versionSinc) {
        this.versionSinc = versionSinc;
    }

    public String getUsoCFDI() {
        return usoCFDI;
    }

    public void setUsoCFDI(String usoCFDI) {
        this.usoCFDI = usoCFDI;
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

    public String getUbicacionR() {
        return ubicacionR;
    }

    public void setUbicacionR(String ubicacionR) {
        this.ubicacionR = ubicacionR;
    }

    public String getRegFiscal() {
        return regFiscal;
    }

    public void setRegFiscal(String regFiscal) {
        this.regFiscal = regFiscal;
    }

    public String getValRFC() {
        return valRFC;
    }

    public void setValRFC(String valRFC) {
        this.valRFC = valRFC;
    }

    public String getNombreComercial() {
        return nombreComercial;
    }

    public void setNombreComercial(String nombreComercial) {
        this.nombreComercial = nombreComercial;
    }

}
