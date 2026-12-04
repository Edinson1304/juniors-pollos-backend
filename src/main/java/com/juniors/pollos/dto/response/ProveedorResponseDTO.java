package com.juniors.pollos.dto.response;
import lombok.Builder;
import lombok.Data;

@Data @Builder
public class ProveedorResponseDTO {
    private Integer idProveedor;
    private String ruc;
    private String razonSocial;
    private String telefono;
}