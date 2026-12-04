package com.juniors.pollos.service;

import com.juniors.pollos.dto.request.PlatilloRequestDTO;
import com.juniors.pollos.dto.response.PlatilloResponseDTO;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

public interface PlatilloService {
    List<PlatilloResponseDTO> listarTodos();
    List<PlatilloResponseDTO> listarDisponibles();
    List<PlatilloResponseDTO> listarPorCategoria(Integer idCategoria);
    PlatilloResponseDTO crear(PlatilloRequestDTO request, MultipartFile imagen);
    PlatilloResponseDTO actualizar(Integer id, PlatilloRequestDTO request, MultipartFile imagen);
    void cambiarDisponibilidad(Integer id, Boolean disponible);
}