package com.juniors.pollos.entity;

import com.juniors.pollos.entity.enums.ProveedorAuth;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "cliente")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cliente")
    private Integer idCliente;

    @Column(name = "nombres", nullable = false, length = 100)
    private String nombres;

    @Column(name = "apellidos", nullable = false, length = 100)
    private String apellidos;

    @Column(name = "telefono", length = 15)
    private String telefono;

    @Column(name = "gmail", nullable = false, unique = true, length = 100)
    private String gmail;

    @Column(name = "direccion", length = 200)
    private String direccion;

    @Column(name = "password", length = 255)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(name = "proveedor_auth", columnDefinition = "ENUM('LOCAL', 'GOOGLE')")
    private ProveedorAuth proveedorAuth = ProveedorAuth.LOCAL;

    @Column(name = "google_id", unique = true, length = 255)
    private String googleId;

    @Column(name = "imagen_url", length = 255)
    private String imagenUrl;
}