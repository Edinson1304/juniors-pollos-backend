package com.juniors.pollos.dto.request;
import com.juniors.pollos.entity.enums.TipoEntrega;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.util.List;
@Data
public class PedidoRequestDTO {
    @NotNull private TipoEntrega tipoEntrega;
    private String notasEspeciales;
    @NotNull private Integer idCliente;
    @NotNull private Integer idSede;
    private Integer idZona;
    private Integer idMesero;
    @NotEmpty private List<DetallePedidoItemDTO> detalles;

    @Data
    public static class DetallePedidoItemDTO {
        @NotNull private Integer idPlatillo;
        @NotNull @Min(1) private Integer cantidad;
    }
}