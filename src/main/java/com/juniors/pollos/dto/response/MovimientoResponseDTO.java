package com.juniors.pollos.dto.response;
import com.juniors.pollos.entity.enums.TipoMovimiento;
import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data @Builder
public class MovimientoResponseDTO {
    private Integer idMovimiento;
    private TipoMovimiento tipoMovimiento;
    private BigDecimal cantidad;
    private LocalDateTime fechaMovimiento;
    private String observacion;
    private Integer idInventario;
    private String nombreInsumo;
    private String nombreEmpleado;
}