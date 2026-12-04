package com.juniors.pollos.dto.response;
import lombok.*;
import java.math.BigDecimal;
@Data @Builder
public class ZonaDeliveryResponseDTO {
    private Integer idZona;
    private String nombreZona;
    private BigDecimal costoEnvio;
    private Boolean activa;
}