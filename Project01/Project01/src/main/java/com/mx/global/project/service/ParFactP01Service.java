/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mx.global.project.service;

import com.mx.global.project.dto.ParFactP01Dto;
import java.util.List;
import org.springframework.http.ResponseEntity;

/**
 *
 * @author rodrigo
 */
public interface ParFactP01Service {

    ResponseEntity<ParFactP01Dto> createFactura(ParFactP01Dto facturadto);

    ResponseEntity<List<ParFactP01Dto>> createPartidasFactura(List<ParFactP01Dto> partidasDto);

    ResponseEntity<List<ParFactP01Dto>> getAllFacturas();

    ResponseEntity<ParFactP01Dto> getFacturaByClave(String clave);

    ResponseEntity<ParFactP01Dto> updateFactura(String clave, ParFactP01Dto facturadto);

    ResponseEntity<Void> deleteFactura(String clave);

    ResponseEntity<ParFactP01Dto> updatePartida(ParFactP01Dto partidaDto);

    ResponseEntity<List<ParFactP01Dto>> updatePartidasFactura(
            String cveDoc,
            List<ParFactP01Dto> nuevasPartidas
    );
    
        ResponseEntity<?> getPartidasByPedido(String cveDoc);
}
