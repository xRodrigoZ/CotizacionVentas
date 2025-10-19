package com.mx.global.project.controller;

import com.mx.global.project.dto.VendorDto;
import com.mx.global.project.service.VendorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/api/vendedor")
public class VendorController {

    private final VendorService vendorService;

    @Autowired
    public VendorController(VendorService vendorService) {
        this.vendorService = vendorService;
    }

    @PostMapping
    public ResponseEntity<VendorDto> createVendor(@RequestBody VendorDto vendorDto) {
        try {
            return vendorService.createVendor(vendorDto);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/{cveVend}")
    public ResponseEntity<VendorDto> updateVendor(@PathVariable String cveVend, @RequestBody VendorDto vendorDto) {
        try {
            return vendorService.updateVendor(cveVend, vendorDto);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{cveVend}")
    public ResponseEntity<VendorDto> getVendorByClave(@PathVariable String cveVend) {
        try {
            return vendorService.getVendorByClave(cveVend);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @GetMapping("/todos")
    public ResponseEntity<List<VendorDto>> getAllVendors() {
        try {
            return vendorService.getAllVendors();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/{cveVend}")
    public ResponseEntity<Void> deleteVendor(@PathVariable String cveVend) {
        try {
            return vendorService.deleteVendor(cveVend);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
