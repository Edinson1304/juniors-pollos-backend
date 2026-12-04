package com.juniors.pollos.dto.request;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ProveedorRequestDTO {
    @NotBlank @Size(min = 11, max = 11, message = "El RUC debe tener 11 dígitos")
    private String ruc;
    @NotBlank private String razonSocial;
    @NotBlank private String telefono;
}