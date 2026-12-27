package com.desiena.concesionaria.repository;

import com.desiena.concesionaria.entity.FotoVehiculo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FotoVehiculoRepository extends JpaRepository<FotoVehiculo, Long> {

    List<FotoVehiculo> findByVehiculoIdOrderByOrdenAsc(Long vehiculoId);

    Optional<FotoVehiculo> findByIdAndVehiculoId(Long id, Long vehiculoId);

    long countByVehiculoId(Long vehiculoId);

    Optional<FotoVehiculo> findFirstByVehiculoIdAndPrincipalTrue(Long vehiculoId);
}
