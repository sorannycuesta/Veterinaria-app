package com.clinica.veterinaria.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "citas")
public class Cita {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Mascota mascota;

    private LocalDate fecha;
    private LocalTime hora;
    private String motivo;
    private String estado = "pendiente";

    public Cita() {}

    public Cita(Mascota mascota, LocalDate fecha, LocalTime hora, String motivo) {
        this.mascota = mascota;
        this.fecha = fecha;
        this.hora = hora;
        this.motivo = motivo;
    }

    public Long getId() { return id; }
    public Mascota getMascota() { return mascota; }
    public LocalDate getFecha() { return fecha; }
    public LocalTime getHora() { return hora; }
    public String getMotivo() { return motivo; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
