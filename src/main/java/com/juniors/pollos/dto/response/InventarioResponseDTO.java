package com.juniors.pollos.dto.response;
import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data @Builder
public class InventarioResponseDTO {
    private Integer idInventario;
    private BigDecimal stockActual;
    private BigDecimal stockMinimo;
    private Boolean alertaStockBajo;
    private LocalDateTime fActualizacion;
    private Integer idSede;
    private String nombreSede;
    private Integer idInsumo;
    private String nombreInsumo;
    private String unidadMedida;
    private Integer idEncargadoAlmacen;
    private String nombreEncargado;
}