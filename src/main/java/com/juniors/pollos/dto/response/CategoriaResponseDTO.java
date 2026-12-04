package com.juniors.pollos.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CategoriaResponseDTO {
    private Integer idCategoria;
    private String nombreCategoria;
    private Boolean activo;
}