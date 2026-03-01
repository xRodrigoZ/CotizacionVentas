package com.mx.global.project.repository;

import com.mx.global.project.entity.ObsDocf01;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ObsDocf01Repository extends JpaRepository<ObsDocf01, Integer> {

    Optional<String> findStrObsByCveObs(Integer cveObs);
}
