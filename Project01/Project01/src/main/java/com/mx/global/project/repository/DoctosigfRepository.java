package com.mx.global.project.repository;

import com.mx.global.project.entity.Doctosigf;
import com.mx.global.project.entity.DoctosigfId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DoctosigfRepository extends JpaRepository<Doctosigf, DoctosigfId> {
    // Los métodos básicos de guardado ya vienen incluidos.
}