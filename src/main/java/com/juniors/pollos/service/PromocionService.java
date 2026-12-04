package com.juniors.pollos.service;

import com.juniors.pollos.dto.request.PromocionRequestDTO;
import com.juniors.pollos.dto.response.PromocionResponseDTO;
import java.util.List;

public interface PromocionService {
    List<PromocionResponseDTO> listarTodas();
    List<PromocionResponseDTO> listarVigentes();
    PromocionResponseDTO obtenerPorId(Integer id);
    PromocionResponseDTO crear(PromocionRequestDTO request);
    PromocionResponseDTO actualizar(Integer id, PromocionRequestDTO request);
    void eliminar(Integer id);
}