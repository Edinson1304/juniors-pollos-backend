package com.juniors.pollos.controller;

import com.juniors.pollos.dto.request.EmpleadoRequestDTO;
import com.juniors.pollos.dto.response.EmpleadoResponseDTO;
import com.juniors.pollos.service.EmpleadoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

@RestController
@RequestMapping("/api/empleados")
@RequiredArgsConstructor
public class EmpleadoController {

    private final EmpleadoService empleadoService;

    @GetMapping
    public ResponseEntity<List<EmpleadoResponseDTO>> listarTodos() {
        return ResponseEntity.ok(empleadoService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmpleadoResponseDTO> obtenerPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(empleadoService.obtenerPorId(id));
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<EmpleadoResponseDTO> crear(
            @RequestPart("datos") @Valid EmpleadoRequestDTO datos,
            @RequestPart(value = "imagen", required = false) MultipartFile imagen) {
        return new ResponseEntity<>(empleadoService.crear(datos, imagen), HttpStatus.CREATED);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<EmpleadoResponseDTO> actualizar(
            @PathVariable Integer id,
            @RequestPart("datos") @Valid EmpleadoRequestDTO datos,
            @RequestPart(value = "imagen", required = false) MultipartFile imagen) {
        return ResponseEntity.ok(empleadoService.actualizar(id, datos, imagen));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        empleadoService.eliminarLogico(id);
        return ResponseEntity.noContent().build();
    }
}