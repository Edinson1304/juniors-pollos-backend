package com.juniors.pollos.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "categoria_platillo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoriaPlatillo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_categoria")
    private Integer idCategoria;

    @Column(name = "nombre_categoria", nullable = false, length = 60)
    private String nombreCategoria;

    @Column(name = "activo", nullable = false)
    private Boolean activo = true;
}