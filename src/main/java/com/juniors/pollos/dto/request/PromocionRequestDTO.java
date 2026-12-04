package com.juniors.pollos.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class PromocionRequestDTO {

    @NotBlank(message = "El nombre de la promoción es obligatorio")
    @Size(max = 100, message = "Máximo 100 caracteres")
    private String nomPromocion;

    @NotNull(message = "El porcentaje de descuento es obligatorio")
    @DecimalMin(value = "1.00", message = "El descuento mínimo es 1%")
    @DecimalMax(value = "100.00", message = "El descuento máximo es 100%")
    private BigDecimal descuento;

    @NotNull(message = "La fecha de inicio es obligatoria")
    private LocalDate fInicio;

    @NotNull(message = "La fecha de fin es obligatoria")
    private LocalDate fFin;
}