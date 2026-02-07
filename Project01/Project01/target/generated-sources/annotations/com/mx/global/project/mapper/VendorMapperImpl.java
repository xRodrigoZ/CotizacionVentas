package com.mx.global.project.mapper;

import com.mx.global.project.dto.VendorDto;
import com.mx.global.project.entity.Vendor;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-07T15:01:39-0600",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.12 (Oracle Corporation)"
)
@Component
public class VendorMapperImpl implements VendorMapper {

    @Override
    public VendorDto toDto(Vendor vendor) {
        if ( vendor == null ) {
            return null;
        }

        VendorDto vendorDto = new VendorDto();

        vendorDto.setCveVend( vendor.getCveVend() );
        vendorDto.setStatus( vendor.getStatus() );
        vendorDto.setNombre( vendor.getNombre() );
        vendorDto.setComi( vendor.getComi() );
        vendorDto.setClasific( vendor.getClasific() );
        vendorDto.setCorreoe( vendor.getCorreoe() );
        vendorDto.setUuid( vendor.getUuid() );
        vendorDto.setVersionSinc( vendor.getVersionSinc() );

        return vendorDto;
    }

    @Override
    public Vendor toEntity(VendorDto vendorDto) {
        if ( vendorDto == null ) {
            return null;
        }

        Vendor.VendorBuilder vendor = Vendor.builder();

        vendor.cveVend( vendorDto.getCveVend() );
        vendor.status( vendorDto.getStatus() );
        vendor.nombre( vendorDto.getNombre() );
        vendor.comi( vendorDto.getComi() );
        vendor.clasific( vendorDto.getClasific() );
        vendor.correoe( vendorDto.getCorreoe() );
        vendor.uuid( vendorDto.getUuid() );
        vendor.versionSinc( vendorDto.getVersionSinc() );

        return vendor.build();
    }
}
