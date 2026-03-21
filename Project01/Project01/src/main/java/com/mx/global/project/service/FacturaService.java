/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mx.global.project.service;

import com.mx.global.project.dto.FacturaDto;
import com.mx.global.project.dto.PedidoRequestDto;
import java.util.List;
import org.springframework.http.ResponseEntity;

/**
 *
 * @author rodrigo
 */
public interface FacturaService {

    ResponseEntity<FacturaDto> createFactura(FacturaDto facturadto);

    ResponseEntity<List<FacturaDto>> getAllFacturas();

    ResponseEntity<FacturaDto> getFacturaByClave(String clave);

    ResponseEntity<?> getFacturasByCveVend(String cveVend);

    ResponseEntity<List<FacturaDto>> getFacturasCurrentWeekByVend(String cveVend);

    ResponseEntity<FacturaDto> updateFactura(String clave, FacturaDto facturadto);

    ResponseEntity<Void> deleteFactura(String clave);

    // ... otros métodos ...
    ResponseEntity<?> createPedidoCompleto(PedidoRequestDto pedidoRequest);

     void eliminarPedido(String cveDoc);
    }
