package com.juniors.pollos.dto.response;
import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;

@Data @Builder
public class PlatilloInsumoResponseDTO {
    private Integer idPlatilloInsumo;
    private Integer idPlatillo;
    private String nombrePlatillo;
    private Integer idInsumo;
    private String nombreInsumo;
    private String unidadMedida;
    private BigDecimal cantidadRequerida;
}