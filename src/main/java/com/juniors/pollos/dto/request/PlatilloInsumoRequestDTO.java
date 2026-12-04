package com.juniors.pollos.dto.request;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class PlatilloInsumoRequestDTO {
    @NotNull private Integer idPlatillo;
    @NotNull private Integer idInsumo;
    @NotNull @DecimalMin("0.001") private BigDecimal cantidadRequerida;
}