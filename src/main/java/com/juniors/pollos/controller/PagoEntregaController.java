package com.juniors.pollos.controller;

import com.juniors.pollos.dto.request.*;
import com.juniors.pollos.dto.response.*;
import com.juniors.pollos.entity.enums.EstadoEntrega;
import com.juniors.pollos.service.impl.PagoEntregaServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class PagoEntregaController {
    private final PagoEntregaServiceImpl service;

    @GetMapping("/pagos")
    public ResponseEntity<List<PagoResponseDTO>> listarPagos() {
        return ResponseEntity.ok(service.listarPagos());
    }

    @PostMapping("/pagos")
    public ResponseEntity<PagoResponseDTO> registrarPago(@Valid @RequestBody PagoRequestDTO req) {
        return new ResponseEntity<>(service.registrarPago(req), HttpStatus.CREATED);
    }

    @GetMapping("/entregas")
    public ResponseEntity<List<EntregaResponseDTO>> listarEntregas() {
        return ResponseEntity.ok(service.listarEntregas());
    }

    @PostMapping("/entregas")
    public ResponseEntity<EntregaResponseDTO> asignar(@Valid @RequestBody EntregaRequestDTO req) {
        return new ResponseEntity<>(service.asignarRepartidor(req), HttpStatus.CREATED);
    }

    @PatchMapping("/entregas/{id}/estado")
    public ResponseEntity<EntregaResponseDTO> estadoEntrega(
            @PathVariable Integer id,
            @RequestParam EstadoEntrega estado) {
        return ResponseEntity.ok(service.actualizarEstadoEntrega(id, estado));
    }

    @PatchMapping("/entregas/{id}/ubicacion")
    public ResponseEntity<EntregaResponseDTO> actualizarUbicacion(
            @PathVariable Integer id,
            @RequestParam Double lat,
            @RequestParam Double lng) {
        return ResponseEntity.ok(service.actualizarUbicacion(id, lat, lng));
    }
}