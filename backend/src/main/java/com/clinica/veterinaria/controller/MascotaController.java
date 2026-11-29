package com.clinica.veterinaria.controller;

import com.clinica.veterinaria.dto.MascotaRequest;
import com.clinica.veterinaria.model.Mascota;
import com.clinica.veterinaria.repository.MascotaRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/mascotas")
@Tag(name = "Mascotas")
@SecurityRequirement(name = "bearerAuth")
public class MascotaController {
    private final MascotaRepository mascotas;

    public MascotaController(MascotaRepository mascotas) {
        this.mascotas = mascotas;
    }

    @Operation(summary = "Lista las mascotas")
    @GetMapping
    public List<Mascota> listar() {
        return mascotas.findAll();
    }

    @Operation(summary = "Registra una mascota")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mascota crear(@Valid @RequestBody MascotaRequest req) {
        String raza = req.raza() == null ? "" : req.raza();
        return mascotas.save(new Mascota(req.nombre(), req.especie(), raza, req.propietario()));
    }
}
