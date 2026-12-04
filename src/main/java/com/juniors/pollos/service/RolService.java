package com.juniors.pollos.service;

import com.juniors.pollos.dto.request.RolRequestDTO;
import com.juniors.pollos.dto.response.RolResponseDTO;
import java.util.List;

public interface RolService {
    List<RolResponseDTO> listarTodos();
    RolResponseDTO crear(RolRequestDTO request);
    RolResponseDTO actualizar(Integer id, RolRequestDTO request);
    void eliminar(Integer id);
}