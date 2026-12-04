package com.juniors.pollos.dto.response;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ReclamoResponse {
    private Integer idReclamo;
    private String codigoReclamo;
    private Integer idSede;
    private String nombreSede;
    private String nombresApellidos;
    private String tipoDocumento;
    private String numeroDocumento;
    private String telefono;
    private String correo;
    private String domicilio;
    private String tipoBien;
    private BigDecimal montoReclamado;
    private String descripcionBien;
    private String tipoRegistro;
    private String detalle;
    private String pedidoConsumidor;
    private String estado;
    private String respuestaEmpresa;
    private LocalDateTime fechaRegistro;
    private LocalDateTime fechaRespuesta;
}