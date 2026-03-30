package com.mx.global.project.repository;

import com.mx.global.project.entity.FoliosF01;
import com.mx.global.project.entity.FoliosF01Id;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FoliosF01Repository extends JpaRepository<FoliosF01, FoliosF01Id> {
    Optional<FoliosF01> findByTipDocAndSerie(String tipDoc, String serie);
    List<FoliosF01> findByTipDoc(String tipDoc);
}
