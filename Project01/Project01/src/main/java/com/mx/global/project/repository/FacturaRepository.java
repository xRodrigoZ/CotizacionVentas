/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mx.global.project.repository;

import com.mx.global.project.entity.Factura;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author rodrigo
 */
public interface FacturaRepository extends JpaRepository<Factura, String> {

    List<Factura> findByCveVend(String cveVend);

    List<Factura> findByCveVendAndFechaElabBetween(
            String cveVend,
            LocalDateTime start,
            LocalDateTime end
    );

    @Query("SELECT MAX(f.cveDoc) FROM Factura f WHERE f.cveDoc NOT LIKE '%-%'")
    String obtenerUltimaClaveDoc();

    @Transactional
    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query(value = "UPDATE FACTP01 SET BLOQ = 'N' WHERE TRIM(CVE_DOC) = TRIM(:cveDoc)", nativeQuery = true)
    int liberarBloqueoDocumento(@Param("cveDoc") String cveDoc);

    @Modifying
    @Query(value = "DELETE FROM PAR_FACTP01 WHERE CVE_DOC = :cveDoc", nativeQuery = true)
    void deleteParFact(@Param("cveDoc") String cveDoc);

    @Modifying
    @Query(value = "DELETE FROM BITA01 WHERE CVE_BITA = (SELECT CVE_BITA FROM FACTP01 WHERE CVE_DOC = :cveDoc)", nativeQuery = true)
    void deleteBita(@Param("cveDoc") String cveDoc);

    @Modifying
    @Query(value = "DELETE FROM OBS_DOCF01 WHERE CVE_OBS = (SELECT CVE_OBS FROM FACTP01 WHERE CVE_DOC = :cveDoc)", nativeQuery = true)
    void deleteObs(@Param("cveDoc") String cveDoc);

    @Modifying
    @Query(value = "DELETE FROM FACTP01 WHERE CVE_DOC = :cveDoc", nativeQuery = true)
    void deleteFact(@Param("cveDoc") String cveDoc);

    @Query(value = "SELECT * FROM FACTP01 WHERE CVE_DOC = :cveDoc", nativeQuery = true)
    Optional<Map<String, Object>> findFacturaData(@Param("cveDoc") String cveDoc);

    @Query(value = "SELECT COUNT(*) FROM PAR_FACTP01 WHERE CVE_DOC = :cveDoc", nativeQuery = true)
    int countPartidas(@Param("cveDoc") String cveDoc);
}
