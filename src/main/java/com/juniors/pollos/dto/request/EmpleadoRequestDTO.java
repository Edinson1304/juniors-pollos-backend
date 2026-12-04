package com.juniors.pollos.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class EmpleadoRequestDTO {
    @NotBlank(message = "Los nombres son obligatorios")
    private String nombres;

    @NotBlank(message = "Los apellidos son obligatorios")
    private String apellidos;

    @NotBlank(message = "El DNI es obligatorio")
    @Size(min = 8, max = 8, message = "El DNI debe tener 8 dígitos")
    private String dni;

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "Formato de correo inválido")
    private String correo;

    private String password; // En esta fase CRUD se guarda directo; luego se encriptará

    private Boolean activo = true;

    @NotNull(message = "Debe asignar un rol")
    private Integer idRol;

    @NotNull(message = "Debe asignar una sede")
    private Integer idSede;
}