package com.desiena.concesionaria.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// Tabla con una sola fila: los datos de la sección "Quiénes somos".
@Entity
@Table(name = "info_concesionaria")
@Getter
@Setter
@NoArgsConstructor
public class InfoConcesionaria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 5000)
    private String historia;

    @Column(length = 200)
    private String direccion;

    @Column(length = 30)
    private String telefono;

    @Column(length = 30)
    private String whatsapp;

    @Column(length = 150)
    private String email;

    @Column(length = 500)
    private String horarios;

    @Column(length = 200)
    private String instagram;

    // Dirección del mapa embebido de Google Maps.
    @Column(name = "mapa_embed_url", length = 1000)
    private String mapaEmbedUrl;
}
