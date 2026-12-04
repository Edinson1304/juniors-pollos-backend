package com.juniors.pollos.service.impl;

import com.juniors.pollos.dto.request.*;
import com.juniors.pollos.dto.response.*;
import com.juniors.pollos.entity.*;
import com.juniors.pollos.entity.enums.TipoMovimiento;
import com.juniors.pollos.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CompraServiceImpl {

    private final ProveedorRepository proveedorRepo;
    private final CompraInsumosRepository compraRepo;
    private final EmpleadoRepository empleadoRepo;
    private final InsumoRepository insumoRepo;
    private final InventarioRepository inventarioRepo;
    private final MovimientoInventarioRepository movRepo;
    private final SedeRepository sedeRepo;

    // --- PROVEEDORES ---
    public List<ProveedorResponseDTO> listarProveedores() {
        return proveedorRepo.findAll().stream().map(this::mapProveedor).toList();
    }

    public ProveedorResponseDTO crearProveedor(ProveedorRequestDTO req) {
        Proveedor p = Proveedor.builder()
                .ruc(req.getRuc()).razonSocial(req.getRazonSocial()).telefono(req.getTelefono()).build();
        return mapProveedor(proveedorRepo.save(p));
    }

    public ProveedorResponseDTO actualizarProveedor(Integer id, ProveedorRequestDTO req) {
        Proveedor p = proveedorRepo.findById(id).orElseThrow(() -> new RuntimeException("Proveedor no encontrado"));
        p.setRuc(req.getRuc());
        p.setRazonSocial(req.getRazonSocial());
        p.setTelefono(req.getTelefono());
        return mapProveedor(proveedorRepo.save(p));
    }

    public void eliminarProveedor(Integer id) {
        proveedorRepo.deleteById(id);
    }

    // --- COMPRAS DE INSUMOS (MAESTRO-DETALLE) ---
    public List<CompraResponseDTO> listarCompras() {
        return compraRepo.findAll().stream().map(this::mapCompra).toList();
    }

    @Transactional
    public CompraResponseDTO registrarCompra(CompraRequestDTO req) {
        Proveedor prov = proveedorRepo.findById(req.getIdProveedor())
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado"));
        Empleado resp = empleadoRepo.findById(req.getIdResponsableCompra())
                .orElseThrow(() -> new RuntimeException("Responsable no encontrado"));
        Sede sede = sedeRepo.findById(req.getIdSede())
                .orElseThrow(() -> new RuntimeException("Sede no encontrada"));

        BigDecimal total = req.getDetalles().stream()
                .map(CompraRequestDTO.DetalleCompraItemDTO::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        CompraInsumos compra = CompraInsumos.builder()
                .proveedor(prov)
                .responsableCompra(resp)
                .totalCompra(total)
                .build();

        for (CompraRequestDTO.DetalleCompraItemDTO item : req.getDetalles()) {
            Insumo insumo = insumoRepo.findById(item.getIdInsumo())
                    .orElseThrow(() -> new RuntimeException("Insumo no encontrado ID: " + item.getIdInsumo()));

            DetalleCompra det = DetalleCompra.builder()
                    .compra(compra)
                    .insumo(insumo)
                    .cantidad(item.getCantidad())
                    .subtotal(item.getSubtotal())
                    .build();
            compra.getDetalles().add(det);

            // Actualizar stock automáticamente en Inventario y Kardex
            Inventario inv = inventarioRepo.findBySedeIdSedeAndInsumoIdInsumo(sede.getIdSede(), insumo.getIdInsumo())
                    .orElse(Inventario.builder()
                            .sede(sede).insumo(insumo).encargadoAlmacen(resp)
                            .stockActual(BigDecimal.ZERO).stockMinimo(new BigDecimal("5.00")).build());

            inv.setStockActual(inv.getStockActual().add(item.getCantidad()));
            Inventario invGuardado = inventarioRepo.save(inv);

            movRepo.save(MovimientoInventario.builder()
                    .tipoMovimiento(TipoMovimiento.ENTRADA_COMPRA)
                    .cantidad(item.getCantidad())
                    .observacion("Ingreso por compra a " + prov.getRazonSocial())
                    .inventario(invGuardado)
                    .empleado(resp)
                    .build());
        }

        return mapCompra(compraRepo.save(compra));
    }

    private ProveedorResponseDTO mapProveedor(Proveedor p) {
        return ProveedorResponseDTO.builder()
                .idProveedor(p.getIdProveedor()).ruc(p.getRuc())
                .razonSocial(p.getRazonSocial()).telefono(p.getTelefono()).build();
    }

    private CompraResponseDTO mapCompra(CompraInsumos c) {
        List<CompraResponseDTO.DetalleItemResponse> dets = c.getDetalles().stream()
                .map(d -> CompraResponseDTO.DetalleItemResponse.builder()
                        .idDetalleCompra(d.getIdDetalleCompra())
                        .idInsumo(d.getInsumo().getIdInsumo())
                        .nombreInsumo(d.getInsumo().getNombre())
                        .cantidad(d.getCantidad())
                        .subtotal(d.getSubtotal())
                        .build())
                .toList();

        return CompraResponseDTO.builder()
                .idCompra(c.getIdCompra())
                .fechaCompra(c.getFechaCompra())
                .totalCompra(c.getTotalCompra())
                .idProveedor(c.getProveedor().getIdProveedor())
                .razonSocialProveedor(c.getProveedor().getRazonSocial())
                .idResponsableCompra(c.getResponsableCompra().getIdEmpleado())
                .nombreResponsable(c.getResponsableCompra().getNombres())
                .detalles(dets)
                .build();
    }
}