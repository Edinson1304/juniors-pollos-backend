package com.juniors.pollos.service.impl;

import com.juniors.pollos.dto.request.ZonaDeliveryRequestDTO;
import com.juniors.pollos.dto.response.ZonaDeliveryResponseDTO;
import com.juniors.pollos.entity.ZonaDelivery;
import com.juniors.pollos.repository.ZonaDeliveryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ZonaDeliveryServiceImpl {
    private final ZonaDeliveryRepository repo;

    public List<ZonaDeliveryResponseDTO> listarTodas() {
        return repo.findAll().stream().map(this::map).toList();
    }

    public List<ZonaDeliveryResponseDTO> listarActivas() {
        return repo.findByActivaTrue().stream().map(this::map).toList();
    }

    public ZonaDeliveryResponseDTO crear(ZonaDeliveryRequestDTO req) {
        ZonaDelivery z = ZonaDelivery.builder()
                .nombreZona(req.getNombreZona()).costoEnvio(req.getCostoEnvio())
                .activa(req.getActiva() != null ? req.getActiva() : true).build();
        return map(repo.save(z));
    }

    public ZonaDeliveryResponseDTO actualizar(Integer id, ZonaDeliveryRequestDTO req) {
        ZonaDelivery z = repo.findById(id).orElseThrow(() -> new RuntimeException("Zona no encontrada"));
        z.setNombreZona(req.getNombreZona());
        z.setCostoEnvio(req.getCostoEnvio());
        if (req.getActiva() != null) z.setActiva(req.getActiva());
        return map(repo.save(z));
    }

    public void eliminar(Integer id) {
        ZonaDelivery z = repo.findById(id).orElseThrow(() -> new RuntimeException("Zona no encontrada"));
        z.setActiva(false);
        repo.save(z);
    }

    private ZonaDeliveryResponseDTO map(ZonaDelivery z) {
        return ZonaDeliveryResponseDTO.builder()
                .idZona(z.getIdZona()).nombreZona(z.getNombreZona())
                .costoEnvio(z.getCostoEnvio()).activa(z.getActiva()).build();
    }
}