package com.juniors.pollos.service.impl;

import com.juniors.pollos.dto.request.*;
import com.juniors.pollos.dto.response.*;
import com.juniors.pollos.entity.*;
import com.juniors.pollos.entity.enums.TipoMovimiento;
import com.juniors.pollos.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InventarioServiceImpl {

    private final InventarioRepository inventarioRepo;
    private final MovimientoInventarioRepository movRepo;
    private final SedeRepository sedeRepo;
    private final InsumoRepository insumoRepo;
    private final EmpleadoRepository empleadoRepo;

    public List<InventarioResponseDTO> listarTodos() {
        return inventarioRepo.findAll().stream().map(this::mapInventario).toList();
    }

    public InventarioResponseDTO crearOActualizar(InventarioRequestDTO req) {
        Sede sede = sedeRepo.findById(req.getIdSede()).orElseThrow(() -> new RuntimeException("Sede no encontrada"));
        Insumo insumo = insumoRepo.findById(req.getIdInsumo()).orElseThrow(() -> new RuntimeException("Insumo no encontrado"));
        Empleado emp = empleadoRepo.findById(req.getIdEncargadoAlmacen()).orElseThrow(() -> new RuntimeException("Empleado no encontrado"));

        Inventario inv = inventarioRepo.findBySedeIdSedeAndInsumoIdInsumo(req.getIdSede(), req.getIdInsumo())
                .orElse(Inventario.builder().sede(sede).insumo(insumo).build());

        inv.setStockActual(req.getStockActual());
        inv.setStockMinimo(req.getStockMinimo());
        inv.setEncargadoAlmacen(emp);
        return mapInventario(inventarioRepo.save(inv));
    }

    @Transactional
    public MovimientoResponseDTO registrarMovimiento(MovimientoRequestDTO req) {
        Inventario inv = inventarioRepo.findById(req.getIdInventario())
                .orElseThrow(() -> new RuntimeException("Inventario no encontrado"));
        Empleado emp = empleadoRepo.findById(req.getIdEmpleado())
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado"));

        if (req.getTipoMovimiento() == TipoMovimiento.ENTRADA_COMPRA) {
            inv.setStockActual(inv.getStockActual().add(req.getCantidad()));
        } else {
            if (inv.getStockActual().compareTo(req.getCantidad()) < 0) {
                throw new RuntimeException("Stock insuficiente para realizar la salida o merma");
            }
            inv.setStockActual(inv.getStockActual().subtract(req.getCantidad()));
        }
        inventarioRepo.save(inv);

        MovimientoInventario mov = MovimientoInventario.builder()
                .tipoMovimiento(req.getTipoMovimiento())
                .cantidad(req.getCantidad())
                .observacion(req.getObservacion())
                .inventario(inv)
                .empleado(emp)
                .build();

        return mapMovimiento(movRepo.save(mov));
    }

    public List<MovimientoResponseDTO> listarKardex(Integer idInventario) {
        return movRepo.findByInventarioIdInventarioOrderByFechaMovimientoDesc(idInventario)
                .stream().map(this::mapMovimiento).toList();
    }

    private InventarioResponseDTO mapInventario(Inventario i) {
        return InventarioResponseDTO.builder()
                .idInventario(i.getIdInventario())
                .stockActual(i.getStockActual())
                .stockMinimo(i.getStockMinimo())
                .alertaStockBajo(i.getStockActual().compareTo(i.getStockMinimo()) <= 0)
                .fActualizacion(i.getFActualizacion())
                .idSede(i.getSede().getIdSede())
                .nombreSede(i.getSede().getNombre())
                .idInsumo(i.getInsumo().getIdInsumo())
                .nombreInsumo(i.getInsumo().getNombre())
                .unidadMedida(i.getInsumo().getUnidadMedida())
                .idEncargadoAlmacen(i.getEncargadoAlmacen().getIdEmpleado())
                .nombreEncargado(i.getEncargadoAlmacen().getNombres())
                .build();
    }

    private MovimientoResponseDTO mapMovimiento(MovimientoInventario m) {
        return MovimientoResponseDTO.builder()
                .idMovimiento(m.getIdMovimiento())
                .tipoMovimiento(m.getTipoMovimiento())
                .cantidad(m.getCantidad())
                .fechaMovimiento(m.getFechaMovimiento())
                .observacion(m.getObservacion())
                .idInventario(m.getInventario().getIdInventario())
                .nombreInsumo(m.getInventario().getInsumo().getNombre())
                .nombreEmpleado(m.getEmpleado().getNombres())
                .build();
    }
}