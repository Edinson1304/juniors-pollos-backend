package com.juniors.pollos.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "parametro")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Parametro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_parametro")
    private Integer idParametro;

    @Column(name = "clave", nullable = false, unique = true, length = 50)
    private String clave;

    @Column(name = "valor", nullable = false, length = 100)
    private String valor;

    @Column(name = "descripcion", length = 255)
    private String descripcion;
}