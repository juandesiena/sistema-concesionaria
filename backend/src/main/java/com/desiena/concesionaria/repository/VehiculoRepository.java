package com.desiena.concesionaria.repository;

import com.desiena.concesionaria.entity.Vehiculo;
import com.desiena.concesionaria.enums.EstadoVenta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface VehiculoRepository extends JpaRepository<Vehiculo, Long> {

    Optional<Vehiculo> findBySlug(String slug);

    boolean existsByModeloId(Long modeloId);

    // Catálogo público: publicados y que no estén vendidos (los reservados sí aparecen).
    List<Vehiculo> findByPublicadoTrueAndEstadoVentaNotOrderByFechaCargaDesc(EstadoVenta estadoVenta);
}
