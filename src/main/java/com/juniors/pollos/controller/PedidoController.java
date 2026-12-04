package com.juniors.pollos.controller;
import com.juniors.pollos.dto.request.PedidoRequestDTO;
import com.juniors.pollos.dto.response.PedidoResponseDTO;
import com.juniors.pollos.entity.enums.EstadoPedido;
import com.juniors.pollos.service.impl.PedidoServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class PedidoController {
    private final PedidoServiceImpl service;

    @GetMapping public ResponseEntity<List<PedidoResponseDTO>> listar() { return ResponseEntity.ok(service.listarTodos()); }
    @GetMapping("/cliente/{idCliente}") public ResponseEntity<List<PedidoResponseDTO>> porCliente(@PathVariable Integer idCliente) { return ResponseEntity.ok(service.listarPorCliente(idCliente)); }
    @GetMapping("/{id}") public ResponseEntity<PedidoResponseDTO> porId(@PathVariable Integer id) { return ResponseEntity.ok(service.obtenerPorId(id)); }
    @PostMapping public ResponseEntity<PedidoResponseDTO> crear(@Valid @RequestBody PedidoRequestDTO req) { return new ResponseEntity<>(service.crearPedido(req), HttpStatus.CREATED); }
    @PatchMapping("/{id}/estado") public ResponseEntity<PedidoResponseDTO> estado(@PathVariable Integer id, @RequestParam EstadoPedido estado, @RequestParam(required = false) Integer idCocinero) {
        return ResponseEntity.ok(service.cambiarEstado(id, estado, idCocinero));
    }
}