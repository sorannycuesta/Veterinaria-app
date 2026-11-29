package com.clinica.veterinaria.controller;

import com.clinica.veterinaria.dto.ProductoResponse;
import com.clinica.veterinaria.repository.ProductoRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventario")
@Tag(name = "Inventario")
@SecurityRequirement(name = "bearerAuth")
public class InventarioController {
    private final ProductoRepository productos;

    public InventarioController(ProductoRepository productos) {
        this.productos = productos;
    }

    @Operation(summary = "Lista el inventario e indica los productos con existencias bajas")
    @GetMapping
    public List<ProductoResponse> listar() {
        return productos.findAll().stream().map(ProductoResponse::desde).toList();
    }
}
