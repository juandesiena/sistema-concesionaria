package com.desiena.concesionaria.repository;

import com.desiena.concesionaria.entity.Vehiculo;
import com.desiena.concesionaria.enums.EstadoVenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.Optional;

public interface VehiculoRepository extends JpaRepository<Vehiculo, Long>, JpaSpecificationExecutor<Vehiculo> {

    Optional<Vehiculo> findBySlug(String slug);

    boolean existsByModeloId(Long modeloId);

    List<Vehiculo> findByPublicadoTrueAndEstadoVentaNotOrderByFechaCargaDesc(EstadoVenta estadoVenta);
}
