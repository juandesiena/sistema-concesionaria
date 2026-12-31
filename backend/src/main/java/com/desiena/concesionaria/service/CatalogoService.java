package com.desiena.concesionaria.service;

import com.desiena.concesionaria.dto.FiltrosCatalogo;
import com.desiena.concesionaria.dto.VehiculoListadoResponse;
import com.desiena.concesionaria.entity.Vehiculo;
import com.desiena.concesionaria.enums.EstadoVenta;
import com.desiena.concesionaria.repository.FotoVehiculoRepository;
import com.desiena.concesionaria.repository.VehiculoRepository;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** Catálogo público de vehículos (HU-01 y HU-02). Sin login. */
@Service
@RequiredArgsConstructor
public class CatalogoService {

    private final VehiculoRepository vehiculoRepository;
    private final FotoVehiculoRepository fotoRepository;

    @Transactional(readOnly = true)
    public List<VehiculoListadoResponse> listar(FiltrosCatalogo f) {
        Specification<Vehiculo> spec = (root, query, cb) -> {
            List<Predicate> p = new ArrayList<>();

            // Siempre: publicados y no vendidos.
            p.add(cb.isTrue(root.get("publicado")));
            p.add(cb.notEqual(root.get("estadoVenta"), EstadoVenta.VENDIDO));

            if (texto(f.marca())) {
                var marca = root.join("modelo").join("marca");
                p.add(cb.like(cb.lower(marca.get("nombre")), "%" + f.marca().trim().toLowerCase(Locale.ROOT) + "%"));            }
            if (texto(f.modelo())) {
                var modelo = root.join("modelo");
                p.add(cb.like(cb.lower(modelo.get("nombre")), "%" + f.marca().trim().toLowerCase(Locale.ROOT) + "%"));            }
            if (f.moneda() != null) {
                p.add(cb.equal(root.get("moneda"), f.moneda()));
                if (f.precioMin() != null) {
                    p.add(cb.greaterThanOrEqualTo(root.<java.math.BigDecimal>get("precio"), f.precioMin()));
                }
                if (f.precioMax() != null) {
                    p.add(cb.lessThanOrEqualTo(root.<java.math.BigDecimal>get("precio"), f.precioMax()));
                }
            }
            if (f.anioMin() != null) {
                p.add(cb.greaterThanOrEqualTo(root.<Integer>get("anio"), f.anioMin()));
            }
            if (f.anioMax() != null) {
                p.add(cb.lessThanOrEqualTo(root.<Integer>get("anio"), f.anioMax()));
            }
            if (f.kmMax() != null) {
                p.add(cb.lessThanOrEqualTo(root.<Integer>get("kilometraje"), f.kmMax()));
            }
            return cb.and(p.toArray(new Predicate[0]));
        };

        return vehiculoRepository.findAll(spec, Sort.by(Sort.Direction.DESC, "fechaCarga"))
                .stream()
                .map(this::aRespuesta)
                .toList();
    }

    private boolean texto(String s) {
        return s != null && !s.isBlank();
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
