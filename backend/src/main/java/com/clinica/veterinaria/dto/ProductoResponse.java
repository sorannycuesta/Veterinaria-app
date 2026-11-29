package com.clinica.veterinaria.dto;

import com.clinica.veterinaria.model.Producto;
import java.time.LocalDate;

public record ProductoResponse(Long id, String producto, int existencias, int minimo, LocalDate vence, boolean alerta) {

    public static ProductoResponse desde(Producto p) {
        return new ProductoResponse(p.getId(), p.getProducto(), p.getExistencias(), p.getMinimo(),
                p.getVence(), p.getExistencias() < p.getMinimo());
    }
}
