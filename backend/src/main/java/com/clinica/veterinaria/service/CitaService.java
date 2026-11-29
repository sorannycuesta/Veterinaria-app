package com.clinica.veterinaria.service;

import com.clinica.veterinaria.dto.CitaRequest;
import com.clinica.veterinaria.dto.CitaResponse;
import com.clinica.veterinaria.exception.ApiException;
import com.clinica.veterinaria.model.Cita;
import com.clinica.veterinaria.model.Mascota;
import com.clinica.veterinaria.repository.CitaRepository;
import com.clinica.veterinaria.repository.MascotaRepository;
import java.util.List;
import java.util.Set;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class CitaService {
    private static final Set<String> ESTADOS = Set.of("pendiente", "atendida", "cancelada");

    private final CitaRepository citas;
    private final MascotaRepository mascotas;

    public CitaService(CitaRepository citas, MascotaRepository mascotas) {
        this.citas = citas;
        this.mascotas = mascotas;
    }

    public List<CitaResponse> listar() {
        return citas.findAll().stream().map(CitaResponse::desde).toList();
    }

    public CitaResponse agendar(CitaRequest req) {
        Mascota mascota = mascotas.findById(req.mascotaId())
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "La mascota no existe"));
        if (citas.existsByFechaAndHoraAndEstadoNot(req.fecha(), req.hora(), "cancelada")) {
            throw new ApiException(HttpStatus.CONFLICT, "Ya existe una cita en ese horario");
        }
        Cita nueva = citas.save(new Cita(mascota, req.fecha(), req.hora(), req.motivo()));
        return CitaResponse.desde(nueva);
    }

    public CitaResponse cambiarEstado(Long id, String estado) {
        if (!ESTADOS.contains(estado)) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "estado debe ser: pendiente, atendida, cancelada");
        }
        Cita cita = citas.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Cita no encontrada"));
        cita.setEstado(estado);
        return CitaResponse.desde(citas.save(cita));
    }

    public void eliminar(Long id) {
        if (!citas.existsById(id)) {
            throw new ApiException(HttpStatus.NOT_FOUND, "Cita no encontrada");
        }
        citas.deleteById(id);
    }
}
