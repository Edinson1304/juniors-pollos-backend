package com.juniors.pollos.service;

import com.juniors.pollos.dto.request.EmpleadoRequestDTO;
import com.juniors.pollos.dto.response.EmpleadoResponseDTO;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

public interface EmpleadoService {
    List<EmpleadoResponseDTO> listarTodos();
    EmpleadoResponseDTO obtenerPorId(Integer id);
    EmpleadoResponseDTO crear(EmpleadoRequestDTO request, MultipartFile imagen);
    EmpleadoResponseDTO actualizar(Integer id, EmpleadoRequestDTO request, MultipartFile imagen);
    void eliminarLogico(Integer id);
}