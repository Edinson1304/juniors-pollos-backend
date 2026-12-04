package com.juniors.pollos.service;

import com.juniors.pollos.dto.request.SedeRequestDTO;
import com.juniors.pollos.dto.response.SedeResponseDTO;
import java.util.List;

public interface SedeService {
    List<SedeResponseDTO> listarTodas();
    SedeResponseDTO obtenerPorId(Integer id);
    SedeResponseDTO crear(SedeRequestDTO request);
    SedeResponseDTO actualizar(Integer id, SedeRequestDTO request);
    void cambiarEstadoTienda(Integer id, Boolean abierta);
}