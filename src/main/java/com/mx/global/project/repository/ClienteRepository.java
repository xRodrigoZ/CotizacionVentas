package com.mx.global.project.repository;

import com.mx.global.project.entity.Cliente;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    
    Optional<Cliente> findByNumeroControl(String numero);
}
