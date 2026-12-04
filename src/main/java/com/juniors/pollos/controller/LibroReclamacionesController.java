package com.juniors.pollos.controller;

import com.juniors.pollos.dto.request.ReclamoRequest;
import com.juniors.pollos.dto.response.ReclamoResponse;
import com.juniors.pollos.service.LibroReclamacionesService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reclamaciones")
@RequiredArgsConstructor
public class LibroReclamacionesController {

    private final LibroReclamacionesService reclamoService;

    @PostMapping
    public ResponseEntity<ReclamoResponse> registrar(@RequestBody ReclamoRequest request) {
        return ResponseEntity.ok(reclamoService.registrarReclamo(request));
    }

    @GetMapping("/codigo/{codigo}")
    public ResponseEntity<ReclamoResponse> buscarPorCodigo(@PathVariable String codigo) {
        return ResponseEntity.ok(reclamoService.buscarPorCodigo(codigo));
    }

    @GetMapping
    public ResponseEntity<List<ReclamoResponse>> listarTodos() {
        return ResponseEntity.ok(reclamoService.listarTodos());
    }

    @PutMapping("/{id}/responder")
    public ResponseEntity<ReclamoResponse> responder(
            @PathVariable Integer id,
            @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(reclamoService.responderReclamo(id, body.get("respuesta")));
    }
}