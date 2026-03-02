package com.mx.global.project.dto;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.io.Serializable;

public class DoctosigfDto implements Serializable {

    @NotNull
    @Size(max = 1)
    private String tipoDoc;

    @NotNull
    @Size(max = 20)
    private String cveDoc;

    @NotNull
    private Integer partida;

    @NotNull
    @Size(max = 1)
    private String tipoDocE;

    @NotNull
    @Size(max = 20)
    private String cveDocE;

    @NotNull
    private Integer partE;

    @Size(max = 1)
    private String antSig;

    @NotNull
    private Double cantE;

    // Generar Getters y Setters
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

    public String getAntSig() { return antSig; }
    public void setAntSig(String antSig) { this.antSig = antSig; }

    public Double getCantE() { return cantE; }
    public void setCantE(Double cantE) { this.cantE = cantE; }
}