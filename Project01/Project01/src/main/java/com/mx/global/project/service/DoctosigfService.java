package com.mx.global.project.service;

import com.mx.global.project.dto.DoctosigfDto;
import java.util.List;

public interface DoctosigfService {
    List<DoctosigfDto> createEnlacesBatch(List<DoctosigfDto> dtos);
}