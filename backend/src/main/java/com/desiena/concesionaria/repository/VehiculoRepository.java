package com.desiena.concesionaria.repository;

import com.desiena.concesionaria.entity.Vehiculo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VehiculoRepository extends JpaRepository<Vehiculo, Long> {

    Optional<Vehiculo> findBySlug(String slug);

    boolean existsByModeloId(Long modeloId);
}
