package com.mx.global.project.repository;

import com.mx.global.project.dto.PrecioXProd01Dto;
import com.mx.global.project.entity.PrecioXProd01;
import com.mx.global.project.entity.PrecioXProd01Id;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface PrecioXProd01Repository extends JpaRepository<PrecioXProd01, PrecioXProd01Id> {

    // Método optimizado para la vista general
    @Query("SELECT new com.mx.global.project.dto.PrecioXProd01Dto("
           + "p.id.cveArt, p.id.cvePrecio, p.precio, p.uuid, p.versionSinc, p.preciocimp) "
           + "FROM PrecioXProd01 p")
    List<PrecioXProd01Dto> viewAllPrices();

    // Método para encontrar por lista de precios (filtro parcial de llave compuesta)
    List<PrecioXProd01> findByIdCvePrecio(Integer cvePrecio);
    
    
    @Query(value = "SELECT p.CVE_ART, p.PRECIO AS PREC_ACTUALIZADO " +
                   "FROM PRECIO_X_PROD01 p " +
                   "WHERE p.CVE_PRECIO = :cvePrecio " +
                   "AND p.CVE_ART IN :listaCveArt", nativeQuery = true)
    List<Object[]> obtenerPreciosActualizados(
            @Param("cvePrecio") String cvePrecio,
            @Param("listaCveArt") List<String> listaCveArt
    );
}