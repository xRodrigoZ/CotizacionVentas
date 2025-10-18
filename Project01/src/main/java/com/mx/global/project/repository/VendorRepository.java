package com.mx.global.project.repository;

import com.mx.global.project.entity.Vendor;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VendorRepository extends JpaRepository<Vendor, String> {
    Optional<Vendor> findById(String cveVend);
}
