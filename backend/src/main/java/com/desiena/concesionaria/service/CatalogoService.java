package com.desiena.concesionaria.service;

import com.desiena.concesionaria.dto.VehiculoListadoResponse;
import com.desiena.concesionaria.entity.Vehiculo;
import com.desiena.concesionaria.enums.EstadoVenta;
import com.desiena.concesionaria.repository.FotoVehiculoRepository;
import com.desiena.concesionaria.repository.VehiculoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** Catálogo público de vehículos (HU-01). Sin login. */
@Service
@RequiredArgsConstructor
public class CatalogoService {

    private final VehiculoRepository vehiculoRepository;
    private final FotoVehiculoRepository fotoRepository;

    @Transactional(readOnly = true)
    public List<VehiculoListadoResponse> listarPublicados() {
        return vehiculoRepository
                .findByPublicadoTrueAndEstadoVentaNotOrderByFechaCargaDesc(EstadoVenta.VENDIDO)
                .stream()
                .map(this::aRespuesta)
                .toList();
    }

    private VehiculoListadoResponse aRespuesta(Vehiculo v) {
        String foto = fotoRepository.findFirstByVehiculoIdAndPrincipalTrue(v.getId())
                .map(f -> f.getUrl())
                .orElse(null);
        return new VehiculoListadoResponse(
                v.getId(),
                v.getSlug(),
                v.getModelo().getMarca().getNombre(),
                v.getModelo().getNombre(),
                v.getVersion(),
                v.getAnio(),
                v.getKilometraje(),
                v.getPrecio(),
                v.getMoneda(),
                v.getEstadoVenta(),
                foto);
    }
}
