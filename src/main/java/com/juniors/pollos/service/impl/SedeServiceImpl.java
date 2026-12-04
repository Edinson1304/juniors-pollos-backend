package com.juniors.pollos.service.impl;

import com.juniors.pollos.dto.request.SedeRequestDTO;
import com.juniors.pollos.dto.response.SedeResponseDTO;
import com.juniors.pollos.entity.Sede;
import com.juniors.pollos.repository.SedeRepository;
import com.juniors.pollos.service.SedeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SedeServiceImpl implements SedeService {

    private final SedeRepository repository;

    @Override
    public List<SedeResponseDTO> listarTodas() {
        return repository.findAll().stream().map(this::mapToResponse).toList();
    }

    @Override
    public SedeResponseDTO obtenerPorId(Integer id) {
        Sede sede = repository.findById(id).orElseThrow(() -> new RuntimeException("Sede no encontrada"));
        return mapToResponse(sede);
    }

    @Override
    public SedeResponseDTO crear(SedeRequestDTO request) {
        Sede nueva = Sede.builder()
                .nombre(request.getNombre())
                .direccion(request.getDireccion())
                .tiendaAbierta(request.getTiendaAbierta() != null ? request.getTiendaAbierta() : true)
                .build();
        return mapToResponse(repository.save(nueva));
    }

    @Override
    public SedeResponseDTO actualizar(Integer id, SedeRequestDTO request) {
        Sede existente = repository.findById(id).orElseThrow(() -> new RuntimeException("Sede no encontrada"));
        existente.setNombre(request.getNombre());
        existente.setDireccion(request.getDireccion());
        if (request.getTiendaAbierta() != null) existente.setTiendaAbierta(request.getTiendaAbierta());
        return mapToResponse(repository.save(existente));
    }

    @Override
    public void cambiarEstadoTienda(Integer id, Boolean abierta) {
        Sede existente = repository.findById(id).orElseThrow(() -> new RuntimeException("Sede no encontrada"));
        existente.setTiendaAbierta(abierta);
        repository.save(existente);
    }

    private SedeResponseDTO mapToResponse(Sede s) {
        return SedeResponseDTO.builder()
                .idSede(s.getIdSede())
                .nombre(s.getNombre())
                .direccion(s.getDireccion())
                .tiendaAbierta(s.getTiendaAbierta())
                .build();
    }
}