package com.clinica.veterinaria.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
        @Schema(example = "admin@vet.com") @NotBlank(message = "El correo es obligatorio") String email,
        @Schema(example = "admin123") @NotBlank(message = "La contraseña es obligatoria") String password) {
}
