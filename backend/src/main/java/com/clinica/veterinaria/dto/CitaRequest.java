package com.clinica.veterinaria.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalTime;

public record CitaRequest(
        @Schema(example = "1") @NotNull(message = "La mascota es obligatoria") Long mascotaId,
        @Schema(example = "2026-12-05") @NotNull(message = "La fecha es obligatoria") LocalDate fecha,
        @Schema(example = "11:00", type = "string") @JsonFormat(pattern = "HH:mm")
        @NotNull(message = "La hora es obligatoria") LocalTime hora,
        @Schema(example = "Control general") @NotBlank(message = "El motivo es obligatorio") String motivo) {
}
