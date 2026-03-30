package com.mx.global.project.entity;

import java.time.LocalDateTime;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "FOLIOSF01")
@Data
@IdClass(FoliosF01Id.class)
public class FoliosF01 {

    @Id
    @Column(name = "TIP_DOC", length = 1, nullable = false)
    private String tipDoc;

    @Id
    @Column(name = "SERIE", length = 10, nullable = false)
    private String serie;

    @Column(name = "FOLIODESDE")
    private Integer folioDesde;

    @Column(name = "FOLIOHASTA")
    private Integer folioHasta;

    @Column(name = "AUTORIZA")
    private Integer autoriza;

    @Column(name = "AUTOANIO", length = 4)
    private String autoAnio;

    @Column(name = "ULT_DOC")
    private Integer ultDoc;

    @Column(name = "TIPO", length = 1)
    private String tipo;

    @Column(name = "FECH_ULT_DOC")
    private LocalDateTime fechUltDoc;

    @Column(name = "CBB", length = 50)
    private String cbb;

    @Column(name = "FECHAAPROBCBB")
    private LocalDateTime fechaAprobCbb;

    @Column(name = "IMGCBB")
    private byte[] imgCbb;

    @Column(name = "FOLIOPERSONALIZADO", length = 1)
    private String folioPersonalizado;

    @Column(name = "PARCIALIDAD", length = 1)
    private String parcialidad;

    @Column(name = "STATUS", length = 1)
    private String status;

    public String getTipDoc() {
        return tipDoc;
    }

    public void setTipDoc(String tipDoc) {
        this.tipDoc = tipDoc;
    }

    public String getSerie() {
        return serie;
    }

    public void setSerie(String serie) {
        this.serie = serie;
    }

    public Integer getFolioDesde() {
        return folioDesde;
    }

    public void setFolioDesde(Integer folioDesde) {
        this.folioDesde = folioDesde;
    }

    public Integer getFolioHasta() {
        return folioHasta;
    }

    public void setFolioHasta(Integer folioHasta) {
        this.folioHasta = folioHasta;
    }

    public Integer getAutoriza() {
        return autoriza;
    }

    public void setAutoriza(Integer autoriza) {
        this.autoriza = autoriza;
    }

    public String getAutoAnio() {
        return autoAnio;
    }

    public void setAutoAnio(String autoAnio) {
        this.autoAnio = autoAnio;
    }

    public Integer getUltDoc() {
        return ultDoc;
    }

    public void setUltDoc(Integer ultDoc) {
        this.ultDoc = ultDoc;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public LocalDateTime getFechUltDoc() {
        return fechUltDoc;
    }

    public void setFechUltDoc(LocalDateTime fechUltDoc) {
        this.fechUltDoc = fechUltDoc;
    }

    public String getCbb() {
        return cbb;
    }

    public void setCbb(String cbb) {
        this.cbb = cbb;
    }

    public LocalDateTime getFechaAprobCbb() {
        return fechaAprobCbb;
    }

    public void setFechaAprobCbb(LocalDateTime fechaAprobCbb) {
        this.fechaAprobCbb = fechaAprobCbb;
    }

    public byte[] getImgCbb() {
        return imgCbb;
    }

    public void setImgCbb(byte[] imgCbb) {
        this.imgCbb = imgCbb;
    }

    public String getFolioPersonalizado() {
        return folioPersonalizado;
    }

    public void setFolioPersonalizado(String folioPersonalizado) {
        this.folioPersonalizado = folioPersonalizado;
    }

    public String getParcialidad() {
        return parcialidad;
    }

    public void setParcialidad(String parcialidad) {
        this.parcialidad = parcialidad;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}
