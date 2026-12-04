package com.juniors.pollos.service.impl;

import com.juniors.pollos.dto.request.RolRequestDTO;
import com.juniors.pollos.dto.response.RolResponseDTO;
import com.juniors.pollos.entity.Rol;
import com.juniors.pollos.repository.RolRepository;
import com.juniors.pollos.service.RolService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RolServiceImpl implements RolService {

    private final RolRepository repository;

    @Override
    public List<RolResponseDTO> listarTodos() {
        return repository.findAll().stream()
                .map(r -> RolResponseDTO.builder().idRol(r.getIdRol()).nombreRol(r.getNombreRol()).build())
                .toList();
    }

    @Override
    public RolResponseDTO crear(RolRequestDTO request) {
        Rol guardado = repository.save(Rol.builder().nombreRol(request.getNombreRol().toUpperCase()).build());
        return RolResponseDTO.builder().idRol(guardado.getIdRol()).nombreRol(guardado.getNombreRol()).build();
    }

    @Override
    public RolResponseDTO actualizar(Integer id, RolRequestDTO request) {
        Rol existente = repository.findById(id).orElseThrow(() -> new RuntimeException("Rol no encontrado"));
        existente.setNombreRol(request.getNombreRol().toUpperCase());
        Rol guardado = repository.save(existente);
        return RolResponseDTO.builder().idRol(guardado.getIdRol()).nombreRol(guardado.getNombreRol()).build();
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}