package com.juniors.pollos.service.impl;

import com.juniors.pollos.dto.response.ParametroResponse;
import com.juniors.pollos.entity.Parametro;
import com.juniors.pollos.repository.ParametroRepository;
import com.juniors.pollos.service.ParametroService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ParametroServiceImpl implements ParametroService {

    private final ParametroRepository parametroRepo;

    @Override
    @Transactional(readOnly = true)
    public ParametroResponse obtenerPorClave(String clave) {
        Parametro p = parametroRepo.findByClave(clave.trim().toUpperCase())
                .orElseThrow(() -> new RuntimeException("Parámetro no encontrado: " + clave));

        return ParametroResponse.builder()
                .idParametro(p.getIdParametro())
                .clave(p.getClave())
                .valor(p.getValor())
                .descripcion(p.getDescripcion())
                .build();
    }
}