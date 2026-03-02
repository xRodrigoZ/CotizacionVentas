package com.mx.global.project.entity;

import java.io.Serializable;
import java.util.Objects;

public class DoctosigfId implements Serializable {
    
    private String tipoDoc;
    private String cveDoc;
    private Integer partida;
    private String tipoDocE;
    private String cveDocE;
    private Integer partE;

    public DoctosigfId() {}

    public DoctosigfId(String tipoDoc, String cveDoc, Integer partida, String tipoDocE, String cveDocE, Integer partE) {
        this.tipoDoc = tipoDoc;
        this.cveDoc = cveDoc;
        this.partida = partida;
        this.tipoDocE = tipoDocE;
        this.cveDocE = cveDocE;
        this.partE = partE;
    }

    // Getters y Setters
    public String getTipoDoc() { return tipoDoc; }
    public void setTipoDoc(String tipoDoc) { this.tipoDoc = tipoDoc; }

    public String getCveDoc() { return cveDoc; }
    public void setCveDoc(String cveDoc) { this.cveDoc = cveDoc; }

    public Integer getPartida() { return partida; }
    public void setPartida(Integer partida) { this.partida = partida; }

    public String getTipoDocE() { return tipoDocE; }
    public void setTipoDocE(String tipoDocE) { this.tipoDocE = tipoDocE; }

    public String getCveDocE() { return cveDocE; }
    public void setCveDocE(String cveDocE) { this.cveDocE = cveDocE; }

    public Integer getPartE() { return partE; }
    public void setPartE(Integer partE) { this.partE = partE; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DoctosigfId that = (DoctosigfId) o;
        return Objects.equals(tipoDoc, that.tipoDoc) &&
               Objects.equals(cveDoc, that.cveDoc) &&
               Objects.equals(partida, that.partida) &&
               Objects.equals(tipoDocE, that.tipoDocE) &&
               Objects.equals(cveDocE, that.cveDocE) &&
               Objects.equals(partE, that.partE);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tipoDoc, cveDoc, partida, tipoDocE, cveDocE, partE);
    }
}