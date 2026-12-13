package com.desiena.concesionaria.controller;

import com.desiena.concesionaria.dto.LoginRequest;
import com.desiena.concesionaria.dto.LoginResponse;
import com.desiena.concesionaria.dto.UsuarioActualResponse;
import com.desiena.concesionaria.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }

    /** Devuelve los datos del usuario del token. Sirve para comprobar que el token funciona. */
    @GetMapping("/me")
    public UsuarioActualResponse me(@AuthenticationPrincipal Jwt jwt) {
        return new UsuarioActualResponse(
                jwt.getSubject(),
                jwt.getClaimAsString("nombre"),
                jwt.getClaimAsString("rol"));
    }
}
