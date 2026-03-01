package com.mx.global.project.dto;
import java.time.LocalDateTime;

public class BitaDto {

    private Integer cveBita;

    private String cveClie;

    private String cveCampania;

    private String cveActividad;

    private LocalDateTime fechaHora;

    private Short cveUsuario;

    private String observaciones;

    private String status;

    private String nomUsuario;

    public BitaDto(Integer cveBita, String cveClie, String cveCampania, String cveActividad, 

                   LocalDateTime fechaHora, Short cveUsuario, String observaciones, 

                   String status, String nomUsuario) {

        this.cveBita = cveBita;

        this.cveClie = cveClie;

        this.cveCampania = cveCampania;

        this.cveActividad = cveActividad;

        this.fechaHora = fechaHora;

        this.cveUsuario = cveUsuario;

        this.observaciones = observaciones;

        this.status = status;

        this.nomUsuario = nomUsuario;

    }
    
    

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