package com.clinica.veterinaria.service;

import com.clinica.veterinaria.dto.LoginRequest;
import com.clinica.veterinaria.dto.LoginResponse;
import com.clinica.veterinaria.dto.UsuarioDto;
import com.clinica.veterinaria.exception.ApiException;
import com.clinica.veterinaria.model.Usuario;
import com.clinica.veterinaria.repository.UsuarioRepository;
import com.clinica.veterinaria.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UsuarioRepository usuarios;
    private final PasswordEncoder encoder;
    private final JwtService jwt;

    public AuthService(UsuarioRepository usuarios, PasswordEncoder encoder, JwtService jwt) {
        this.usuarios = usuarios;
        this.encoder = encoder;
        this.jwt = jwt;
    }

    public LoginResponse login(LoginRequest req) {
        Usuario u = usuarios.findByEmail(req.email())
                .filter(x -> encoder.matches(req.password(), x.getPasswordHash()))
                .orElseThrow(() -> new ApiException(HttpStatus.UNAUTHORIZED, "Credenciales incorrectas"));
        return new LoginResponse(jwt.generar(u), new UsuarioDto(u.getId(), u.getNombre(), u.getEmail(), u.getRol()));
    }
}
