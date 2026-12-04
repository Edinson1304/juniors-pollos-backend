package com.juniors.pollos.dto.request;
import com.juniors.pollos.entity.enums.TipoMovimiento;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class MovimientoRequestDTO {
    @NotNull private TipoMovimiento tipoMovimiento;
    @NotNull @DecimalMin("0.01") private BigDecimal cantidad;
    private String observacion;
    @NotNull private Integer idInventario;
    @NotNull private Integer idEmpleado;
}