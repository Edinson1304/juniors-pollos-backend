package com.juniors.pollos.dto.response;
import com.juniors.pollos.entity.enums.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
@Data @Builder
public class PedidoResponseDTO {
    private Integer idPedido;
    private LocalDateTime fechaPedido;
    private TipoEntrega tipoEntrega;
    private BigDecimal montoTotal;
    private EstadoPedido estado;
    private String notasEspeciales;
    private Integer idCliente;
    private String nombreCliente;
    private Integer idSede;
    private String nombreSede;
    private Integer idZona;
    private String nombreZona;
    private BigDecimal costoEnvio;
    private List<DetalleItemResponse> detalles;

    @Data @Builder
    public static class DetalleItemResponse {
        private Integer idDetallePedido;
        private Integer idPlatillo;
        private String nombrePlatillo;
        private Integer cantidad;
        private BigDecimal pUnitario;
        private BigDecimal subtotal;
    }
}