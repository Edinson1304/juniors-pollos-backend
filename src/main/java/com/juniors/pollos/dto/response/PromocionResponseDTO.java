package com.juniors.pollos.dto.response;

import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
public class PromocionResponseDTO {
    private Integer idPromocion;
    private String nomPromocion;
    private BigDecimal descuento;
    private LocalDate fInicio;
    private LocalDate fFin;
    private Boolean vigente;
}