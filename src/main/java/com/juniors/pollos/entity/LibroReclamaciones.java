package com.juniors.pollos.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "libro_reclamaciones")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class LibroReclamaciones {

    public enum TipoDocumento { DNI, CE, PASAPORTE, RUC }
    public enum TipoBien { PRODUCTO, SERVICIO }
    public enum TipoRegistro { RECLAMO, QUEJA }
    public enum EstadoReclamo { PENDIENTE, ATENDIDO }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_reclamo")
    private Integer idReclamo;

    @Column(name = "codigo_reclamo", nullable = false, unique = true, length = 20)
    private String codigoReclamo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_sede", nullable = false)
    private Sede sede;

    @Column(name = "nombres_apellidos", nullable = false, length = 150)
    private String nombresApellidos;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_documento", nullable = false)
    private TipoDocumento tipoDocumento;

    @Column(name = "numero_documento", nullable = false, length = 15)
    private String numeroDocumento;

    @Column(name = "telefono", nullable = false, length = 20)
    private String telefono;

    @Column(name = "correo", nullable = false, length = 100)
    private String correo;

    @Column(name = "domicilio", nullable = false, length = 200)
    private String domicilio;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_bien", nullable = false)
    private TipoBien tipoBien;

    @Column(name = "monto_reclamado", precision = 10, scale = 2)
    private BigDecimal montoReclamado;

    @Column(name = "descripcion_bien", nullable = false, length = 255)
    private String descripcionBien;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_registro", nullable = false)
    private TipoRegistro tipoRegistro;

    @Column(name = "detalle", nullable = false, columnDefinition = "TEXT")
    private String detalle;

    @Column(name = "pedido_consumidor", nullable = false, columnDefinition = "TEXT")
    private String pedidoConsumidor;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado")
    @Builder.Default
    private EstadoReclamo estado = EstadoReclamo.PENDIENTE;

    @Column(name = "respuesta_empresa", columnDefinition = "TEXT")
    private String respuestaEmpresa;

    @Column(name = "fecha_registro")
    private LocalDateTime fechaRegistro;

    @Column(name = "fecha_respuesta")
    private LocalDateTime fechaRespuesta;

    @PrePersist
    public void prePersist() {
        if (this.fechaRegistro == null) this.fechaRegistro = LocalDateTime.now();
        if (this.estado == null) this.estado = EstadoReclamo.PENDIENTE;
    }
}