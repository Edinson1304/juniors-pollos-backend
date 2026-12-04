package com.juniors.pollos.service.impl;

import com.juniors.pollos.dto.request.PlatilloRequestDTO;
import com.juniors.pollos.dto.response.PlatilloResponseDTO;
import com.juniors.pollos.entity.*;
import com.juniors.pollos.repository.*;
import com.juniors.pollos.service.PlatilloService;
import com.juniors.pollos.util.ImageUploadUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PlatilloServiceImpl implements PlatilloService {

    private final PlatilloRepository platilloRepo;
    private final CategoriaPlatilloRepository categoriaRepo;
    private final PromocionRepository promocionRepo;
    private final ImageUploadUtil imageUploadUtil;

    @Override
    public List<PlatilloResponseDTO> listarTodos() {
        return platilloRepo.findAll().stream().map(this::mapToResponse).toList();
    }

    @Override
    public List<PlatilloResponseDTO> listarDisponibles() {
        return platilloRepo.findByDisponibilidadTrue().stream().map(this::mapToResponse).toList();
    }

    @Override
    public List<PlatilloResponseDTO> listarPorCategoria(Integer idCategoria) {
        return platilloRepo.findByCategoriaIdCategoriaAndDisponibilidadTrue(idCategoria)
                .stream().map(this::mapToResponse).toList();
    }

    @Override
    public PlatilloResponseDTO crear(PlatilloRequestDTO request, MultipartFile imagen) {
        CategoriaPlatillo categoria = categoriaRepo.findById(request.getIdCategoria())
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));

        Promocion promocion = null;
        if (request.getIdPromocion() != null) {
            promocion = promocionRepo.findById(request.getIdPromocion())
                    .orElseThrow(() -> new RuntimeException("Promoción no encontrada"));
        }

        String urlImagen = imageUploadUtil.guardarImagen(imagen, "platillos");

        Platillo nuevo = Platillo.builder()
                .nombre(request.getNombre())
                .descripcion(request.getDescripcion())
                .precio(request.getPrecio())
                .imagenUrl(urlImagen)
                .disponibilidad(request.getDisponibilidad() != null ? request.getDisponibilidad() : true)
                .categoria(categoria)
                .promocion(promocion)
                .build();

        return mapToResponse(platilloRepo.save(nuevo));
    }

    @Override
    public PlatilloResponseDTO actualizar(Integer id, PlatilloRequestDTO request, MultipartFile imagen) {
        Platillo existente = platilloRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Platillo no encontrado"));

        CategoriaPlatillo categoria = categoriaRepo.findById(request.getIdCategoria())
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));

        Promocion promocion = (request.getIdPromocion() != null)
                ? promocionRepo.findById(request.getIdPromocion()).orElse(null)
                : null;

        existente.setNombre(request.getNombre());
        existente.setDescripcion(request.getDescripcion());
        existente.setPrecio(request.getPrecio());
        existente.setCategoria(categoria);
        existente.setPromocion(promocion);
        if (request.getDisponibilidad() != null) {
            existente.setDisponibilidad(request.getDisponibilidad());
        }
        if (imagen != null && !imagen.isEmpty()) {
            existente.setImagenUrl(imageUploadUtil.guardarImagen(imagen, "platillos"));
        }

        return mapToResponse(platilloRepo.save(existente));
    }

    @Override
    public void cambiarDisponibilidad(Integer id, Boolean disponible) {
        Platillo existente = platilloRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Platillo no encontrado"));
        existente.setDisponibilidad(disponible);
        platilloRepo.save(existente);
    }

    private PlatilloResponseDTO mapToResponse(Platillo p) {
        BigDecimal precioFinal = p.getPrecio();
        if (p.getPromocion() != null && p.getPromocion().estaVigente()) {
            BigDecimal descuento = p.getPrecio()
                    .multiply(p.getPromocion().getDescuento())
                    .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
            precioFinal = p.getPrecio().subtract(descuento);
        }

        return PlatilloResponseDTO.builder()
                .idPlatillo(p.getIdPlatillo())
                .nombre(p.getNombre())
                .descripcion(p.getDescripcion())
                .precio(p.getPrecio())
                .precioConDescuento(precioFinal)
                .imagenUrl(p.getImagenUrl())
                .disponibilidad(p.getDisponibilidad())
                .idCategoria(p.getCategoria().getIdCategoria())
                .nombreCategoria(p.getCategoria().getNombreCategoria())
                .idPromocion(p.getPromocion() != null ? p.getPromocion().getIdPromocion() : null)
                .nomPromocion(p.getPromocion() != null ? p.getPromocion().getNomPromocion() : null)
                .build();
    }
}