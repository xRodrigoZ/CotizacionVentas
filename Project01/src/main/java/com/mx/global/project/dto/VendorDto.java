package com.mx.global.project.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.LocalDateTime;

public class VendorDto implements Serializable {

    @NotNull
    @Size(max = 5)
    private String cveVend;

    @Size(max = 1)
    private String status;

    @Size(max = 30)
    private String nombre;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = false, message = "COMI debe ser positiva")
    private Double comi;

    @Size(max = 5)
    private String clasific;

    @Size(max = 60)
    @Email
    private String correoe;

    @Size(max = 50)
    private String uuid;

    private LocalDateTime versionSinc;

    public String getCveVend() { return cveVend; }
    public void setCveVend(String cveVend) { this.cveVend = cveVend; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Double getComi() { return comi; }
    public void setComi(Double comi) { this.comi = comi; }
    public String getClasific() { return clasific; }
    public void setClasific(String clasific) { this.clasific = clasific; }
    public String getCorreoe() { return correoe; }
    public void setCorreoe(String correoe) { this.correoe = correoe; }
    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
    public LocalDateTime getVersionSinc() { return versionSinc; }
    public void setVersionSinc(LocalDateTime versionSinc) { this.versionSinc = versionSinc; }
}
