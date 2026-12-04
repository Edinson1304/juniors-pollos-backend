package com.juniors.pollos.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "platillo_insumo")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PlatilloInsumo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_platillo_insumo")
    private Integer idPlatilloInsumo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_platillo", nullable = false)
    private Platillo platillo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_insumo", nullable = false)
    private Insumo insumo;

    @Column(name = "cantidad_requerida", nullable = false, precision = 10, scale = 3)
    private BigDecimal cantidadRequerida;
}