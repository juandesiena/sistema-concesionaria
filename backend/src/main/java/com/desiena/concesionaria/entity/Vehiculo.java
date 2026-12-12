package com.desiena.concesionaria.entity;

import com.desiena.concesionaria.enums.Carroceria;
import com.desiena.concesionaria.enums.Combustible;
import com.desiena.concesionaria.enums.Condicion;
import com.desiena.concesionaria.enums.EstadoVenta;
import com.desiena.concesionaria.enums.Moneda;
import com.desiena.concesionaria.enums.Transmision;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "vehiculo", indexes = {
        @Index(name = "idx_vehiculo_estado_publicado", columnList = "estado_venta, publicado"),
        @Index(name = "idx_vehiculo_anio", columnList = "anio"),
        @Index(name = "idx_vehiculo_precio", columnList = "precio")
})
@Getter
@Setter
@NoArgsConstructor
public class Vehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "modelo_id", nullable = false)
    private Modelo modelo;

    // ----- Datos del vehículo -----

    @Column(length = 100)
    private String version;

    @Column(name = "anio", nullable = false)
    private Integer anio;

    @Column(nullable = false)
    private Integer kilometraje = 0;

    @Column(length = 40)
    private String color;

    @Column(length = 60)
    private String motor;

    private Integer puertas;

    @Column(length = 3000)
    private String descripcion;

    @Column(length = 2000)
    private String equipamiento;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Condicion condicion = Condicion.USADO;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private Combustible combustible;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private Transmision transmision;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private Carroceria carroceria;

    // ----- Precio -----

    @Column(name = "precio", nullable = false, precision = 12, scale = 2)
    private BigDecimal precio;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 3)
    private Moneda moneda;

    // ----- Estado y publicación -----

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_venta", nullable = false, length = 20)
    private EstadoVenta estadoVenta = EstadoVenta.DISPONIBLE;

    // Un auto nuevo se crea oculto hasta que se publique (HU-16).
    @Column(name = "publicado", nullable = false)
    private boolean publicado = false;

    // ----- Datos para reportes -----

    @Column(name = "fecha_carga", nullable = false, updatable = false)
    private LocalDateTime fechaCarga;

    @Column(name = "fecha_venta")
    private LocalDate fechaVenta;

    @Column(name = "precio_final", precision = 12, scale = 2)
    private BigDecimal precioFinal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vendedor_id")
    private Usuario vendedor;

    // ----- URL amigable -----

    // Se genera en el servicio una vez que el vehículo tiene id (por ejemplo ford-focus-2018-12).
    @Column(unique = true, length = 150)
    private String slug;

    // ----- Fotos -----

    @OneToMany(mappedBy = "vehiculo", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("orden ASC")
    private List<FotoVehiculo> fotos = new ArrayList<>();

    public void agregarFoto(FotoVehiculo foto) {
        fotos.add(foto);
        foto.setVehiculo(this);
    }

    public void quitarFoto(FotoVehiculo foto) {
        fotos.remove(foto);
        foto.setVehiculo(null);
    }

    @PrePersist
    void alCrear() {
        if (fechaCarga == null) {
            fechaCarga = LocalDateTime.now();
        }
    }
}
