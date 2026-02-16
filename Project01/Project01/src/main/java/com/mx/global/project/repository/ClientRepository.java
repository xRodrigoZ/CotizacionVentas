package com.mx.global.project.repository;

import com.mx.global.project.dto.ClientDto;
import com.mx.global.project.entity.Client;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ClientRepository extends JpaRepository<Client, String> {
        @Query("SELECT new com.mx.global.project.dto.ClientDto(a.clave, a.nombre, a.calle,  a.numInt, a.numExt, a.cruzamientos, a.cruzamientos2"
                + ", a.colonia, a.codigo, a.localidad, a.municipio) FROM Client a")
    List<ClientDto> allCLients();

	@Query("SELECT new com.mx.global.project.dto.ClientDto(a.clave, a.nombre, a.calle, a.numInt, a.numExt, a.cruzamientos, a.cruzamientos2, " +
                "a.colonia, a.codigo, a.localidad, a.municipio) " +
                "FROM Client a WHERE a.cveVend = :cveVend")
         List<ClientDto> findByCveVend(String cveVend);

    
    
}
