package com.juniors.pollos.service.impl;

import com.juniors.pollos.dto.request.PedidoRequestDTO;
import com.juniors.pollos.dto.response.PedidoResponseDTO;
import com.juniors.pollos.entity.*;
import com.juniors.pollos.entity.enums.*;
import com.juniors.pollos.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.*;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PedidoServiceImpl {
    private final PedidoRepository pedidoRepo;
    private final ClienteRepository clienteRepo;
    private final SedeRepository sedeRepo;
    private final ZonaDeliveryRepository zonaRepo;
    private final EmpleadoRepository empleadoRepo;
    private final PlatilloRepository platilloRepo;
    private final PlatilloInsumoRepository recetaRepo;
    private final InventarioRepository inventarioRepo;
    private final MovimientoInventarioRepository movRepo;

    public List<PedidoResponseDTO> listarTodos() {
        return pedidoRepo.findAll().stream().map(this::map).toList();
    }

    public List<PedidoResponseDTO> listarPorCliente(Integer idCliente) {
        return pedidoRepo.findByClienteIdClienteOrderByFechaPedidoDesc(idCliente).stream().map(this::map).toList();
    }

    public PedidoResponseDTO obtenerPorId(Integer id) {
        return map(pedidoRepo.findById(id).orElseThrow(() -> new RuntimeException("Pedido no encontrado")));
    }

    @Transactional
    public PedidoResponseDTO crearPedido(PedidoRequestDTO req) {
        Cliente cliente = clienteRepo.findById(req.getIdCliente()).orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        Sede sede = sedeRepo.findById(req.getIdSede()).orElseThrow(() -> new RuntimeException("Sede no encontrada"));

        ZonaDelivery zona = null;
        BigDecimal costoEnvio = BigDecimal.ZERO;
        if (req.getTipoEntrega() == TipoEntrega.DELIVERY) {
            if (req.getIdZona() == null) throw new RuntimeException("Debe seleccionar una zona de delivery");
            zona = zonaRepo.findById(req.getIdZona()).orElseThrow(() -> new RuntimeException("Zona no encontrada"));
            costoEnvio = zona.getCostoEnvio();
        }

        Empleado mesero = (req.getIdMesero() != null)
                ? empleadoRepo.findById(req.getIdMesero()).orElse(null) : null;

        Pedido pedido = Pedido.builder()
                .tipoEntrega(req.getTipoEntrega())
                .notasEspeciales(req.getNotasEspeciales())
                .cliente(cliente)
                .sede(sede)
                .zona(zona)
                .mesero(mesero)
                .montoTotal(BigDecimal.ZERO)
                .build();

        BigDecimal totalPlatillos = BigDecimal.ZERO;

        for (PedidoRequestDTO.DetallePedidoItemDTO item : req.getDetalles()) {
            Platillo platillo = platilloRepo.findById(item.getIdPlatillo())
                    .orElseThrow(() -> new RuntimeException("Platillo no encontrado ID: " + item.getIdPlatillo()));

            BigDecimal pUnitario = platillo.getPrecio();
            if (platillo.getPromocion() != null && platillo.getPromocion().estaVigente()) {
                BigDecimal desc = pUnitario.multiply(platillo.getPromocion().getDescuento())
                        .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
                pUnitario = pUnitario.subtract(desc);
            }

            BigDecimal subtotal = pUnitario.multiply(BigDecimal.valueOf(item.getCantidad()));
            totalPlatillos = totalPlatillos.add(subtotal);

            pedido.getDetalles().add(DetallePedido.builder()
                    .pedido(pedido).platillo(platillo)
                    .cantidad(item.getCantidad()).pUnitario(pUnitario).subtotal(subtotal).build());

            // Descuento automático de stock según receta (si tiene insumos asignados)
            List<PlatilloInsumo> receta = recetaRepo.findByPlatilloIdPlatillo(platillo.getIdPlatillo());
            for (PlatilloInsumo ing : receta) {
                BigDecimal consumoTotal = ing.getCantidadRequerida().multiply(BigDecimal.valueOf(item.getCantidad()));
                inventarioRepo.findBySedeIdSedeAndInsumoIdInsumo(sede.getIdSede(), ing.getInsumo().getIdInsumo())
                        .ifPresent(inv -> {
                            inv.setStockActual(inv.getStockActual().subtract(consumoTotal));
                            inventarioRepo.save(inv);
                            movRepo.save(MovimientoInventario.builder()
                                    .tipoMovimiento(TipoMovimiento.SALIDA_VENTA)
                                    .cantidad(consumoTotal)
                                    .observacion("Venta pedido - " + platillo.getNombre())
                                    .inventario(inv)
                                    .empleado(inv.getEncargadoAlmacen())
                                    .build());
                        });
            }
        }

        pedido.setMontoTotal(totalPlatillos.add(costoEnvio));
        return map(pedidoRepo.save(pedido));
    }

    public PedidoResponseDTO cambiarEstado(Integer id, EstadoPedido nuevoEstado, Integer idCocinero) {
        Pedido p = pedidoRepo.findById(id).orElseThrow(() -> new RuntimeException("Pedido no encontrado"));
        p.setEstado(nuevoEstado);
        if (idCocinero != null) {
            Empleado cocinero = empleadoRepo.findById(idCocinero).orElseThrow(() -> new RuntimeException("Cocinero no encontrado"));
            p.setCocinero(cocinero);
        }
        return map(pedidoRepo.save(p));
    }

    private PedidoResponseDTO map(Pedido p) {
        List<PedidoResponseDTO.DetalleItemResponse> dets = p.getDetalles().stream()
                .map(d -> PedidoResponseDTO.DetalleItemResponse.builder()
                        .idDetallePedido(d.getIdDetallePedido())
                        .idPlatillo(d.getPlatillo().getIdPlatillo())
                        .nombrePlatillo(d.getPlatillo().getNombre())
                        .cantidad(d.getCantidad())
                        .pUnitario(d.getPUnitario())
                        .subtotal(d.getSubtotal()).build()).toList();

        return PedidoResponseDTO.builder()
                .idPedido(p.getIdPedido()).fechaPedido(p.getFechaPedido())
                .tipoEntrega(p.getTipoEntrega()).montoTotal(p.getMontoTotal())
                .estado(p.getEstado()).notasEspeciales(p.getNotasEspeciales())
                .idCliente(p.getCliente().getIdCliente())
                .nombreCliente(p.getCliente().getNombres() + " " + p.getCliente().getApellidos())
                .idSede(p.getSede().getIdSede()).nombreSede(p.getSede().getNombre())
                .idZona(p.getZona() != null ? p.getZona().getIdZona() : null)
                .nombreZona(p.getZona() != null ? p.getZona().getNombreZona() : null)
                .costoEnvio(p.getZona() != null ? p.getZona().getCostoEnvio() : BigDecimal.ZERO)
                .detalles(dets).build();
    }
}