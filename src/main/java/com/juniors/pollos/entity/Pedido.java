package com.juniors.pollos.entity;

import com.juniors.pollos.entity.enums.*;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Entity
@Table(name = "pedido")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pedido")
    private Integer idPedido;

    @Column(name = "fecha_pedido")
    private LocalDateTime fechaPedido;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_entrega", nullable = false, columnDefinition = "ENUM('DELIVERY','RECOJO_TIENDA','SALON')")
    private TipoEntrega tipoEntrega;

    @Column(name = "monto_total", nullable = false, precision = 10, scale = 2)
    private BigDecimal montoTotal;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", columnDefinition = "ENUM('PENDIENTE','EN_PREPARACION','LISTO','ENTREGADO','ANULADO')")
    private EstadoPedido estado = EstadoPedido.PENDIENTE;

    @Column(name = "notas_especiales", length = 255)
    private String notasEspeciales;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cliente", nullable = false)
    private Cliente cliente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_sede", nullable = false)
    private Sede sede;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_zona")
    private ZonaDelivery zona;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_mesero")
    private Empleado mesero;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cocinero")
    private Empleado cocinero;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<DetallePedido> detalles = new ArrayList<>();

    @PrePersist
    public void prePersist() {
        if (this.fechaPedido == null) this.fechaPedido = LocalDateTime.now();
        if (this.estado == null) this.estado = EstadoPedido.PENDIENTE;
    }
}