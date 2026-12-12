package com.desiena.concesionaria.repository;

import com.desiena.concesionaria.entity.Consulta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ConsultaRepository extends JpaRepository<Consulta, Long> {

    List<Consulta> findAllByOrderByFechaDesc();

    long countByLeidaFalse();
}
