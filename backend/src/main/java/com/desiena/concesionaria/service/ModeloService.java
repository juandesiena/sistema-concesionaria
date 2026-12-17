package com.desiena.concesionaria.service;

import com.desiena.concesionaria.dto.ModeloRequest;
import com.desiena.concesionaria.dto.ModeloResponse;
import com.desiena.concesionaria.entity.Marca;
import com.desiena.concesionaria.entity.Modelo;
import com.desiena.concesionaria.exception.ConflictoException;
import com.desiena.concesionaria.exception.RecursoNoEncontradoException;
import com.desiena.concesionaria.repository.ModeloRepository;
import com.desiena.concesionaria.repository.VehiculoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ModeloService {

    private final ModeloRepository modeloRepository;
    private final VehiculoRepository vehiculoRepository;
    private final MarcaService marcaService;

    @Transactional(readOnly = true)
    public List<ModeloResponse> listarPorMarca(Long marcaId) {
        marcaService.buscar(marcaId); // si la marca no existe, responde 404
        return modeloRepository.findByMarcaIdOrderByNombreAsc(marcaId).stream()
                .map(this::aRespuesta)
                .toList();
    }

    @Transactional
    public ModeloResponse crear(Long marcaId, ModeloRequest request) {
        Marca marca = marcaService.buscar(marcaId);
        String nombre = request.nombre().trim();

        if (modeloRepository.existsByMarcaIdAndNombreIgnoreCase(marcaId, nombre)) {
            throw new ConflictoException("La marca " + marca.getNombre() + " ya tiene el modelo " + nombre);
        }

        Modelo modelo = new Modelo();
        modelo.setNombre(nombre);
        modelo.setMarca(marca);
        return aRespuesta(modeloRepository.save(modelo));
    }

    @Transactional
    public ModeloResponse actualizar(Long id, ModeloRequest request) {
        Modelo modelo = buscar(id);
        Long marcaId = modelo.getMarca().getId();
        String nombre = request.nombre().trim();

        modeloRepository.findByMarcaIdAndNombreIgnoreCase(marcaId, nombre)
                .filter(otro -> !otro.getId().equals(id))
                .ifPresent(otro -> {
                    throw new ConflictoException(
                            "La marca " + modelo.getMarca().getNombre() + " ya tiene el modelo " + nombre);
                });

        modelo.setNombre(nombre);
        return aRespuesta(modeloRepository.save(modelo));
    }

    @Transactional
    public void eliminar(Long id) {
        Modelo modelo = buscar(id);
        if (vehiculoRepository.existsByModeloId(id)) {
            throw new ConflictoException(
                    "No se puede eliminar el modelo " + modelo.getNombre() + " porque tiene vehículos asociados");
        }
        modeloRepository.delete(modelo);
    }

    private Modelo buscar(Long id) {
        return modeloRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el modelo con id " + id));
    }

    private ModeloResponse aRespuesta(Modelo modelo) {
        return new ModeloResponse(
                modelo.getId(),
                modelo.getNombre(),
                modelo.getMarca().getId(),
                modelo.getMarca().getNombre());
    }
}
