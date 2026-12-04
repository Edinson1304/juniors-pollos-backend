package com.juniors.pollos.dto.response;

import com.juniors.pollos.entity.enums.ProveedorAuth;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ClienteResponseDTO {
    private Integer idCliente;
    private String nombres;
    private String apellidos;
    private String telefono;
    private String gmail;
    private String direccion;
    private ProveedorAuth proveedorAuth;
    private String imagenUrl;
}