package com.juniors.pollos.controller;

import com.juniors.pollos.dto.request.*;
import com.juniors.pollos.dto.response.*;
import com.juniors.pollos.service.impl.CompraServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class CompraController {

    private final CompraServiceImpl service;

    @GetMapping("/proveedores")
    public ResponseEntity<List<ProveedorResponseDTO>> listarProveedores() {
        return ResponseEntity.ok(service.listarProveedores());
    }

    @PostMapping("/proveedores")
    public ResponseEntity<ProveedorResponseDTO> crearProveedor(@Valid @RequestBody ProveedorRequestDTO req) {
        return new ResponseEntity<>(service.crearProveedor(req), HttpStatus.CREATED);
    }

    @PutMapping("/proveedores/{id}")
    public ResponseEntity<ProveedorResponseDTO> actualizarProveedor(@PathVariable Integer id, @Valid @RequestBody ProveedorRequestDTO req) {
        return ResponseEntity.ok(service.actualizarProveedor(id, req));
    }

    @DeleteMapping("/proveedores/{id}")
    public ResponseEntity<Void> eliminarProveedor(@PathVariable Integer id) {
        service.eliminarProveedor(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/compras")
    public ResponseEntity<List<CompraResponseDTO>> listarCompras() {
        return ResponseEntity.ok(service.listarCompras());
    }

    @PostMapping("/compras")
    public ResponseEntity<CompraResponseDTO> registrarCompra(@Valid @RequestBody CompraRequestDTO req) {
        return new ResponseEntity<>(service.registrarCompra(req), HttpStatus.CREATED);
    }
}