package com.juniors.pollos.dto.request;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;
@Data
public class ZonaDeliveryRequestDTO {
    @NotBlank private String nombreZona;
    @NotNull @DecimalMin("0.00") private BigDecimal costoEnvio;
    private Boolean activa = true;
}