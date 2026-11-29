package com.clinica.veterinaria.repository;

import com.clinica.veterinaria.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
