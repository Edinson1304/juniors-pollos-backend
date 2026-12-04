package com.juniors.pollos.service.impl;

import com.juniors.pollos.dto.request.InsumoRequestDTO;
import com.juniors.pollos.dto.response.InsumoResponseDTO;
import com.juniors.pollos.entity.Insumo;
import com.juniors.pollos.repository.InsumoRepository;
import com.juniors.pollos.util.ImageUploadUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InsumoServiceImpl {

    private final InsumoRepository repository;
    private final ImageUploadUtil imageUploadUtil;

    public List<InsumoResponseDTO> listarTodos() {
        return repository.findAll().stream().map(this::mapToResponse).toList();
    }

    public InsumoResponseDTO crear(InsumoRequestDTO req, MultipartFile imagen) {
        String url = imageUploadUtil.guardarImagen(imagen, "insumos");
        Insumo nuevo = Insumo.builder()
                .nombre(req.getNombre())
                .unidadMedida(req.getUnidadMedida())
                .imagenUrl(url)
                .build();
        return mapToResponse(repository.save(nuevo));
    }

    public InsumoResponseDTO actualizar(Integer id, InsumoRequestDTO req, MultipartFile imagen) {
        Insumo ex = repository.findById(id).orElseThrow(() -> new RuntimeException("Insumo no encontrado"));
        ex.setNombre(req.getNombre());
        ex.setUnidadMedida(req.getUnidadMedida());
        if (imagen != null && !imagen.isEmpty()) {
            ex.setImagenUrl(imageUploadUtil.guardarImagen(imagen, "insumos"));
        }
        return mapToResponse(repository.save(ex));
    }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }

    private InsumoResponseDTO mapToResponse(Insumo i) {
        return InsumoResponseDTO.builder()
                .idInsumo(i.getIdInsumo())
                .nombre(i.getNombre())
                .unidadMedida(i.getUnidadMedida())
                .imagenUrl(i.getImagenUrl())
                .build();
    }
}