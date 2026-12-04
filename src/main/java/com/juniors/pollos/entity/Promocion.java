package com.juniors.pollos.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "promocion")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Promocion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_promocion")
    private Integer idPromocion;

    @Column(name = "nom_promocion", nullable = false, length = 100)
    private String nomPromocion;

    @Column(name = "descuento", nullable = false, precision = 5, scale = 2)
    private BigDecimal descuento;

    @Column(name = "f_inicio", nullable = false)
    private LocalDate fInicio;

    @Column(name = "f_fin", nullable = false)
    private LocalDate fFin;

    public boolean estaVigente() {
        LocalDate hoy = LocalDate.now();
        return (fInicio != null && fFin != null) && (!hoy.isBefore(fInicio) && !hoy.isAfter(fFin));
    }
}