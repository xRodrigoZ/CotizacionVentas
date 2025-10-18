package com.mx.global.project.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "VEND01")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vendor {

    @Id
    @Column(name = "CVE_VEND", length = 5, nullable = false)
    private String cveVend;

    @Column(name = "STATUS", length = 1, nullable = true)
    private String status;

    @Column(name = "NOMBRE", length = 30, nullable = true)
    private String nombre;

    @Column(name = "COMI", nullable = false)
    private Double comi;

    @Column(name = "CLASIFIC", length = 5, nullable = true)
    private String clasific;

    @Column(name = "CORREOE", length = 60, nullable = true)
    private String correoe;

    @Column(name = "UUID", length = 50, nullable = true)
    private String uuid;

    @Column(name = "VERSION_SINC", nullable = true)
    private LocalDateTime versionSinc;
}
