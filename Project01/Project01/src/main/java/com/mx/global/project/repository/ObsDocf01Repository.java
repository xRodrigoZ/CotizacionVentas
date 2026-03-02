package com.mx.global.project.repository;

import com.mx.global.project.entity.ObsDocf01;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ObsDocf01Repository extends JpaRepository<ObsDocf01, Integer> {

    // Extraer solo el texto (Requiere @Query explícito)
    @Query("SELECT o.strObs FROM ObsDocf01 o WHERE o.cveObs = :cveObs")
    Optional<String> findStrObsByCveObs(@Param("cveObs") Integer cveObs);

    // Obtener la clave máxima actual (Si la tabla está vacía, devuelve 0)
    @Query("SELECT COALESCE(MAX(o.cveObs), 0) FROM ObsDocf01 o")
    Integer findMaxCveObs();
}