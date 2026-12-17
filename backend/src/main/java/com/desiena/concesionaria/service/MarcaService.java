package com.desiena.concesionaria.service;

import com.desiena.concesionaria.dto.MarcaRequest;
import com.desiena.concesionaria.dto.MarcaResponse;
import com.desiena.concesionaria.entity.Marca;
import com.desiena.concesionaria.exception.ConflictoException;
import com.desiena.concesionaria.exception.RecursoNoEncontradoException;
import com.desiena.concesionaria.repository.MarcaRepository;
import com.desiena.concesionaria.repository.ModeloRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MarcaService {

    private final MarcaRepository marcaRepository;
    private final ModeloRepository modeloRepository;

    @Transactional(readOnly = true)
    public List<MarcaResponse> listar() {
        return marcaRepository.findAll(Sort.by("nombre")).stream()
                .map(this::aRespuesta)
                .toList();
    }

    @Transactional
    public MarcaResponse crear(MarcaRequest request) {
        String nombre = request.nombre().trim();
        if (marcaRepository.existsByNombreIgnoreCase(nombre)) {
            throw new ConflictoException("Ya existe la marca " + nombre);
        }
        Marca marca = new Marca();
        marca.setNombre(nombre);
        return aRespuesta(marcaRepository.save(marca));
    }

    @Transactional
    public MarcaResponse actualizar(Long id, MarcaRequest request) {
        Marca marca = buscar(id);
        String nombre = request.nombre().trim();

        marcaRepository.findByNombreIgnoreCase(nombre)
                .filter(otra -> !otra.getId().equals(id))
                .ifPresent(otra -> {
                    throw new ConflictoException("Ya existe la marca " + nombre);
                });

        marca.setNombre(nombre);
        return aRespuesta(marcaRepository.save(marca));
    }

    @Transactional
    public void eliminar(Long id) {
        Marca marca = buscar(id);
        if (modeloRepository.existsByMarcaId(id)) {
            throw new ConflictoException(
                    "No se puede eliminar la marca " + marca.getNombre() + " porque tiene modelos asociados");
        }
        marcaRepository.delete(marca);
    }

    /** Usado también por ModeloService. */
    @Transactional(readOnly = true)
    public Marca buscar(Long id) {
        return marcaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe la marca con id " + id));
    }

    private MarcaResponse aRespuesta(Marca marca) {
        return new MarcaResponse(marca.getId(), marca.getNombre());
    }
}
