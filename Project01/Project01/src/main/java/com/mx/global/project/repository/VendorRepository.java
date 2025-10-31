package com.mx.global.project.repository;

import com.mx.global.project.entity.Vendor;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface VendorRepository extends JpaRepository<Vendor, String> {
    Optional<Vendor> findByCveVend(String cveVend);
    
    @Query(value = "SELECT v.CVE_VEND FROM VEND01 v WHERE v.NOMBRE = :nombre "
            + "AND LEFT(v.UUID, 8)  = :uuid ", 
            nativeQuery = true )
    Optional<String> findByVendor(String nombre, String uuid);
    
}
