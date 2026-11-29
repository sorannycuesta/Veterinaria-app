package com.clinica.veterinaria.config;

import com.clinica.veterinaria.model.*;
import com.clinica.veterinaria.repository.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

// Carga datos de demostración al iniciar la aplicación
@Configuration
public class DataLoader {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    CommandLineRunner cargarDatos(UsuarioRepository usuarios, MascotaRepository mascotas,
                                  CitaRepository citas, ProductoRepository productos, PasswordEncoder encoder) {
        return args -> {
            usuarios.save(new Usuario("Administrador", "admin@vet.com", "admin", encoder.encode("admin123")));
            usuarios.save(new Usuario("Dra. Camila Restrepo", "vet@vet.com", "veterinario", encoder.encode("vet123")));

            Mascota luna = mascotas.save(new Mascota("Luna", "Perro", "Labrador", "Andrés Gómez"));
            Mascota michi = mascotas.save(new Mascota("Michi", "Gato", "Criollo", "Laura Pérez"));
            mascotas.save(new Mascota("Rocky", "Perro", "Bulldog", "Sofía Ramírez"));

            citas.save(new Cita(luna, LocalDate.of(2026, 12, 1), LocalTime.of(9, 0), "Vacunación anual"));
            citas.save(new Cita(michi, LocalDate.of(2026, 12, 1), LocalTime.of(10, 30), "Control general"));

            productos.saveAll(List.of(
                    new Producto("Vacuna antirrábica", 24, 10, LocalDate.of(2027, 6, 30)),
                    new Producto("Desparasitante oral", 6, 8, LocalDate.of(2027, 1, 15)),
                    new Producto("Antibiótico inyectable", 15, 5, LocalDate.of(2027, 3, 20))));
        };
    }
}
