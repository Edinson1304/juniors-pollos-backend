package com.juniors.pollos.controller;

import com.juniors.pollos.dto.request.InsumoRequestDTO;
import com.juniors.pollos.dto.response.InsumoResponseDTO;
import com.juniors.pollos.service.impl.InsumoServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

@RestController
@RequestMapping("/api/insumos")
@RequiredArgsConstructor
public class InsumoController {

    private final InsumoServiceImpl service;

    @GetMapping
    public ResponseEntity<List<InsumoResponseDTO>> listar() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<InsumoResponseDTO> crear(
            @RequestPart("datos") @Valid InsumoRequestDTO datos,
            @RequestPart(value = "imagen", required = false) MultipartFile imagen) {
        return new ResponseEntity<>(service.crear(datos, imagen), HttpStatus.CREATED);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<InsumoResponseDTO> actualizar(
            @PathVariable Integer id,
            @RequestPart("datos") @Valid InsumoRequestDTO datos,
            @RequestPart(value = "imagen", required = false) MultipartFile imagen) {
        return ResponseEntity.ok(service.actualizar(id, datos, imagen));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}