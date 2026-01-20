package com.mx.global.project.repository;

import com.mx.global.project.dto.ArticuloDto;
import com.mx.global.project.entity.Articulo;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ArticuloRepository extends JpaRepository<Articulo, String> {

    @Query("SELECT new com.mx.global.project.dto.ArticuloDto(a.cveArt, a.descr, ((a.ultCosto * 0.16) + a.ultCosto), a.imagenMl, a.exist) "
            + "FROM Articulo a")
    List<ArticuloDto> viewProducts();
}
