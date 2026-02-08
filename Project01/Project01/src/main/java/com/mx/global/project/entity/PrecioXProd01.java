package com.mx.global.project.entity;

import java.io.Serializable;
import java.time.LocalDateTime;
import javax.persistence.*;

@Entity
@Table(name = "PRECIO_X_PROD01")
public class PrecioXProd01 implements Serializable {

    private static final long serialVersionUID = 1L;

    @EmbeddedId
    private PrecioXProd01Id id;

    @Column(name = "PRECIO")
    private Double precio;

    @Column(name = "UUID", length = 50)
    private String uuid;

    @Column(name = "VERSION_SINC")
    private LocalDateTime versionSinc;

    @Column(name = "PRECIOCIMP")
    private Double preciocimp;

    // Getters y Setters
    public PrecioXProd01Id getId() { return id; }
    public void setId(PrecioXProd01Id id) { this.id = id; }

    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }

    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }

    public LocalDateTime getVersionSinc() { return versionSinc; }
    public void setVersionSinc(LocalDateTime versionSinc) { this.versionSinc = versionSinc; }

    public Double getPreciocimp() { return preciocimp; }
    public void setPreciocimp(Double preciocimp) { this.preciocimp = preciocimp; }
}