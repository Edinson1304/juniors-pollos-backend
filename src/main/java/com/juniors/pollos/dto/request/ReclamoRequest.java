package com.juniors.pollos.dto.request;

import lombok.*;
import java.math.BigDecimal;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ReclamoRequest {
    private Integer idSede;
    private String nombresApellidos;
    private String tipoDocumento;     // DNI, CE, PASAPORTE, RUC
    private String numeroDocumento;
    private String telefono;
    private String correo;
    private String domicilio;
    private String tipoBien;          // PRODUCTO, SERVICIO
    private BigDecimal montoReclamado;
    private String descripcionBien;
    private String tipoRegistro;      // RECLAMO, QUEJA
    private String detalle;
    private String pedidoConsumidor;
}