package com.juniors.pollos.controller;

import com.juniors.pollos.dto.response.ParametroResponse;
import com.juniors.pollos.service.ParametroService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/parametros")
@RequiredArgsConstructor
public class ParametroController {

    private final ParametroService parametroService;

    @GetMapping("/{clave}")
    public ResponseEntity<ParametroResponse> obtenerPorClave(@PathVariable String clave) {
        return ResponseEntity.ok(parametroService.obtenerPorClave(clave));
    }
}