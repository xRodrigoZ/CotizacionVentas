package com.mx.global.project.entity;

import java.io.Serializable;
import javax.persistence.Column;
import java.util.Objects;

public class ParFactP01Id implements Serializable {

    public ParFactP01Id(String cveDoc, Integer numPar) {
        this.cveDoc = cveDoc;
        this.numPar = numPar;
    }
    
    

    @Column(name = "CVE_DOC", length = 20)
    private String cveDoc;

    @Column(name = "NUM_PAR")
    private Integer numPar;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ParFactP01Id that = (ParFactP01Id) o;
        return Objects.equals(cveDoc, that.cveDoc) && Objects.equals(numPar, that.numPar);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cveDoc, numPar);
    }

    public String getCveDoc() {
        return cveDoc;
    }

    public void setCveDoc(String cveDoc) {
        this.cveDoc = cveDoc;
    }

    public Integer getNumPar() {
        return numPar;
    }

    public void setNumPar(Integer numPar) {
        this.numPar = numPar;
    }
}
