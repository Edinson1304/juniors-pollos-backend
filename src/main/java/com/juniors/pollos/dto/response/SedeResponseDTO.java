package com.juniors.pollos.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SedeResponseDTO {
    private Integer idSede;
    private String nombre;
    private String direccion;
    private Boolean tiendaAbierta;
}