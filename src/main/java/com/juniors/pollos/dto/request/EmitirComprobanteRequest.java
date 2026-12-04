package com.juniors.pollos.dto.request;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class EmitirComprobanteRequest {
    private Integer idPedido;
    private String tipoComprobante; // "BOLETA" o "FACTURA"
    private String rucCliente;
    private String razonSocialCliente;
    private String direccionFiscal;
}