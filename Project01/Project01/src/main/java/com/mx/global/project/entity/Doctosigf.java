package com.mx.global.project.entity;

import lombok.Data;
import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "DOCTOSIGF")
@IdClass(DoctosigfId.class)
@Data
public class Doctosigf implements Serializable {

    @Id
    @Column(name = "TIPO_DOC", length = 1, nullable = false)
    private String tipoDoc;

    @Id
    @Column(name = "CVE_DOC", length = 20, nullable = false)
    private String cveDoc;

    @Id
    @Column(name = "PARTIDA", nullable = false)
    private Integer partida;

    @Id
    @Column(name = "TIPO_DOC_E", length = 1, nullable = false)
    private String tipoDocE;

    @Id
    @Column(name = "CVE_DOC_E", length = 20, nullable = false)
    private String cveDocE;

    @Id
    @Column(name = "PART_E", nullable = false)
    private Integer partE;

    @Column(name = "ANT_SIG", length = 1)
    private String antSig;

    @Column(name = "CANT_E")
    private Double cantE;
}