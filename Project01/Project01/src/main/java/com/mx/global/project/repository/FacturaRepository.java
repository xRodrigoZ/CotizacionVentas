/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mx.global.project.repository;

import com.mx.global.project.dto.FacturaDto;
import com.mx.global.project.entity.Factura;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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

    Page<Factura> findAllByOrderByFechaDocDesc(Pageable pageable);

    @Query("""
SELECT new map(
    f.cveDoc as cveDoc,
    f.fechaDoc as fechaDoc,
    f.canTot as canTot,
    c.nombre as nombreCliente
)
FROM Factura f
JOIN Client c ON c.clave = f.cveClpv
ORDER BY f.fechaDoc DESC
""")
    Page<Map<String, Object>> obtenerFacturas(Pageable pageable);

    @Query("""
SELECT new map(
    f.cveDoc as cveDoc,
    f.fechaDoc as fechaDoc,
    f.canTot as total,
    c.nombre as nombreCliente
)
FROM Factura f, Client c
WHERE c.clave = f.cveClpv
AND TRIM(f.cveDoc) = TRIM(:clavePedido)
ORDER BY f.fechaDoc DESC
""")
    List<Map<String, Object>> buscarPorPedido(@Param("clavePedido") String clavePedido);

    @Query("""
SELECT new map(
    f.cveDoc as cveDoc,
    f.fechaDoc as fechaDoc,
    f.canTot as total,
    c.nombre as nombreCliente
)
FROM Factura f, Client c
WHERE c.clave = f.cveClpv
AND LOWER(c.nombre) LIKE LOWER(CONCAT('%', :nombreCliente, '%'))
ORDER BY f.fechaDoc DESC
""")
    List<Map<String, Object>> buscarPorCliente(@Param("nombreCliente") String nombreCliente);

    @Query("""
SELECT new map(
    TRIM(f.cveDoc) as cveDoc,
    f.fechaDoc as fechaDoc,
    f.fechaVen as fechaVen,
    f.canTot as total,
    f.cveObs as cveObs,
    TRIM(f.cveClpv) as cveClpv,
    c.nombre as nombreCliente
)
FROM Factura f
JOIN Client c ON TRIM(c.clave) = TRIM(f.cveClpv)
WHERE TRIM(f.cveDoc) = :cveDoc
""")
    Map<String, Object> obtenerFacturaPorClave(@Param("cveDoc") String cveDoc);

    @Modifying
    @Transactional
    @Query("""
UPDATE Factura f
SET 
    f.fechaVen = :fechaVen,
    f.canTot = :total,
    f.impTot4 = :iva,
    f.importe = :importe
WHERE TRIM(f.cveDoc) = :cveDoc
""")
    void actualizarFactura(
            @Param("cveDoc") String cveDoc,
            @Param("fechaVen") LocalDateTime fechaVen,
            @Param("total") Double total,
            @Param("iva") Double iva,
            @Param("importe") Double importe
    );

    @Query(value = """
SELECT 
    TRIM(f.CVE_DOC) AS CVE_DOC,
    f.FECHA_DOC,
    f.CAN_TOT,
    c.NOMBRE AS NOMBRE_CLIENTE,
    p.NUM_PAR,
    i.CVE_ART,
    i.DESCR AS DESCR_ART,
    p.CANT,
    p.TOT_PARTIDA
FROM FACTP01 f
JOIN CLIE01 c 
    ON c.CLAVE = f.CVE_CLPV
LEFT JOIN PAR_FACTP01 p 
    ON TRIM(p.CVE_DOC) = TRIM(f.CVE_DOC)
LEFT JOIN INVE01 i 
    ON i.CVE_ART = p.CVE_ART
WHERE TRIM(f.CVE_DOC) = :pedido
ORDER BY p.NUM_PAR
""", nativeQuery = true)
    List<Object[]> buscarPedidoConPartidas(@Param("pedido") String pedido);

    @Modifying
    @Query("UPDATE Factura f SET f.cveClpv = :cveCliente WHERE TRIM(f.cveDoc) = :cveDoc")
    int actualizarCliente(@Param("cveCliente") String cveCliente, @Param("cveDoc") String cveDoc);

    @Modifying
    @Transactional
    @Query(value = """
    UPDATE FACTP01
    SET 
        CAN_TOT = :subtotal,
        IMP_TOT4 = :iva,
        IMPORTE = :total
    WHERE TRIM(CVE_DOC) = :cveDoc
""", nativeQuery = true)
    int actualizarTotalesFactura(
            @Param("subtotal") Double subtotal,
            @Param("iva") Double iva,
            @Param("total") Double total,
            @Param("cveDoc") String cveDoc
    );

    @Query(value = """
SELECT CVE_DOC
FROM FACTP01
WHERE TRIM(CVE_DOC) = :cveDoc
""", nativeQuery = true)
    String obtenerCveDocReal(@Param("cveDoc") String cveDoc);

    @Query(value = """
SELECT CVE_ART, CANT
FROM PAR_FACTP01
WHERE TRIM(CVE_DOC) = TRIM(:cveDoc)
""", nativeQuery = true)
    List<Object[]> obtenerPartidasFactura(@Param("cveDoc") String cveDoc);
}
