package com.juniors.pollos.service.impl;

import com.juniors.pollos.dto.request.PromocionRequestDTO;
import com.juniors.pollos.dto.response.PromocionResponseDTO;
import com.juniors.pollos.entity.Promocion;
import com.juniors.pollos.repository.PromocionRepository;
import com.juniors.pollos.service.PromocionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PromocionServiceImpl implements PromocionService {

    private final PromocionRepository repository;

    @Override
    public List<PromocionResponseDTO> listarTodas() {
        return repository.findAll().stream().map(this::mapToResponse).toList();
    }

    @Override
    public List<PromocionResponseDTO> listarVigentes() {
        LocalDate hoy = LocalDate.now();
        return repository.findByFInicioLessThanEqualAndFFinGreaterThanEqual(hoy, hoy)
                .stream().map(this::mapToResponse).toList();
    }

    @Override
    public PromocionResponseDTO obtenerPorId(Integer id) {
        Promocion promo = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Promoción no encontrada con ID: " + id));
        return mapToResponse(promo);
    }

    @Override
    public PromocionResponseDTO crear(PromocionRequestDTO request) {
        if (request.getFFin().isBefore(request.getFInicio())) {
            throw new RuntimeException("La fecha de fin no puede ser anterior a la fecha de inicio");
        }
        Promocion nueva = Promocion.builder()
                .nomPromocion(request.getNomPromocion())
                .descuento(request.getDescuento())
                .fInicio(request.getFInicio())
                .fFin(request.getFFin())
                .build();
        return mapToResponse(repository.save(nueva));
    }

    @Override
    public PromocionResponseDTO actualizar(Integer id, PromocionRequestDTO request) {
        Promocion existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Promoción no encontrada con ID: " + id));

        if (request.getFFin().isBefore(request.getFInicio())) {
            throw new RuntimeException("La fecha de fin no puede ser anterior a la fecha de inicio");
        }

        existente.setNomPromocion(request.getNomPromocion());
        existente.setDescuento(request.getDescuento());
        existente.setFInicio(request.getFInicio());
        existente.setFFin(request.getFFin());
        return mapToResponse(repository.save(existente));
    }

    @Override
    public void eliminar(Integer id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Promoción no encontrada con ID: " + id);
        }
        repository.deleteById(id);
    }

    private PromocionResponseDTO mapToResponse(Promocion p) {
        return PromocionResponseDTO.builder()
                .idPromocion(p.getIdPromocion())
                .nomPromocion(p.getNomPromocion())
                .descuento(p.getDescuento())
                .fInicio(p.getFInicio())
                .fFin(p.getFFin())
                .vigente(p.estaVigente())
                .build();
    }
}