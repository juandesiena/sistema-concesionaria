package com.desiena.concesionaria.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;

/**
 * Sirve las fotos desde la carpeta local bajo /api/publico/fotos/**.
 * Esa ruta ya es pública en SecurityConfig, así que el catálogo puede mostrar las imágenes sin login.
 */
@Configuration
public class FotosWebConfig implements WebMvcConfigurer {

    @Value("${app.fotos.directorio}")
    private String directorio;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String ubicacion = Path.of(directorio).toAbsolutePath().toUri().toString();
        if (!ubicacion.endsWith("/")) {
            ubicacion += "/";
        }
        registry.addResourceHandler("/api/publico/fotos/**")
                .addResourceLocations(ubicacion);
    }
}
