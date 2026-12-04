package com.juniors.pollos.controller;

import com.juniors.pollos.dto.request.*;
import com.juniors.pollos.dto.response.*;
import com.juniors.pollos.service.impl.InventarioServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/inventario")
@RequiredArgsConstructor
public class InventarioController {

    private final InventarioServiceImpl service;

    @GetMapping
    public ResponseEntity<List<InventarioResponseDTO>> listar() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @PostMapping
    public ResponseEntity<InventarioResponseDTO> guardar(@Valid @RequestBody InventarioRequestDTO req) {
        return new ResponseEntity<>(service.crearOActualizar(req), HttpStatus.CREATED);
    }

    @PostMapping("/movimientos")
    public ResponseEntity<MovimientoResponseDTO> registrarMovimiento(@Valid @RequestBody MovimientoRequestDTO req) {
        return new ResponseEntity<>(service.registrarMovimiento(req), HttpStatus.CREATED);
    }

    @GetMapping("/{idInventario}/kardex")
    public ResponseEntity<List<MovimientoResponseDTO>> verKardex(@PathVariable Integer idInventario) {
        return ResponseEntity.ok(service.listarKardex(idInventario));
    }
}