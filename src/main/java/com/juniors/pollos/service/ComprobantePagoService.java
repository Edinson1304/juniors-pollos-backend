package com.juniors.pollos.service;

import com.juniors.pollos.dto.request.EmitirComprobanteRequest;
import com.juniors.pollos.dto.response.ComprobantePagoResponse;
import java.util.List;

public interface ComprobantePagoService {
    ComprobantePagoResponse emitirComprobante(EmitirComprobanteRequest request);
    ComprobantePagoResponse obtenerPorPedido(Integer idPedido);
    List<ComprobantePagoResponse> listarTodos();
}