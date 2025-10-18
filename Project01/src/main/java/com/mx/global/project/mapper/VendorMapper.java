package com.mx.global.project.mapper;

import com.mx.global.project.dto.VendorDto;
import com.mx.global.project.entity.Vendor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface VendorMapper {

    @Mapping(source = "cveVend", target = "cveVend")
    VendorDto toDto(Vendor vendor);

    @Mapping(source = "cveVend", target = "cveVend")
    Vendor toEntity(VendorDto vendorDto);
}
