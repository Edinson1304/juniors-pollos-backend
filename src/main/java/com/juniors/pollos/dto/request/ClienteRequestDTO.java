package com.juniors.pollos.dto.request;

import com.juniors.pollos.entity.enums.ProveedorAuth;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ClienteRequestDTO {
    @NotBlank(message = "Los nombres son obligatorios")
    private String nombres;

    @NotBlank(message = "Los apellidos son obligatorios")
    private String apellidos;

    private String telefono;

    @NotBlank(message = "El correo Gmail es obligatorio")
    @Email(message = "Formato de correo inválido")
    private String gmail;

    private String direccion;
    private String password;
    private ProveedorAuth proveedorAuth = ProveedorAuth.LOCAL;
    private String googleId;
}