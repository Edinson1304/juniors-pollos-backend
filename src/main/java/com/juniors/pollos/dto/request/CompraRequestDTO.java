package com.juniors.pollos.dto.request;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class CompraRequestDTO {
    @NotNull private Integer idProveedor;
    @NotNull private Integer idResponsableCompra;
    @NotNull private Integer idSede; // Para sumar el stock al inventario de esa sede
    @NotEmpty private List<DetalleCompraItemDTO> detalles;

    @Data
    public static class DetalleCompraItemDTO {
        @NotNull private Integer idInsumo;
        @NotNull @DecimalMin("0.01") private BigDecimal cantidad;
        @NotNull @DecimalMin("0.01") private BigDecimal subtotal;
    }
}