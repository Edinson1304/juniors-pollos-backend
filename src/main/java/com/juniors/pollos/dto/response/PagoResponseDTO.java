package com.juniors.pollos.dto.response;
import com.juniors.pollos.entity.enums.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Data @Builder
public class PagoResponseDTO {
    private Integer idPago;
    private MetodoPago metodoPago;
    private LocalDateTime fechaHora;
    private BigDecimal monto;
    private EstadoPago estadoPago;
    private Integer idPedido;
    private Integer idCliente;
    private String nombreCliente;
}