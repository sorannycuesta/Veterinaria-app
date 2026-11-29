package com.clinica.veterinaria.controller;

import com.clinica.veterinaria.dto.CitaRequest;
import com.clinica.veterinaria.dto.CitaResponse;
import com.clinica.veterinaria.dto.EstadoRequest;
import com.clinica.veterinaria.service.CitaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/citas")
@Tag(name = "Citas")
@SecurityRequirement(name = "bearerAuth")
public class CitaController {
    private final CitaService service;

    public CitaController(CitaService service) {
        this.service = service;
    }

    @Operation(summary = "Lista las citas")
    @GetMapping
    public List<CitaResponse> listar() {
        return service.listar();
    }

    @Operation(summary = "Agenda una cita (400 datos incompletos, 404 mascota inexistente, 409 horario ocupado)")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CitaResponse agendar(@Valid @RequestBody CitaRequest req) {
        return service.agendar(req);
    }

    @Operation(summary = "Cambia el estado de una cita")
    @PatchMapping("/{id}")
    public CitaResponse cambiarEstado(@PathVariable Long id, @Valid @RequestBody EstadoRequest req) {
        return service.cambiarEstado(id, req.estado());
    }

    @Operation(summary = "Elimina una cita")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
