package com.mx.global.project.dto;

import jakarta.validation.constraints.*;

public record ClienteDto(
    Long id,

    @NotBlank(message = "Número de control es requerido")
    String numeroControl
) {}
