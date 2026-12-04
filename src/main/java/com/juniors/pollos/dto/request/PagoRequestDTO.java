package com.juniors.pollos.dto.request;
import com.juniors.pollos.entity.enums.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;
@Data
public class PagoRequestDTO {
    @NotNull private MetodoPago metodoPago;
    @NotNull @DecimalMin("0.10") private BigDecimal monto;
    private EstadoPago estadoPago = EstadoPago.COMPLETADO;
    @NotNull private Integer idPedido;
    @NotNull private Integer idCliente;
    private Integer idCajero;
}