package com.juniors.pollos.controller;

import com.juniors.pollos.dto.request.PlatilloRequestDTO;
import com.juniors.pollos.dto.response.PlatilloResponseDTO;
import com.juniors.pollos.service.PlatilloService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/platillos")
@RequiredArgsConstructor
public class PlatilloController {

    private final PlatilloService platilloService;

    @GetMapping
    public ResponseEntity<List<PlatilloResponseDTO>> listarTodos() {
        return ResponseEntity.ok(platilloService.listarTodos());
    }

    @GetMapping("/disponibles")
    public ResponseEntity<List<PlatilloResponseDTO>> listarDisponibles() {
        return ResponseEntity.ok(platilloService.listarDisponibles());
    }

    @GetMapping("/categoria/{idCategoria}")
    public ResponseEntity<List<PlatilloResponseDTO>> listarPorCategoria(@PathVariable Integer idCategoria) {
        return ResponseEntity.ok(platilloService.listarPorCategoria(idCategoria));
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<PlatilloResponseDTO> crear(
            @RequestPart("datos") @Valid PlatilloRequestDTO datos,
            @RequestPart(value = "imagen", required = false) MultipartFile imagen) {
        return new ResponseEntity<>(platilloService.crear(datos, imagen), HttpStatus.CREATED);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<PlatilloResponseDTO> actualizar(
            @PathVariable Integer id,
            @RequestPart("datos") @Valid PlatilloRequestDTO datos,
            @RequestPart(value = "imagen", required = false) MultipartFile imagen) {
        return ResponseEntity.ok(platilloService.actualizar(id, datos, imagen));
    }

    @PatchMapping("/{id}/disponibilidad")
    public ResponseEntity<Void> cambiarDisponibilidad(@PathVariable Integer id, @RequestParam Boolean disponible) {
        platilloService.cambiarDisponibilidad(id, disponible);
        return ResponseEntity.noContent().build();
    }
}