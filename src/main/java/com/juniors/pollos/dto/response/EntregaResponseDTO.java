package com.juniors.pollos.dto.response;
import com.juniors.pollos.entity.enums.EstadoEntrega;
import lombok.*;
import java.time.LocalDateTime;
@Data @Builder
public class EntregaResponseDTO {
    private Integer idEntrega;
    private EstadoEntrega estadoEntrega;
    private LocalDateTime fechaHoraEntrega;
    private Integer idPedido;
    private String direccionCliente;
    private Integer idRepartidor;
    private String nombreRepartidor;
    private Double latitudActual;
    private Double longitudActual;
}