package com.mx.global.project.repository;

import com.mx.global.project.dto.ArticuloDto;
import com.mx.global.project.entity.Articulo;
import java.util.List;
import javax.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ArticuloRepository extends JpaRepository<Articulo, String> {

    @Query("SELECT new com.mx.global.project.dto.ArticuloDto(a.cveArt, a.descr, ((a.ultCosto * 0.16) + a.ultCosto), a.imagenMl, a.exist) "
            + "FROM Articulo a")
    List<ArticuloDto> viewProducts();

    @Modifying
    @Transactional
    @Query("""
    UPDATE Articulo a
    SET a.pendSurt = COALESCE(a.pendSurt, 0) + :pendSurt
    WHERE a.cveArt = :cveArt
""")
    int actualizarClaveArticulo(
            @Param("pendSurt") Double pendSurt,
            @Param("cveArt") String cveArt
    );
}
