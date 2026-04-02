/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mx.global.project.service;

import com.mx.global.project.dto.FacturaDto;
import com.mx.global.project.dto.PedidoRequestDto;
import com.mx.global.project.entity.Factura;
import java.util.List;
import java.util.Map;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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

    Page<Map<String, Object>> obtenerPedidos(Pageable pageable);

    List<Map<String, Object>> buscarPorPedido(String pedido);

    List<Map<String, Object>> buscarPorCliente(String nombreCliente);

    ResponseEntity<FacturaDto> actualizarPedido(String claveDoc, PedidoRequestDto pedidoRequest);

    Map<String, Object> buscarPedidoConPartidas(String pedido);

    boolean asignarClienteAFactura(String cveDoc, String cveCliente);

    void actualizarTotalesFactura(String cveDoc, Double subtotal, Double iva, Double total);

    ResponseEntity<?> actualizarPedidoCompleto(String cveDoc, PedidoRequestDto pedidoRequest);
}
