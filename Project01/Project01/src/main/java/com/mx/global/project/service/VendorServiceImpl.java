package com.mx.global.project.service;

import com.mx.global.project.dto.VendorDto;
import com.mx.global.project.entity.Vendor;
import com.mx.global.project.mapper.VendorMapper;
import com.mx.global.project.repository.VendorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class VendorServiceImpl implements VendorService {

    private final VendorRepository vendorRepository;
    private final VendorMapper vendorMapper;

    @Autowired
    public VendorServiceImpl(VendorRepository vendorRepository, VendorMapper vendorMapper) {
        this.vendorRepository = vendorRepository;
        this.vendorMapper = vendorMapper;
    }

    @Override
    public ResponseEntity<VendorDto> createVendor(VendorDto vendorDto) {
        Vendor vendor = vendorMapper.toEntity(vendorDto);
        Vendor savedVendor = vendorRepository.save(vendor);
        VendorDto savedVendorDto = vendorMapper.toDto(savedVendor);
        return ResponseEntity.ok(savedVendorDto);
    }

    @Override
    public ResponseEntity<VendorDto> updateVendor(String cveVend, VendorDto vendorDto) {
        Vendor existingVendor = vendorRepository.findById(cveVend)
                .orElseThrow(() -> new RuntimeException("Vendedor no encontrado con clave: " + cveVend));

        existingVendor.setCveVend(vendorDto.getCveVend());
        existingVendor.setStatus(vendorDto.getStatus());
        existingVendor.setNombre(vendorDto.getNombre());
        existingVendor.setComi(vendorDto.getComi());
        existingVendor.setClasific(vendorDto.getClasific());
        existingVendor.setCorreoe(vendorDto.getCorreoe());
        existingVendor.setUuid(vendorDto.getUuid());
        existingVendor.setVersionSinc(vendorDto.getVersionSinc());

        Vendor updatedVendor = vendorRepository.save(existingVendor);
        VendorDto updatedVendorDto = vendorMapper.toDto(updatedVendor);
        return ResponseEntity.ok(updatedVendorDto);
    }

    @Override
    public ResponseEntity<VendorDto> getVendorByClave(String cveVend) {
        Vendor vendor = vendorRepository.findById(cveVend)
                .orElseThrow(() -> new RuntimeException("Vendedor no encontrado con clave: " + cveVend));
        VendorDto vendorDto = vendorMapper.toDto(vendor);
        return ResponseEntity.ok(vendorDto);
    }

    @Override
    public ResponseEntity<List<VendorDto>> getAllVendors() {
        List<Vendor> vendors = vendorRepository.findAll();
        List<VendorDto> vendorDtos = vendors.stream()
                .map(vendorMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(vendorDtos);
    }

//    @Override
//    public ResponseEntity<Void> deleteVendor(String cveVend) {
//        Vendor vendor = vendorRepository.findById(cveVend)
//                .orElseThrow(() -> new RuntimeException("Vendedor no encontrado con clave: " + cveVend));
//        vendorRepository.delete(vendor);
//        return ResponseEntity.noContent().build();
//    }

    @Override
    public ResponseEntity<String> loginVendor(String nombre, String uuid) {
        String cve_vendor = vendorRepository.findByVendor(nombre, uuid)
                .orElseThrow(() -> new RuntimeException("Vendedor no encontrado"));
        if (!cve_vendor.equals("")) {
            return ResponseEntity.ok(cve_vendor);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
