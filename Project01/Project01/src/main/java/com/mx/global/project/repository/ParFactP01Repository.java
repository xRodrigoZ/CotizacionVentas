/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mx.global.project.repository;

import com.mx.global.project.dto.ParFactP01Dto;
import com.mx.global.project.entity.ParFactP01;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 *
 * @author rodrigo
 */
public interface ParFactP01Repository extends JpaRepository<ParFactP01, String> {

    @Query("SELECT MAX(p.cveDoc) FROM ParFactP01 p WHERE p.cveDoc NOT LIKE 'FACT-%' AND p.cveDoc NOT LIKE '%-%'")
    String obtenerUltimaClaveDoc();

    Optional<ParFactP01> findByCveDocAndNumPar(String cveDoc,
            Integer numPar);
}
