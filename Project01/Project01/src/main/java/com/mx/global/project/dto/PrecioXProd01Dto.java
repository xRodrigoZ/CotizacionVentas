package com.mx.global.project.dto;

import java.io.Serializable;
import java.time.LocalDateTime;
import javax.validation.constraints.*;

public class PrecioXProd01Dto implements Serializable {

    public PrecioXProd01Dto() {
    }

    public PrecioXProd01Dto(String cveArt, Integer cvePrecio, Double precio, String uuid, LocalDateTime versionSinc, Double preciocimp) {
        this.cveArt = cveArt;
        this.cvePrecio = cvePrecio;
        this.precio = precio;
        this.uuid = uuid;
        this.versionSinc = versionSinc;
        this.preciocimp = preciocimp;
    }

    @NotNull(message = "La clave de artículo es obligatoria.")
    @Size(max = 16, message = "La clave de artículo no debe exceder los 16 caracteres.")
    private String cveArt;

    @NotNull(message = "La clave de precio es obligatoria.")
    private Integer cvePrecio;

    @DecimalMin(value = "0.0", inclusive = true, message = "El precio debe ser mayor o igual a 0.")
    private Double precio;

    @Size(max = 50, message = "El UUID no debe exceder los 50 caracteres.")
    private String uuid;

    private LocalDateTime versionSinc;

    @DecimalMin(value = "0.0", inclusive = true, message = "El precio con impuestos debe ser mayor o igual a 0.")
    private Double preciocimp;

    // Getters y Setters
    public String getCveArt() { return cveArt; }
    public void setCveArt(String cveArt) { this.cveArt = cveArt; }

    public Integer getCvePrecio() { return cvePrecio; }
    public void setCvePrecio(Integer cvePrecio) { this.cvePrecio = cvePrecio; }

    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }

    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }

    public LocalDateTime getVersionSinc() { return versionSinc; }
    public void setVersionSinc(LocalDateTime versionSinc) { this.versionSinc = versionSinc; }

    public Double getPreciocimp() { return preciocimp; }
    public void setPreciocimp(Double preciocimp) { this.preciocimp = preciocimp; }
}