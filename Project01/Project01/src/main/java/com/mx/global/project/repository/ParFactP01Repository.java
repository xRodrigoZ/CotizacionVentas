/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mx.global.project.repository;

import com.mx.global.project.entity.ParFactP01;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 *
 * @author rodrigo
 */
public interface ParFactP01Repository extends JpaRepository<ParFactP01, String> {

    @Query("SELECT MAX(p.cveDoc) FROM ParFactP01 p WHERE p.cveDoc NOT LIKE 'FACT-%' AND p.cveDoc NOT LIKE '%-%'")
    String obtenerUltimaClaveDoc();

    @Query(value = "SELECT COSTO_PROM, CVE_PRODSERV, CVE_UNIDAD FROM INVE01 WHERE CVE_ART = :cveArt",
            nativeQuery = true)
    Map<String, Object> obtenerDatosArticulo(@Param("cveArt") String cveArt);

    @Modifying
    @Query(value = "UPDATE INVE01 SET PEND_SURT = PEND_SURT + :cantidad WHERE CVE_ART = :cveArt",
            nativeQuery = true)
    void actualizarPendienteSurtido(@Param("cantidad") Double cantidad, @Param("cveArt") String cveArt);

    @Query(value = """
SELECT *
FROM PAR_FACTP01
WHERE LTRIM(RTRIM(CVE_DOC)) = :cveDoc
ORDER BY NUM_PAR
""", nativeQuery = true)
    List<ParFactP01> obtenerPartidasFactura(
            @Param("cveDoc") String cveDoc
    );

    @Modifying
    @Transactional
    @Query(value = """
DELETE FROM PAR_FACTP01
WHERE TRIM(CVE_DOC) = :cveDoc
""", nativeQuery = true)
    int eliminarPartidasFactura(
            @Param("cveDoc") String cveDoc
    );

    @Query(value = """
SELECT CVE_ART, CANT
FROM PAR_FACTP01
WHERE TRIM((CVE_DOC)) = :cveDoc
""", nativeQuery = true)
    List<Object[]> obtenerPartidasPedido(@Param("cveDoc") String cveDoc);

}
