package com.mx.global.project.dto;

import javax.validation.constraints.*;
import java.io.Serializable;

public class ObsDocf01Dto implements Serializable {

    public ObsDocf01Dto(Integer cveObs, String strObs) {
        this.cveObs = cveObs;
        this.strObs = strObs;
    }

    
    
    
    @NotNull
    private Integer cveObs;

    @Size(max = 255)
    private String strObs;

    public Integer getCveObs() {
        return cveObs;
    }

    public void setCveObs(Integer cveObs) {
        this.cveObs = cveObs;
    }

    public String getStrObs() {
        return strObs;
    }

    public void setStrObs(String strObs) {
        this.strObs = strObs;
    }
}
