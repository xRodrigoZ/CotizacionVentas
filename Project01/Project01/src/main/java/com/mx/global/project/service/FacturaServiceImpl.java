package com.mx.global.project.service;

import com.mx.global.project.dto.FacturaDto;
import com.mx.global.project.entity.Factura;
import com.mx.global.project.mapper.FacturaMapper;
import com.mx.global.project.repository.FacturaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import javax.transaction.Transactional;

@Service
@Transactional
public class FacturaServiceImpl implements FacturaService {

    private final FacturaRepository facturaRepository;
    private final FacturaMapper facturaMapper;

    public FacturaServiceImpl(FacturaRepository facturaRepository, FacturaMapper facturaMapper) {
        this.facturaRepository = facturaRepository;
        this.facturaMapper = facturaMapper;
    }

    @Override
    public ResponseEntity<FacturaDto> createFactura(FacturaDto facturaDto) {
        Factura factura = facturaMapper.toEntity(facturaDto);
        Factura savedFactura = facturaRepository.save(factura);
        FacturaDto savedFacturaDto = facturaMapper.toDto(savedFactura);
        return ResponseEntity.ok(savedFacturaDto);
    }

    @Override
    public ResponseEntity<List<FacturaDto>> getAllFacturas() {
        List<Factura> facturas = facturaRepository.findAll();
        List<FacturaDto> facturaDtos = facturas.stream()
                .map(facturaMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(facturaDtos);
    }

    @Override
    public ResponseEntity<FacturaDto> getFacturaByClave(String clave) {
        Optional<Factura> factura = facturaRepository.findById(clave);
        return factura.map(value -> ResponseEntity.ok(facturaMapper.toDto(value)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<FacturaDto> updateFactura(String clave, FacturaDto facturaDto) {
        if (!facturaRepository.existsById(clave)) {
            return ResponseEntity.notFound().build();
        }
        Factura factura = facturaMapper.toEntity(facturaDto);
        factura.setCveDoc(clave);
        Factura updatedFactura = facturaRepository.save(factura);
        FacturaDto updatedFacturaDto = facturaMapper.toDto(updatedFactura);
        return ResponseEntity.ok(updatedFacturaDto);
    }

    @Override
    public ResponseEntity<Void> deleteFactura(String clave) {
        if (!facturaRepository.existsById(clave)) {
            return ResponseEntity.notFound().build();
        }
        facturaRepository.deleteById(clave);
        return ResponseEntity.noContent().build();
    }
}
