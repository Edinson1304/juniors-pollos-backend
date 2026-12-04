package com.juniors.pollos.dto.request;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class InventarioRequestDTO {
    @NotNull private BigDecimal stockActual;
    @NotNull private BigDecimal stockMinimo;
    @NotNull private Integer idSede;
    @NotNull private Integer idInsumo;
    @NotNull private Integer idEncargadoAlmacen;
}