package com.juniors.pollos.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RolResponseDTO {
    private Integer idRol;
    private String nombreRol;
}