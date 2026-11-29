package com.clinica.veterinaria.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Metadatos de la documentación Swagger y esquema de seguridad Bearer (JWT)
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openAPI() {
        SecurityScheme bearer = new SecurityScheme()
                .type(SecurityScheme.Type.HTTP)
                .scheme("bearer")
                .bearerFormat("JWT");

        return new OpenAPI()
                .info(new Info()
                        .title("API Clínica Veterinaria")
                        .version("1.0.0")
                        .description("API REST para la gestión de citas, mascotas e inventario."))
                .components(new Components()
                        .addSecuritySchemes("bearerAuth", bearer));
    }
}
