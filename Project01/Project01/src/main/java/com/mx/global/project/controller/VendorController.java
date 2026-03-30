package com.mx.global.project.controller;

import com.mx.global.project.dto.LoginDto;
import com.mx.global.project.dto.VendorDto;
import com.mx.global.project.security.JwtUtil;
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
    private JwtUtil jwtUtil;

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

    @PostMapping("/login")
    public ResponseEntity<?> loginVendor(@RequestBody LoginDto loginRequest) {
        try {
            String nombre = loginRequest.getNombre();
            String uuid = loginRequest.getUuid();

            ResponseEntity<String> cveVendor = vendorService.loginVendor(nombre, uuid);

            if (cveVendor != null && cveVendor.getBody() != null) {
                String cveVend = cveVendor.getBody();
                String token = jwtUtil.generarToken(cveVend);
                LoginDto response = new LoginDto(token, cveVend);
                
                // Fetch full vendor info to set additional fields like comi and nombre
                ResponseEntity<VendorDto> vendorResponse = vendorService.getVendorByClave(cveVend);
                if (vendorResponse.getStatusCode() == HttpStatus.OK && vendorResponse.getBody() != null) {
                    response.setComi(vendorResponse.getBody().getComi());
                }
                
                System.out.println("FKLASJODAIOSDIOADSJIO: " + response.getCveVendor());

                return ResponseEntity.ok(response);
            } else {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
            }

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error en el servidor: " + e.getMessage());
        }
    }

}
