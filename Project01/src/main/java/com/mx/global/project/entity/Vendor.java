package com.mx.global.project.entity;

import java.time.LocalDateTime;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Column;
import javax.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;


@Entity
@Table(name = "VEND01")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vendor {

    @Id
    @Column(name = "CVE_VEND", length = 5, nullable = false)
    private String cveVend;

    @Column(name = "STATUS", length = 1, nullable = true)
    private String status;

    @Column(name = "NOMBRE", length = 30, nullable = true)
    private String nombre;

    @Column(name = "COMI", nullable = false)
    private Double comi;

    @Column(name = "CLASIFIC", length = 5, nullable = true)
    private String clasific;

    @Column(name = "CORREOE", length = 60, nullable = true)
    private String correoe;

    @Column(name = "UUID", length = 50, nullable = true)
    private String uuid;

    @Column(name = "VERSION_SINC", nullable = true)
    private LocalDateTime versionSinc;

    public String getCveVend() {
        return cveVend;
    }

    public void setCveVend(String cveVend) {
        this.cveVend = cveVend;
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

    public Double getComi() {
        return comi;
    }

    public void setComi(Double comi) {
        this.comi = comi;
    }

    public String getClasific() {
        return clasific;
    }

    public void setClasific(String clasific) {
        this.clasific = clasific;
    }

    public String getCorreoe() {
        return correoe;
    }

    public void setCorreoe(String correoe) {
        this.correoe = correoe;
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
    
    
    
    
}
