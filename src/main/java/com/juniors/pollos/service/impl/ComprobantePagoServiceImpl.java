package com.juniors.pollos.service.impl;

import com.juniors.pollos.dto.request.EmitirComprobanteRequest;
import com.juniors.pollos.dto.response.ComprobantePagoResponse;
import com.juniors.pollos.entity.ComprobantePago;
import com.juniors.pollos.entity.ComprobantePago.TipoComprobante;
import com.juniors.pollos.entity.Parametro;
import com.juniors.pollos.entity.Pedido;
import com.juniors.pollos.repository.ComprobantePagoRepository;
import com.juniors.pollos.repository.ParametroRepository;
import com.juniors.pollos.repository.PedidoRepository;
import com.juniors.pollos.service.ComprobantePagoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ComprobantePagoServiceImpl implements ComprobantePagoService {

    private final ComprobantePagoRepository comprobanteRepo;
    private final PedidoRepository pedidoRepo;
    private final ParametroRepository parametroRepo;

    @Override
    @Transactional
    public ComprobantePagoResponse emitirComprobante(EmitirComprobanteRequest request) {
        ComprobantePago comprobante = comprobanteRepo.findByPedidoIdPedido(request.getIdPedido())
                .orElseGet(() -> crearNuevoComprobante(request));
        return mapToResponse(comprobante);
    }

    @Override
    @Transactional(readOnly = true)
    public ComprobantePagoResponse obtenerPorPedido(Integer idPedido) {
        ComprobantePago comprobante = comprobanteRepo.findByPedidoIdPedido(idPedido)
                .orElseThrow(() -> new RuntimeException("El pedido aún no tiene comprobante emitido."));
        return mapToResponse(comprobante);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ComprobantePagoResponse> listarTodos() {
        return comprobanteRepo.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }

    private ComprobantePago crearNuevoComprobante(EmitirComprobanteRequest request) {
        Pedido pedido = pedidoRepo.findById(request.getIdPedido())
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado: " + request.getIdPedido()));

        TipoComprobante tipo = TipoComprobante.valueOf(request.getTipoComprobante().trim().toUpperCase());

        if (tipo == TipoComprobante.FACTURA) {
            if (request.getRucCliente() == null || request.getRucCliente().trim().length() != 11) {
                throw new RuntimeException("El RUC debe tener 11 dígitos para Factura Electrónica.");
            }
            if (request.getRazonSocialCliente() == null || request.getRazonSocialCliente().trim().isEmpty()) {
                throw new RuntimeException("La Razón Social es obligatoria para Factura Electrónica.");
            }
        }

        // Lee el IGV dinámicamente desde la tabla 'parametro' (ej. "18.00")
        Parametro paramIgv = parametroRepo.findByClave("IGV")
                .orElseThrow(() -> new RuntimeException("Parámetro IGV no configurado en la base de datos."));

        BigDecimal porcentajeIgv = new BigDecimal(paramIgv.getValor());
        BigDecimal divisor = BigDecimal.ONE.add(
                porcentajeIgv.divide(new BigDecimal("100"), 4, RoundingMode.HALF_UP)
        );

        // Nota: Si tu entidad Pedido usa getMontoTotal(), reemplaza getTotal() aquí
        BigDecimal importeTotal = pedido.getMontoTotal();
        BigDecimal opGravada = importeTotal.divide(divisor, 2, RoundingMode.HALF_UP);
        BigDecimal igv = importeTotal.subtract(opGravada);

        String serie = (tipo == TipoComprobante.FACTURA) ? "F001" : "B001";
        int siguienteCorrelativo = comprobanteRepo
                .findTopBySerieOrderByCorrelativoDesc(serie)
                .map(ultimo -> ultimo.getCorrelativo() + 1)
                .orElse(1);

        ComprobantePago nuevo = ComprobantePago.builder()
                .pedido(pedido)
                .tipoComprobante(tipo)
                .serie(serie)
                .correlativo(siguienteCorrelativo)
                .rucCliente(tipo == TipoComprobante.FACTURA ? request.getRucCliente().trim() : null)
                .razonSocialCliente(tipo == TipoComprobante.FACTURA ? request.getRazonSocialCliente().trim() : null)
                .direccionFiscal(request.getDireccionFiscal())
                .opGravada(opGravada)
                .igv(igv)
                .importeTotal(importeTotal)
                .build();

        return comprobanteRepo.save(nuevo);
    }

    private ComprobantePagoResponse mapToResponse(ComprobantePago c) {
        return ComprobantePagoResponse.builder()
                .idComprobante(c.getIdComprobante())
                .idPedido(c.getPedido().getIdPedido())
                .tipoComprobante(c.getTipoComprobante().name())
                .serie(c.getSerie())
                .correlativo(c.getCorrelativo())
                .numeroCompleto(String.format("%s-%06d", c.getSerie(), c.getCorrelativo()))
                .rucCliente(c.getRucCliente())
                .razonSocialCliente(c.getRazonSocialCliente())
                .direccionFiscal(c.getDireccionFiscal())
                .opGravada(c.getOpGravada())
                .igv(c.getIgv())
                .importeTotal(c.getImporteTotal())
                .fechaEmision(c.getFechaEmision())
                .build();
    }
}