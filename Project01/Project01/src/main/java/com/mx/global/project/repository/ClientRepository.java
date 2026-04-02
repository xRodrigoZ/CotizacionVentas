package com.mx.global.project.repository;

import com.mx.global.project.dto.ClientDto;
import com.mx.global.project.entity.Client;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ClientRepository extends JpaRepository<Client, String> {

    @Query("SELECT new com.mx.global.project.dto.ClientDto(a.clave, a.nombre, a.calle, a.numInt, a.numExt, a.cruzamientos, a.cruzamientos2"
            + ", a.colonia, a.codigo, a.localidad, a.municipio) FROM Client a")
    List<ClientDto> allCLients();

    @Query("SELECT new com.mx.global.project.dto.ClientDto(a.clave, a.nombre, a.calle, a.numInt, a.numExt, a.cruzamientos, a.cruzamientos2, "
            + "a.colonia, a.codigo, a.localidad, a.municipio) "
            + "FROM Client a WHERE a.cveVend = :cveVend")
    List<ClientDto> findByCveVend(@Param("cveVend") String cveVend);

    // Obtenemos solo la columna de claves que tienen un guion en la 4ta posición
    @Query("SELECT c.clave FROM Client c WHERE c.clave LIKE '___-%'")
    List<String> findClavesConFormato();

    @Query(value = "SELECT c.clave, c.nombre FROM CLIE01 c WHERE LOWER(c.nombre) LIKE LOWER('%' || :term || '%')", nativeQuery = true)
    List<Object[]> buscarCveYNombre(@Param("term") String term);
}
