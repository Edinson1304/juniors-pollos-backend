package com.juniors.pollos.dto.response;

import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Builder
public class PlatilloResponseDTO {
    private Integer idPlatillo;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private BigDecimal precioConDescuento;
    private String imagenUrl;
    private Boolean disponibilidad;
    private Integer idCategoria;
    private String nombreCategoria;
    private Integer idPromocion;
    private String nomPromocion;
}