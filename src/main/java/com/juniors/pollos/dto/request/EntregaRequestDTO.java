package com.juniors.pollos.dto.request;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
@Data
public class EntregaRequestDTO {
    @NotNull private Integer idPedido;
    @NotNull private Integer idRepartidor;
}