package com.juniors.pollos.controller;
import com.juniors.pollos.dto.request.ZonaDeliveryRequestDTO;
import com.juniors.pollos.dto.response.ZonaDeliveryResponseDTO;
import com.juniors.pollos.service.impl.ZonaDeliveryServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/zonas")
@RequiredArgsConstructor
public class ZonaDeliveryController {
    private final ZonaDeliveryServiceImpl service;

    @GetMapping public ResponseEntity<List<ZonaDeliveryResponseDTO>> listar() { return ResponseEntity.ok(service.listarTodas()); }
    @GetMapping("/activas") public ResponseEntity<List<ZonaDeliveryResponseDTO>> activas() { return ResponseEntity.ok(service.listarActivas()); }
    @PostMapping public ResponseEntity<ZonaDeliveryResponseDTO> crear(@Valid @RequestBody ZonaDeliveryRequestDTO req) { return new ResponseEntity<>(service.crear(req), HttpStatus.CREATED); }
    @PutMapping("/{id}") public ResponseEntity<ZonaDeliveryResponseDTO> actualizar(@PathVariable Integer id, @Valid @RequestBody ZonaDeliveryRequestDTO req) { return ResponseEntity.ok(service.actualizar(id, req)); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Integer id) { service.eliminar(id); return ResponseEntity.noContent().build(); }
}