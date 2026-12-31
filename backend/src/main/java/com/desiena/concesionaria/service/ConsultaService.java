package com.desiena.concesionaria.service;

import com.desiena.concesionaria.dto.ConsultaRequest;
import com.desiena.concesionaria.dto.ConsultaResponse;
import com.desiena.concesionaria.entity.Consulta;
import com.desiena.concesionaria.entity.Vehiculo;
import com.desiena.concesionaria.enums.EstadoVenta;
import com.desiena.concesionaria.exception.RecursoNoEncontradoException;
import com.desiena.concesionaria.repository.ConsultaRepository;
import com.desiena.concesionaria.repository.VehiculoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

/** Consulta de un visitante por un vehículo (HU-05). Sin login. */
@Service
@RequiredArgsConstructor
public class ConsultaService {

    private final ConsultaRepository consultaRepository;
    private final VehiculoRepository vehiculoRepository;

    @Transactional
    public ConsultaResponse enviar(ConsultaRequest request) {
        // Solo se puede consultar por un vehículo visible en el catálogo.
        Vehiculo vehiculo = vehiculoRepository.findById(request.vehiculoId())
                .filter(Vehiculo::isPublicado)
                .filter(v -> v.getEstadoVenta() != EstadoVenta.VENDIDO)
                .orElseThrow(() -> new RecursoNoEncontradoException("No se encontró el vehículo"));

        String telefono = limpiar(request.telefono());
        String email = limpiar(request.email());
        if (telefono == null && email == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Dejá un teléfono o un email para que el concesionario pueda responderte");
        }

        Consulta consulta = new Consulta();
        consulta.setVehiculo(vehiculo);
        consulta.setNombre(request.nombre().trim());
        consulta.setTelefono(telefono);
        consulta.setEmail(email != null ? email.toLowerCase() : null);
        consulta.setMensaje(request.mensaje().trim());
        consulta.setAceptoPrivacidad(Boolean.TRUE.equals(request.aceptoPrivacidad()));
        consulta.setLeida(false);

        Consulta guardada = consultaRepository.save(consulta);
        return new ConsultaResponse(guardada.getId(),
                "Gracias, recibimos tu consulta. Te contactamos a la brevedad.",
                guardada.getFecha());
    }

    private String limpiar(String texto) {
        if (texto == null) {
            return null;
        }
        String t = texto.trim();
        return t.isEmpty() ? null : t;
    }
}
