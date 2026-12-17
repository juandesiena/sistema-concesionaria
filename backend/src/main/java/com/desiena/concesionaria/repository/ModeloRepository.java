package com.desiena.concesionaria.repository;

import com.desiena.concesionaria.entity.Modelo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ModeloRepository extends JpaRepository<Modelo, Long> {

    List<Modelo> findByMarcaIdOrderByNombreAsc(Long marcaId);

    Optional<Modelo> findByMarcaIdAndNombreIgnoreCase(Long marcaId, String nombre);

    boolean existsByMarcaIdAndNombreIgnoreCase(Long marcaId, String nombre);

    boolean existsByMarcaId(Long marcaId);
}
