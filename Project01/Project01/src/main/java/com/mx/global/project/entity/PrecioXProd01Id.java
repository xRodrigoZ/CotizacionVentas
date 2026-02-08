package com.mx.global.project.entity;

import java.io.Serializable;
import java.util.Objects;
import javax.persistence.Column;
import javax.persistence.Embeddable;

@Embeddable
public class PrecioXProd01Id implements Serializable {

    private static final long serialVersionUID = 1L;

    @Column(name = "CVE_ART", length = 16, nullable = false)
    private String cveArt;

    @Column(name = "CVE_PRECIO", nullable = false)
    private Integer cvePrecio;

    public PrecioXProd01Id() {}

    public PrecioXProd01Id(String cveArt, Integer cvePrecio) {
        this.cveArt = cveArt;
        this.cvePrecio = cvePrecio;
    }

    // Getters, Setters, Equals y HashCode
    public String getCveArt() { return cveArt; }
    public void setCveArt(String cveArt) { this.cveArt = cveArt; }

    public Integer getCvePrecio() { return cvePrecio; }
    public void setCvePrecio(Integer cvePrecio) { this.cvePrecio = cvePrecio; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PrecioXProd01Id that = (PrecioXProd01Id) o;
        return Objects.equals(cveArt, that.cveArt) && Objects.equals(cvePrecio, that.cvePrecio);
    }

    @Override
    public int hashCode() { return Objects.hash(cveArt, cvePrecio); }
}