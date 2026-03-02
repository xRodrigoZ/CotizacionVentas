package com.mx.global.project.entity;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "OBS_DOCF01")
@Data
public class ObsDocf01 implements Serializable {

    @Id
    @Column(name = "CVE_OBS", nullable = false)
    private Integer cveObs;

    @Column(name = "STR_OBS", length = 255)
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
