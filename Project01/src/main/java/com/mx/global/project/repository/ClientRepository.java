package com.mx.global.project.repository;

import com.mx.global.project.entity.Client;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
    Optional<Client> findById(String clave);
}
