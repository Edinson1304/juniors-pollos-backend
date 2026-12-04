package com.juniors.pollos.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SedeRequestDTO {
    @NotBlank(message = "El nombre de la sede es obligatorio")
    private String nombre;
    @NotBlank(message = "La dirección es obligatoria")
    private String direccion;
    private Boolean tiendaAbierta = true;
}