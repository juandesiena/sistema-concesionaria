package com.desiena.concesionaria.repository;

import com.desiena.concesionaria.entity.FotoVehiculo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FotoVehiculoRepository extends JpaRepository<FotoVehiculo, Long> {

    List<FotoVehiculo> findByVehiculoIdOrderByOrdenAsc(Long vehiculoId);
}
