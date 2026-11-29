package com.clinica.veterinaria.security;

import com.clinica.veterinaria.exception.ApiException;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

// Exige el encabezado  Authorization: Bearer <token>  en las rutas protegidas
@Component
public class JwtInterceptor implements HandlerInterceptor {
    private final JwtService jwtService;

    public JwtInterceptor(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true; // peticiones previas (preflight) de CORS
        }
        String encabezado = request.getHeader("Authorization");
        if (encabezado == null || !encabezado.startsWith("Bearer ")) {
            throw new ApiException(HttpStatus.UNAUTHORIZED, "Token requerido");
        }
        try {
            Claims claims = jwtService.validar(encabezado.substring(7));
            request.setAttribute("usuarioId", claims.getSubject());
            request.setAttribute("rol", claims.get("rol"));
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            throw new ApiException(HttpStatus.UNAUTHORIZED, "Token inválido o vencido");
        }
    }
}
