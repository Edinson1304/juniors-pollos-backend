package com.juniors.pollos.controller;

import com.juniors.pollos.dto.request.PromocionRequestDTO;
import com.juniors.pollos.dto.response.PromocionResponseDTO;
import com.juniors.pollos.service.PromocionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/promociones")
@RequiredArgsConstructor
public class PromocionController {

    private final PromocionService promocionService;

    @GetMapping
    public ResponseEntity<List<PromocionResponseDTO>> listarTodas() {
        return ResponseEntity.ok(promocionService.listarTodas());
    }

    @GetMapping("/vigentes")
    public ResponseEntity<List<PromocionResponseDTO>> listarVigentes() {
        return ResponseEntity.ok(promocionService.listarVigentes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PromocionResponseDTO> obtenerPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(promocionService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<PromocionResponseDTO> crear(@Valid @RequestBody PromocionRequestDTO request) {
        return new ResponseEntity<>(promocionService.crear(request), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PromocionResponseDTO> actualizar(@PathVariable Integer id,
                                                           @Valid @RequestBody PromocionRequestDTO request) {
        return ResponseEntity.ok(promocionService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        promocionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}