package com.clinica.veterinaria.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

public record EstadoRequest(
        @Schema(allowableValues = {"pendiente", "atendida", "cancelada"}, example = "atendida")
        @NotBlank(message = "El estado es obligatorio") String estado) {
}
