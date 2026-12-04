package com.juniors.pollos.service.impl;

import com.juniors.pollos.entity.ComprobantePago;
import com.juniors.pollos.entity.ComprobantePago.TipoComprobante;
import com.juniors.pollos.entity.Parametro;
import com.juniors.pollos.entity.Pedido;
import com.juniors.pollos.repository.ComprobantePagoRepository;
import com.juniors.pollos.repository.ParametroRepository;
import com.juniors.pollos.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ComprobantePagoService {

    private final ComprobantePagoRepository comprobanteRepo;
    private final PedidoRepository pedidoRepo;
    private final ParametroRepository parametroRepo;

    @Transactional
    public ComprobantePago emitirComprobante(
            Integer idPedido,
            TipoComprobante tipo,
            String rucCliente,
            String razonSocialCliente,
            String direccionFiscal) {

        return comprobanteRepo.findByPedidoIdPedido(idPedido).orElseGet(() -> {
            Pedido pedido = pedidoRepo.findById(idPedido)
                    .orElseThrow(() -> new RuntimeException("Pedido no encontrado: " + idPedido));

            if (tipo == TipoComprobante.FACTURA) {
                if (rucCliente == null || rucCliente.trim().length() != 11) {
                    throw new RuntimeException("El RUC debe tener 11 dígitos para Factura Electrónica.");
                }
                if (razonSocialCliente == null || razonSocialCliente.trim().isEmpty()) {
                    throw new RuntimeException("La Razón Social es obligatoria para Factura Electrónica.");
                }
            }

            // Lee el IGV desde la tabla 'parametro'
            Parametro paramIgv = parametroRepo.findByClave("IGV")
                    .orElseThrow(() -> new RuntimeException("Parámetro IGV no configurado en BD."));

            BigDecimal porcentajeIgv = new BigDecimal(paramIgv.getValor());
            BigDecimal divisor = BigDecimal.ONE.add(
                    porcentajeIgv.divide(new BigDecimal("100"), 4, RoundingMode.HALF_UP)
            );

            // Nota: Si tu Pedido usa getMontoTotal(), cámbialo aquí
            BigDecimal importeTotal = pedido.getMontoTotal();
            BigDecimal opGravada = importeTotal.divide(divisor, 2, RoundingMode.HALF_UP);
            BigDecimal igv = importeTotal.subtract(opGravada);

            String serie = (tipo == TipoComprobante.FACTURA) ? "F001" : "B001";
            int siguienteCorrelativo = comprobanteRepo
                    .findTopBySerieOrderByCorrelativoDesc(serie)
                    .map(ultimo -> ultimo.getCorrelativo() + 1)
                    .orElse(1);

            ComprobantePago comprobante = ComprobantePago.builder()
                    .pedido(pedido)
                    .tipoComprobante(tipo)
                    .serie(serie)
                    .correlativo(siguienteCorrelativo)
                    .rucCliente(tipo == TipoComprobante.FACTURA ? rucCliente.trim() : null)
                    .razonSocialCliente(tipo == TipoComprobante.FACTURA ? razonSocialCliente.trim() : null)
                    .direccionFiscal(direccionFiscal)
                    .opGravada(opGravada)
                    .igv(igv)
                    .importeTotal(importeTotal)
                    .build();

            return comprobanteRepo.save(comprobante);
        });
    }

    public ComprobantePago obtenerPorPedido(Integer idPedido) {
        return comprobanteRepo.findByPedidoIdPedido(idPedido)
                .orElseThrow(() -> new RuntimeException("El pedido aún no tiene comprobante."));
    }

    public List<ComprobantePago> listarTodos() {
        return comprobanteRepo.findAll();
    }
}