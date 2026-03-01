package com.mx.global.project.repository;

import com.mx.global.project.dto.BitaDto;
import com.mx.global.project.entity.Bita01;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BitaRepository extends JpaRepository<Bita01, Integer> {

    @Query("SELECT new com.mx.global.project.dto.BitaDto(b.cveBita, b.cveClie, b.cveCampania, "
            + "b.cveActividad, b.fechaHora, b.cveUsuario, b.observaciones, b.status, b.nomUsuario) "
            + "FROM Bita01 b")
    List<BitaDto> allEntries();

    @Query("SELECT new com.mx.global.project.dto.BitaDto(b.cveBita, b.cveClie, b.cveCampania, "
            + "b.cveActividad, b.fechaHora, b.cveUsuario, b.observaciones, b.status, b.nomUsuario) "
            + "FROM Bita01 b WHERE b.cveClie = :cveClie")
    List<BitaDto> findByCveClie(@Param("cveClie") String cveClie);

    @Query("SELECT MAX(b.cveBita) FROM Bita01 b")
    Integer findMaxCveBita();

    Bita01 findDtoByCveBita(Integer cveBita);

    @Query("SELECT new com.mx.global.project.dto.BitaDto(b.cveBita, b.cveClie, b.cveCampania, "
            + "b.cveActividad, b.fechaHora, b.cveUsuario, b.observaciones, b.status, b.nomUsuario) "
            + "FROM Bita01 b WHERE b.cveUsuario = :cveUsuario AND b.status = :status")
    List<BitaDto> findByUserAndStatus(@Param("cveUsuario") Short cveUsuario, @Param("status") String status);
}
