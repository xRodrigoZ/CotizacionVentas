package com.mx.global.project.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.mx.global.project.dto.VendorDto;
import org.springframework.http.ResponseEntity;
import java.util.List;

public interface VendorService {

    ResponseEntity<VendorDto> createVendor(VendorDto vendorDto);

    ResponseEntity<List<VendorDto>> getAllVendors();

    ResponseEntity<VendorDto> getVendorByClave(String cveVend);

    ResponseEntity<VendorDto> updateVendor(String cveVend, VendorDto vendorDto);

    ResponseEntity<Void> deleteVendor(String cveVend);
    
    ResponseEntity<String> loginVendor(String nombre, String uuid);
    
}
