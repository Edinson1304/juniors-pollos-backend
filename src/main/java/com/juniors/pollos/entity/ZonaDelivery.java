package com.juniors.pollos.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "zona_delivery")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ZonaDelivery {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_zona")
    private Integer idZona;

    @Column(name = "nombre_zona", nullable = false, length = 100)
    private String nombreZona;

    @Column(name = "costo_envio", nullable = false, precision = 6, scale = 2)
    private BigDecimal costoEnvio;

    @Column(name = "activa")
    private Boolean activa = true;
}