package com.juniors.pollos.dto.response;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ComprobantePagoResponse {
    private Integer idComprobante;
    private Integer idPedido;
    private String tipoComprobante;
    private String serie;
    private Integer correlativo;
    private String numeroCompleto; // Ej: "B001-000001" o "F001-000001"
    private String rucCliente;
    private String razonSocialCliente;
    private String direccionFiscal;
    private BigDecimal opGravada;
    private BigDecimal igv;
    private BigDecimal importeTotal;
    private LocalDateTime fechaEmision;
}