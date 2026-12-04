package com.juniors.pollos.service;

import com.juniors.pollos.dto.request.CategoriaRequestDTO;
import com.juniors.pollos.dto.response.CategoriaResponseDTO;
import java.util.List;

public interface CategoriaService {
    List<CategoriaResponseDTO> listarTodas();
    List<CategoriaResponseDTO> listarActivas();
    CategoriaResponseDTO obtenerPorId(Integer id);
    CategoriaResponseDTO crear(CategoriaRequestDTO request);
    CategoriaResponseDTO actualizar(Integer id, CategoriaRequestDTO request);
    void eliminarLogico(Integer id);
}