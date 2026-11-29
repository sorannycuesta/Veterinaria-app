package com.clinica.veterinaria.repository;

import com.clinica.veterinaria.model.Cita;
import java.time.LocalDate;
import java.time.LocalTime;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CitaRepository extends JpaRepository<Cita, Long> {
    // Consulta derivada del nombre del método: evita citas en el mismo horario
    boolean existsByFechaAndHoraAndEstadoNot(LocalDate fecha, LocalTime hora, String estado);
}
