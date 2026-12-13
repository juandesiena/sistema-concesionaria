package com.desiena.concesionaria.service;

import com.desiena.concesionaria.dto.LoginRequest;
import com.desiena.concesionaria.dto.LoginResponse;
import com.desiena.concesionaria.entity.Usuario;
import com.desiena.concesionaria.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UsuarioRepository usuarioRepository;
    private final JwtService jwtService;

    public LoginResponse login(LoginRequest request) {
        String email = request.email().trim().toLowerCase();

        // Si el email o la contraseña son incorrectos, o el usuario está desactivado,
        // lanza una AuthenticationException que maneja GlobalExceptionHandler.
        authenticationManager.authenticate(
                UsernamePasswordAuthenticationToken.unauthenticated(email, request.password()));

        Usuario usuario = usuarioRepository.findByEmail(email).orElseThrow();
        String token = jwtService.generarToken(usuario);

        return new LoginResponse(
                token,
                "Bearer",
                jwtService.getExpiracionEnSegundos(),
                usuario.getId(),
                usuario.getNombre(),
                usuario.getEmail(),
                usuario.getRol());
    }
}
