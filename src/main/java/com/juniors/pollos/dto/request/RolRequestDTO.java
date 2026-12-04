package com.juniors.pollos.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RolRequestDTO {
    @NotBlank(message = "El nombre del rol es obligatorio")
    private String nombreRol;
}