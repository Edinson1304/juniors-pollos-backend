package com.juniors.pollos.service.impl;

import com.juniors.pollos.dto.request.CategoriaRequestDTO;
import com.juniors.pollos.dto.response.CategoriaResponseDTO;
import com.juniors.pollos.entity.CategoriaPlatillo;
import com.juniors.pollos.repository.CategoriaPlatilloRepository;
import com.juniors.pollos.service.CategoriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaPlatilloRepository repository;

    @Override
    public List<CategoriaResponseDTO> listarTodas() {
        return repository.findAll().stream().map(this::mapToResponse).toList();
    }

    @Override
    public List<CategoriaResponseDTO> listarActivas() {
        return repository.findByActivoTrue().stream().map(this::mapToResponse).toList();
    }

    @Override
    public CategoriaResponseDTO obtenerPorId(Integer id) {
        CategoriaPlatillo categoria = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada con ID: " + id));
        return mapToResponse(categoria);
    }

    @Override
    public CategoriaResponseDTO crear(CategoriaRequestDTO request) {
        CategoriaPlatillo nueva = CategoriaPlatillo.builder()
                .nombreCategoria(request.getNombreCategoria())
                .activo(request.getActivo() != null ? request.getActivo() : true)
                .build();
        return mapToResponse(repository.save(nueva));
    }

    @Override
    public CategoriaResponseDTO actualizar(Integer id, CategoriaRequestDTO request) {
        CategoriaPlatillo existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada con ID: " + id));
        existente.setNombreCategoria(request.getNombreCategoria());
        if (request.getActivo() != null) {
            existente.setActivo(request.getActivo());
        }
        return mapToResponse(repository.save(existente));
    }

    @Override
    public void eliminarLogico(Integer id) {
        CategoriaPlatillo existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada con ID: " + id));
        existente.setActivo(false);
        repository.save(existente);
    }

    private CategoriaResponseDTO mapToResponse(CategoriaPlatillo entity) {
        return CategoriaResponseDTO.builder()
                .idCategoria(entity.getIdCategoria())
                .nombreCategoria(entity.getNombreCategoria())
                .activo(entity.getActivo())
                .build();
    }
}