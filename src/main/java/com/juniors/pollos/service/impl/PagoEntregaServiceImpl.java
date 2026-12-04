package com.juniors.pollos.service.impl;

import com.juniors.pollos.dto.request.*;
import com.juniors.pollos.dto.response.*;
import com.juniors.pollos.entity.*;
import com.juniors.pollos.entity.enums.*;
import com.juniors.pollos.exception.ResourceNotFoundException;
import com.juniors.pollos.repository.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PagoEntregaServiceImpl {
    private final PagoRepository pagoRepo;
    private final EntregaRepository entregaRepo;
    private final PedidoRepository pedidoRepo;
    private final ClienteRepository clienteRepo;
    private final EmpleadoRepository empleadoRepo;

    // --- PAGOS ---
    public List<PagoResponseDTO> listarPagos() {
        return pagoRepo.findAll().stream().map(this::mapPago).toList();
    }

    public PagoResponseDTO registrarPago(PagoRequestDTO req) {
        Pedido pedido = pedidoRepo.findById(req.getIdPedido()).orElseThrow(() -> new RuntimeException("Pedido no encontrado"));
        Cliente cliente = clienteRepo.findById(req.getIdCliente()).orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        Empleado cajero = (req.getIdCajero() != null) ? empleadoRepo.findById(req.getIdCajero()).orElse(null) : null;

        Pago pago = Pago.builder()
                .metodoPago(req.getMetodoPago()).monto(req.getMonto())
                .estadoPago(req.getEstadoPago() != null ? req.getEstadoPago() : EstadoPago.COMPLETADO)
                .pedido(pedido).cliente(cliente).cajero(cajero).build();
        return mapPago(pagoRepo.save(pago));
    }

    // --- ENTREGAS DELIVERY ---
    public List<EntregaResponseDTO> listarEntregas() {
        return entregaRepo.findAll().stream().map(this::mapEntrega).toList();
    }

    public EntregaResponseDTO asignarRepartidor(EntregaRequestDTO req) {
        Pedido pedido = pedidoRepo.findById(req.getIdPedido()).orElseThrow(() -> new RuntimeException("Pedido no encontrado"));
        Empleado rep = empleadoRepo.findById(req.getIdRepartidor()).orElseThrow(() -> new RuntimeException("Repartidor no encontrado"));

        Entrega entrega = Entrega.builder().pedido(pedido).repartidor(rep).estadoEntrega(EstadoEntrega.ASIGNADO).build();
        return mapEntrega(entregaRepo.save(entrega));
    }

    public EntregaResponseDTO actualizarEstadoEntrega(Integer idEntrega, EstadoEntrega estado) {
        Entrega e = entregaRepo.findById(idEntrega).orElseThrow(() -> new RuntimeException("Entrega no encontrada"));
        e.setEstadoEntrega(estado);
        if (estado == EstadoEntrega.ENTREGADO) {
            e.setFechaHoraEntrega(LocalDateTime.now());
            Pedido p = e.getPedido();
            p.setEstado(EstadoPedido.ENTREGADO);
            pedidoRepo.save(p);
        }
        return mapEntrega(entregaRepo.save(e));
    }

    @Transactional
    public EntregaResponseDTO actualizarUbicacion(Integer idEntrega, Double latitud, Double longitud) {
        Entrega entrega = entregaRepo.findById(idEntrega)
                .orElseThrow(() -> new ResourceNotFoundException("Entrega no encontrada: " + idEntrega));
        entrega.setLatitudActual(latitud);
        entrega.setLongitudActual(longitud);
        return mapEntrega(entregaRepo.save(entrega));
    }

    private PagoResponseDTO mapPago(Pago p) {
        return PagoResponseDTO.builder()
                .idPago(p.getIdPago()).metodoPago(p.getMetodoPago()).fechaHora(p.getFechaHora())
                .monto(p.getMonto()).estadoPago(p.getEstadoPago())
                .idPedido(p.getPedido().getIdPedido()).idCliente(p.getCliente().getIdCliente())
                .nombreCliente(p.getCliente().getNombres()).build();
    }

    private EntregaResponseDTO mapEntrega(Entrega e) {
        return EntregaResponseDTO.builder()
                .idEntrega(e.getIdEntrega()).estadoEntrega(e.getEstadoEntrega())
                .fechaHoraEntrega(e.getFechaHoraEntrega()).idPedido(e.getPedido().getIdPedido())
                .direccionCliente(e.getPedido().getCliente().getDireccion())
                .idRepartidor(e.getRepartidor().getIdEmpleado())
                .nombreRepartidor(e.getRepartidor().getNombres() + " " + e.getRepartidor().getApellidos())
                .latitudActual(e.getLatitudActual())
                .longitudActual(e.getLongitudActual())
                .build();
    }
}