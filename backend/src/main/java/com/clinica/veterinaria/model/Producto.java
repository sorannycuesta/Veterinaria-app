package com.clinica.veterinaria.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "productos")
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String producto;
    private int existencias;
    private int minimo;
    private LocalDate vence;

    public Producto() {}

    public Producto(String producto, int existencias, int minimo, LocalDate vence) {
        this.producto = producto;
        this.existencias = existencias;
        this.minimo = minimo;
        this.vence = vence;
    }

    public Long getId() { return id; }
    public String getProducto() { return producto; }
    public int getExistencias() { return existencias; }
    public int getMinimo() { return minimo; }
    public LocalDate getVence() { return vence; }
}
