package com.clinica.veterinaria.dto;

import jakarta.validation.constraints.NotBlank;

public record MascotaRequest(
        @NotBlank(message = "El nombre es obligatorio") String nombre,
        @NotBlank(message = "La especie es obligatoria") String especie,
        String raza,
        @NotBlank(message = "El propietario es obligatorio") String propietario) {
}
