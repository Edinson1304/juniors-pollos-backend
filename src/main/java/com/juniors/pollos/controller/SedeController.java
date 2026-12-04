package com.juniors.pollos.controller;

import com.juniors.pollos.dto.request.SedeRequestDTO;
import com.juniors.pollos.dto.response.SedeResponseDTO;
import com.juniors.pollos.service.SedeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/sedes")
@RequiredArgsConstructor
public class SedeController {

    private final SedeService sedeService;

    @GetMapping
    public ResponseEntity<List<SedeResponseDTO>> listarTodas() {
        return ResponseEntity.ok(sedeService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SedeResponseDTO> obtenerPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(sedeService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<SedeResponseDTO> crear(@Valid @RequestBody SedeRequestDTO request) {
        return new ResponseEntity<>(sedeService.crear(request), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SedeResponseDTO> actualizar(@PathVariable Integer id, @Valid @RequestBody SedeRequestDTO request) {
        return ResponseEntity.ok(sedeService.actualizar(id, request));
    }

    @PatchMapping("/{id}/tienda-abierta")
    public ResponseEntity<Void> cambiarEstadoTienda(@PathVariable Integer id, @RequestParam Boolean abierta) {
        sedeService.cambiarEstadoTienda(id, abierta);
        return ResponseEntity.noContent().build();
    }
}