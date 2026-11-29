package com.clinica.veterinaria.dto;

import com.clinica.veterinaria.model.Cita;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDate;
import java.time.LocalTime;

public record CitaResponse(
        Long id,
        Long mascotaId,
        String mascota,
        LocalDate fecha,
        @Schema(type = "string", example = "11:00") @JsonFormat(pattern = "HH:mm") LocalTime hora,
        String motivo,
        String estado) {

    public static CitaResponse desde(Cita c) {
        return new CitaResponse(c.getId(), c.getMascota().getId(), c.getMascota().getNombre(),
                c.getFecha(), c.getHora(), c.getMotivo(), c.getEstado());
    }
}
