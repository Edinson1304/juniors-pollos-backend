package com.juniors.pollos.controller;

import com.juniors.pollos.dto.request.PlatilloInsumoRequestDTO;
import com.juniors.pollos.dto.response.PlatilloInsumoResponseDTO;
import com.juniors.pollos.service.impl.PlatilloInsumoServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/recetas")
@RequiredArgsConstructor
public class RecetaController {

    private final PlatilloInsumoServiceImpl service;

    @GetMapping("/platillo/{idPlatillo}")
    public ResponseEntity<List<PlatilloInsumoResponseDTO>> listarPorPlatillo(@PathVariable Integer idPlatillo) {
        return ResponseEntity.ok(service.listarPorPlatillo(idPlatillo));
    }

    @PostMapping
    public ResponseEntity<PlatilloInsumoResponseDTO> agregar(@Valid @RequestBody PlatilloInsumoRequestDTO req) {
        return new ResponseEntity<>(service.agregarInsumoAReceta(req), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        service.eliminarDeReceta(id);
        return ResponseEntity.noContent().build();
    }
}