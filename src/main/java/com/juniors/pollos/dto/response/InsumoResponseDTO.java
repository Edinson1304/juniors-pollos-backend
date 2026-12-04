package com.juniors.pollos.dto.response;
import lombok.Builder;
import lombok.Data;

@Data @Builder
public class InsumoResponseDTO {
    private Integer idInsumo;
    private String nombre;
    private String unidadMedida;
    private String imagenUrl;
}