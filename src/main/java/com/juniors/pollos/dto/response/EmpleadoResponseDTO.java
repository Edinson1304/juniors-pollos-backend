package com.juniors.pollos.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EmpleadoResponseDTO {
    private Integer idEmpleado;
    private String nombres;
    private String apellidos;
    private String dni;
    private String correo;
    private Boolean activo;
    private String imagenUrl;
    private Integer idRol;
    private String nombreRol;
    private Integer idSede;
    private String nombreSede;
}