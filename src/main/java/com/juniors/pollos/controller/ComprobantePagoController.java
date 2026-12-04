package com.juniors.pollos.controller;

import com.juniors.pollos.dto.request.EmitirComprobanteRequest;
import com.juniors.pollos.dto.response.ComprobantePagoResponse;
import com.juniors.pollos.service.ComprobantePagoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comprobantes")
@RequiredArgsConstructor
public class ComprobantePagoController {

    private final ComprobantePagoService comprobanteService;

    @PostMapping("/emitir")
    public ResponseEntity<ComprobantePagoResponse> emitir(@RequestBody EmitirComprobanteRequest request) {
        return ResponseEntity.ok(comprobanteService.emitirComprobante(request));
    }

    @GetMapping("/pedido/{idPedido}")
    public ResponseEntity<ComprobantePagoResponse> obtenerPorPedido(@PathVariable Integer idPedido) {
        return ResponseEntity.ok(comprobanteService.obtenerPorPedido(idPedido));
    }

    @GetMapping
    public ResponseEntity<List<ComprobantePagoResponse>> listarTodos() {
        return ResponseEntity.ok(comprobanteService.listarTodos());
    }
}