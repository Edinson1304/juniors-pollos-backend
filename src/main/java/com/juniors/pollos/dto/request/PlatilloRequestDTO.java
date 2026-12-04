package com.juniors.pollos.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class PlatilloRequestDTO {

    @NotBlank(message = "El nombre del platillo es obligatorio")
    private String nombre;

    private String descripcion;

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.10", message = "El precio debe ser mayor a 0")
    private BigDecimal precio;

    private Boolean disponibilidad = true;

    @NotNull(message = "Debe asignar una categoría")
    private Integer idCategoria;

    private Integer idPromocion;
}