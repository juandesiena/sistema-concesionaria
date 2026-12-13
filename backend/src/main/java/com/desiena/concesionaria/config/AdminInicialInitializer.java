package com.desiena.concesionaria.config;

import com.desiena.concesionaria.entity.Usuario;
import com.desiena.concesionaria.enums.Rol;
import com.desiena.concesionaria.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Crea el primer usuario administrador al arrancar, solo si todavía no hay ningún usuario.
 * El email y la contraseña vienen de las variables de entorno ADMIN_EMAIL y ADMIN_PASSWORD.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class AdminInicialInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.email:}")
    private String adminEmail;

    @Value("${app.admin.password:}")
    private String adminPassword;

    @Override
    public void run(String... args) {
        if (usuarioRepository.count() > 0) {
            return;
        }
        if (adminEmail.isBlank() || adminPassword.length() < 8) {
            log.warn("No hay usuarios y no se creó el administrador inicial: definí ADMIN_EMAIL y "
                    + "ADMIN_PASSWORD (mínimo 8 caracteres) y volvé a arrancar.");
            return;
        }

        Usuario admin = new Usuario();
        admin.setNombre("Administrador");
        admin.setEmail(adminEmail.trim().toLowerCase());
        admin.setPasswordHash(passwordEncoder.encode(adminPassword));
        admin.setRol(Rol.ADMIN);
        admin.setActivo(true);
        usuarioRepository.save(admin);

        log.info("Usuario administrador inicial creado: {}", admin.getEmail());
    }
}
