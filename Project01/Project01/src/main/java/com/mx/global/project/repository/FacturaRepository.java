/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mx.global.project.repository;

import com.mx.global.project.entity.Factura;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.time.LocalDateTime;

/**
 *
 * @author rodrigo
 */
public interface FacturaRepository extends JpaRepository<Factura, String>{

	List<Factura> findByCveVend(String cveVend);


        List<Factura> findByCveVendAndFechaElabBetween(
                String cveVend,
                LocalDateTime start,
                LocalDateTime end
        );

    
}
