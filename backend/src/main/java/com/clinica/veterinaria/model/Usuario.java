package com.clinica.veterinaria.model;

import jakarta.persistence.*;

@Entity
@Table(name = "usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    @Column(unique = true)
    private String email;
    private String rol;
    private String passwordHash;

    public Usuario() {}

    public Usuario(String nombre, String email, String rol, String passwordHash) {
        this.nombre = nombre;
        this.email = email;
        this.rol = rol;
        this.passwordHash = passwordHash;
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
    public String getRol() { return rol; }
    public String getPasswordHash() { return passwordHash; }
}
