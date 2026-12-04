package com.juniors.pollos.dto.response;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ParametroResponse {
    private Integer idParametro;
    private String clave;
    private String valor;
    private String descripcion;
}