package com.mx.global.project.entity;

import javax.persistence.*;
import lombok.*;
import javax.validation.constraints.*;
import java.sql.Timestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "BITA01")
public class Bita01 {

    @Id
    @Column(name = "CVE_BITA")
    private Integer cveBita;

    @Column(name = "CVE_CLIE")
    private String cveClie;

    @Column(name = "CVE_CAMPANIA")
    private String cveCampania;

    @Column(name = "CVE_ACTIVIDAD")
    private String cveActividad;

    @Column(name = "FECHAHORA")
    private LocalDateTime fechaHora;

    @Column(name = "CVE_USUARIO")
    private Short cveUsuario;

    @Column(name = "OBSERVACIONES")
    private String observaciones;

    @Column(name = "STATUS")
    private String status;

    @Column(name = "NOM_USUARIO")
    private String nomUsuario;

    public Integer getCveBita() {
        return cveBita;
    }

    public void setCveBita(Integer cveBita) {
        this.cveBita = cveBita;
    }

    public String getCveClie() {
        return cveClie;
    }

    public void setCveClie(String cveClie) {
        this.cveClie = cveClie;
    }

    public String getCveCampania() {
        return cveCampania;
    }

    public void setCveCampania(String cveCampania) {
        this.cveCampania = cveCampania;
    }

    public String getCveActividad() {
        return cveActividad;
    }

    public void setCveActividad(String cveActividad) {
        this.cveActividad = cveActividad;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public Short getCveUsuario() {
        return cveUsuario;
    }

    public void setCveUsuario(Short cveUsuario) {
        this.cveUsuario = cveUsuario;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getNomUsuario() {
        return nomUsuario;
    }

    public void setNomUsuario(String nomUsuario) {
        this.nomUsuario = nomUsuario;
    }

    
}