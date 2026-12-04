package com.juniors.pollos.service.impl;

import com.juniors.pollos.dto.request.PlatilloInsumoRequestDTO;
import com.juniors.pollos.dto.response.PlatilloInsumoResponseDTO;
import com.juniors.pollos.entity.*;
import com.juniors.pollos.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PlatilloInsumoServiceImpl {

    private final PlatilloInsumoRepository recetaRepo;
    private final PlatilloRepository platilloRepo;
    private final InsumoRepository insumoRepo;

    public List<PlatilloInsumoResponseDTO> listarPorPlatillo(Integer idPlatillo) {
        return recetaRepo.findByPlatilloIdPlatillo(idPlatillo).stream().map(this::mapToResponse).toList();
    }

    public PlatilloInsumoResponseDTO agregarInsumoAReceta(PlatilloInsumoRequestDTO req) {
        Platillo p = platilloRepo.findById(req.getIdPlatillo()).orElseThrow(() -> new RuntimeException("Platillo no encontrado"));
        Insumo i = insumoRepo.findById(req.getIdInsumo()).orElseThrow(() -> new RuntimeException("Insumo no encontrado"));

        PlatilloInsumo pi = PlatilloInsumo.builder()
                .platillo(p)
                .insumo(i)
                .cantidadRequerida(req.getCantidadRequerida())
                .build();
        return mapToResponse(recetaRepo.save(pi));
    }

    public void eliminarDeReceta(Integer id) {
        recetaRepo.deleteById(id);
    }

    private PlatilloInsumoResponseDTO mapToResponse(PlatilloInsumo pi) {
        return PlatilloInsumoResponseDTO.builder()
                .idPlatilloInsumo(pi.getIdPlatilloInsumo())
                .idPlatillo(pi.getPlatillo().getIdPlatillo())
                .nombrePlatillo(pi.getPlatillo().getNombre())
                .idInsumo(pi.getInsumo().getIdInsumo())
                .nombreInsumo(pi.getInsumo().getNombre())
                .unidadMedida(pi.getInsumo().getUnidadMedida())
                .cantidadRequerida(pi.getCantidadRequerida())
                .build();
    }
}