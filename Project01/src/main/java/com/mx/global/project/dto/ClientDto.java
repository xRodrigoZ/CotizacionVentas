package com.mx.global.project.dto;

import javax.validation.constraints.*;
import java.io.Serializable;
import javax.validation.constraints.NotNull;


public class ClientDto implements Serializable {

    @NotNull(message = "La clave no puede ser nula")
    @Size(max = 50, message = "La clave no puede exceder los 50 caracteres")
    private String clave;

    @NotNull(message = "El estatus no puede ser nulo")
    @Size(max = 20, message = "El estatus no puede exceder los 20 caracteres")
    private String status;

    @NotNull(message = "El nombre no puede ser nulo")
    @Size(max = 100, message = "El nombre no puede exceder los 100 caracteres")
    private String nombre;

    @NotNull(message = "El RFC no puede ser nulo")
    @Size(max = 13, message = "El RFC debe tener 13 caracteres")
    private String RFC;

    @Size(max = 150, message = "La calle no puede exceder los 150 caracteres")
    private String calle;

    @Size(max = 20, message = "El número interior no puede exceder los 20 caracteres")
    private String numInterior;

    @Size(max = 20, message = "El número exterior no puede exceder los 20 caracteres")
    private String numExterior;

    @Size(max = 100, message = "El cruzamiento no puede exceder los 100 caracteres")
    private String cruzamiento1;

    @Size(max = 100, message = "El cruzamiento 2 no puede exceder los 100 caracteres")
    private String cruzamiento2;

    @Size(max = 100, message = "La colonia no puede exceder los 100 caracteres")
    private String colonia;

    @Size(max = 10, message = "El código postal no puede exceder los 10 caracteres")
    private String codigo;

    @Size(max = 100, message = "La localidad no puede exceder los 100 caracteres")
    private String localidad;

    @Size(max = 100, message = "El municipio no puede exceder los 100 caracteres")
    private String municipio;

    @Size(max = 100, message = "El estado no puede exceder los 100 caracteres")
    private String estado;

    @Size(max = 50, message = "El país no puede exceder los 50 caracteres")
    private String pais;

    @Size(max = 50, message = "La nacionalidad no puede exceder los 50 caracteres")
    private String nacionalidad;

    @Size(max = 150, message = "La referencia de dirección no puede exceder los 150 caracteres")
    private String referdir;

    @Size(max = 15, message = "El teléfono no puede exceder los 15 caracteres")
    private String telefono;

    @Size(max = 50, message = "La clasificación no puede exceder los 50 caracteres")
    private String clasificacion;

    @Size(max = 20, message = "El fax no puede exceder los 20 caracteres")
    private String fax;

    @Size(max = 100, message = "La página web no puede exceder los 100 caracteres")
    private String paginaWeb;

    @Size(max = 18, message = "El CURP no puede exceder los 18 caracteres")
    private String CURP;

    @Size(max = 10, message = "La clave de zona no puede exceder los 10 caracteres")
    private String cveZona;

    @Size(max = 10, message = "El campo Imprimir no puede exceder los 10 caracteres")
    private String imprimir;

    @Size(max = 100, message = "El mail no puede exceder los 100 caracteres")
    private String mail;

    @Size(max = 50, message = "El nivel de seguridad no puede exceder los 50 caracteres")
    private String nivelSec;

    @NotNull(message = "El campo Envio Silencio no puede ser nulo")
    private Boolean envioSilencio;

    @Size(max = 100, message = "El email predeterminado no puede exceder los 100 caracteres")
    private String emailPred;

    @Size(max = 10, message = "El día de revisión no puede exceder los 10 caracteres")
    private String diaRev;

    @Size(max = 10, message = "El día de pago no puede exceder los 10 caracteres")
    private String diaPago;

    @NotNull(message = "El campo con crédito no puede ser nulo")
    private Boolean conCredito;

    @Min(value = 0, message = "Los días de crédito deben ser positivos")
    private Integer diasCredito;

    @DecimalMin(value = "0.0", message = "El límite de crédito no puede ser negativo")
    private Double limCredito;

    @DecimalMin(value = "0.0", message = "El saldo no puede ser negativo")
    private Double saldo;

    @DecimalMin(value = "0.0", message = "La lista de precio no puede ser negativa")
    private Double listaPrecio;

    @Size(max = 50, message = "La clave de bitácora no puede exceder los 50 caracteres")
    private String cveBita;

    @Size(max = 20, message = "El último pago no puede exceder los 20 caracteres")
    private String ultPagoD;

    @Size(max = 20, message = "El último pago mensual no puede exceder los 20 caracteres")
    private String ultPagoM;

    @Size(max = 20, message = "El último pago final no puede exceder los 20 caracteres")
    private String ultPagoF;

    @DecimalMin(value = "0.0", message = "El descuento no puede ser negativo")
    private Double descuento;

    @Size(max = 20, message = "La última venta no puede exceder los 20 caracteres")
    private String ultVentaD;

    @Size(max = 20, message = "La última compra mensual no puede exceder los 20 caracteres")
    private String ultCompM;

    @Size(max = 20, message = "La fecha de última compra no puede exceder los 20 caracteres")
    private String fchUltComp;

    @DecimalMin(value = "0.0", message = "Las ventas no pueden ser negativas")
    private Double ventas;

    @Size(max = 50, message = "La clave del vendedor no puede exceder los 50 caracteres")
    private String cveVendedor;

    @Size(max = 50, message = "La clave de observación no puede exceder los 50 caracteres")
    private String cveObservacion;

    @Size(max = 50, message = "El tipo de empresa no puede exceder los 50 caracteres")
    private String tipoEmpresa;

    @Size(max = 50, message = "La matriz no puede exceder los 50 caracteres")
    private String matriz;

    @Size(max = 50, message = "El prospecto no puede exceder los 50 caracteres")
    private String prospecto;

    // Dirección de envío
    @Size(max = 150, message = "La calle de envío no puede exceder los 150 caracteres")
    private String calleEnvio;

    @Size(max = 20, message = "El número interior de envío no puede exceder los 20 caracteres")
    private String numIntEnvio;

    @Size(max = 20, message = "El número exterior de envío no puede exceder los 20 caracteres")
    private String numExtEnvio;

    @Size(max = 100, message = "El cruzamiento de envío no puede exceder los 100 caracteres")
    private String cruzamientoEnvio1;

    @Size(max = 100, message = "El cruzamiento 2 de envío no puede exceder los 100 caracteres")
    private String cruzamientoEnvio2;

    @Size(max = 100, message = "La colonia de envío no puede exceder los 100 caracteres")
    private String coloniaEnvio;

    @Size(max = 100, message = "La localidad de envío no puede exceder los 100 caracteres")
    private String localidadEnvio;

    @Size(max = 100, message = "El municipio de envío no puede exceder los 100 caracteres")
    private String municipioEnvio;

    @Size(max = 100, message = "El estado de envío no puede exceder los 100 caracteres")
    private String estadoEnvio;

    @Size(max = 50, message = "El país de envío no puede exceder los 50 caracteres")
    private String paisEnvio;

    @Size(max = 10, message = "El código de envío no puede exceder los 10 caracteres")
    private String codigoEnvio;

    @Size(max = 10, message = "La clave de zona de envío no puede exceder los 10 caracteres")
    private String cveZonaEnvio;

    @Size(max = 100, message = "La referencia de envío no puede exceder los 100 caracteres")
    private String referenciaEnvio;

    @Size(max = 50, message = "La cuenta contable no puede exceder los 50 caracteres")
    private String cuentaContable;

    // Addendas
    @Size(max = 100, message = "La addenda F no puede exceder los 100 caracteres")
    private String addendaF;

    @Size(max = 100, message = "La addenda D no puede exceder los 100 caracteres")
    private String addendaD;

    @Size(max = 50, message = "El namespace no puede exceder los 50 caracteres")
    private String namespace;

    // Método de pago
    @Size(max = 50, message = "El método de pago no puede exceder los 50 caracteres")
    private String metodoDePago;

    @Size(max = 50, message = "El número de cuenta de pago no puede exceder los 50 caracteres")
    private String numCtaPago;

    @Size(max = 50, message = "El modelo no puede exceder los 50 caracteres")
    private String modelo;

    // Descuentos de impuestos
    @DecimalMin(value = "0.0", message = "El descuento de impuestos no puede ser negativo")
    private Double desImpu1;

    @DecimalMin(value = "0.0", message = "El descuento de impuestos no puede ser negativo")
    private Double desImpu2;

    @DecimalMin(value = "0.0", message = "El descuento de impuestos no puede ser negativo")
    private Double desImpu3;

    @DecimalMin(value = "0.0", message = "El descuento de impuestos no puede ser negativo")
    private Double desImpu4;

    @DecimalMin(value = "0.0", message = "El descuento de impuestos no puede ser negativo")
    private Double desImpu5;

    @DecimalMin(value = "0.0", message = "El descuento de impuestos no puede ser negativo")
    private Double desImpu6;

    @DecimalMin(value = "0.0", message = "El descuento de impuestos no puede ser negativo")
    private Double desImpu7;

    @DecimalMin(value = "0.0", message = "El descuento de impuestos no puede ser negativo")
    private Double desImpu8;

    @DecimalMin(value = "0.0", message = "El descuento personal no puede ser negativo")
    private Double desPer;

    // Ubicación geográfica
    @DecimalMin(value = "0.0", message = "La latitud general no puede ser negativa")
    private Double latGeneral;

    @DecimalMin(value = "0.0", message = "La longitud general no puede ser negativa")
    private Double lonGeneral;

    @DecimalMin(value = "0.0", message = "La latitud de envío no puede ser negativa")
    private Double latEnvio;

    @DecimalMin(value = "0.0", message = "La longitud de envío no puede ser negativa")
    private Double lonEnvio;

    // Información adicional de registro fiscal y pagos
    @Size(max = 36, message = "El UUID no puede exceder los 36 caracteres")
    private String uuid;

    @Size(max = 10, message = "La versión de sincronización no puede exceder los 10 caracteres")
    private String versionSinc;

    @Size(max = 10, message = "El uso CFDI no puede exceder los 10 caracteres")
    private String usoCFDI;

    @Size(max = 3, message = "La clave del país SAT no puede exceder los 3 caracteres")
    private String cvePaisSat;

    @Size(max = 50, message = "El ID de registro fiscal no puede exceder los 50 caracteres")
    private String numIdRegFiscal;

    @Size(max = 50, message = "La forma de pago SAT no puede exceder los 50 caracteres")
    private String formaDePagoSat;

    @Size(max = 100, message = "La addenda G no puede exceder los 100 caracteres")
    private String addendaG;

    @Size(max = 100, message = "La addenda E no puede exceder los 100 caracteres")
    private String addendaE;

    @Size(max = 100, message = "La addenda T no puede exceder los 100 caracteres")
    private String addendaT;

    @Size(max = 100, message = "La ubicación R no puede exceder los 100 caracteres")
    private String ubicacionR;

    @Size(max = 100, message = "El registro fiscal no puede exceder los 100 caracteres")
    private String regFiscal;

    @Size(max = 100, message = "El valor del RFC no puede exceder los 100 caracteres")
    private String valRFC;

    @Size(max = 100, message = "El nombre comercial no puede exceder los 100 caracteres")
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
