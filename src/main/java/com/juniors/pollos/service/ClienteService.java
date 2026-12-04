package com.juniors.pollos.service;

import com.juniors.pollos.dto.request.ClienteRequestDTO;
import com.juniors.pollos.dto.response.ClienteResponseDTO;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

public interface ClienteService {
    List<ClienteResponseDTO> listarTodos();
    ClienteResponseDTO obtenerPorId(Integer id);
    ClienteResponseDTO crear(ClienteRequestDTO request, MultipartFile imagen);
    ClienteResponseDTO actualizar(Integer id, ClienteRequestDTO request, MultipartFile imagen);
    void eliminar(Integer id);
}