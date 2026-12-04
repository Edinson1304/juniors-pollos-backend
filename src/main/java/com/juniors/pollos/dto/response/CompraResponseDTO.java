package com.juniors.pollos.dto.response;
import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data @Builder
public class CompraResponseDTO {
    private Integer idCompra;
    private LocalDateTime fechaCompra;
    private BigDecimal totalCompra;
    private Integer idProveedor;
    private String razonSocialProveedor;
    private Integer idResponsableCompra;
    private String nombreResponsable;
    private List<DetalleItemResponse> detalles;

    @Data @Builder
    public static class DetalleItemResponse {
        private Integer idDetalleCompra;
        private Integer idInsumo;
        private String nombreInsumo;
        private BigDecimal cantidad;
        private BigDecimal subtotal;
    }
}