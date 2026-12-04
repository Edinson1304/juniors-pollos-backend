package com.juniors.pollos.entity;

import com.juniors.pollos.entity.enums.*;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "pago")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Pago {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pago")
    private Integer idPago;

    @Enumerated(EnumType.STRING)
    @Column(name = "metodo_pago", nullable = false, columnDefinition = "ENUM('TARJETA','YAPE','PLIN','EFECTIVO')")
    private MetodoPago metodoPago;

    @Column(name = "fecha_hora")
    private LocalDateTime fechaHora;

    @Column(name = "monto", nullable = false, precision = 10, scale = 2)
    private BigDecimal monto;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_pago", columnDefinition = "ENUM('COMPLETADO','PENDIENTE','REEMBOLSADO')")
    private EstadoPago estadoPago = EstadoPago.COMPLETADO;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_pedido", nullable = false)
    private Pedido pedido;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cliente", nullable = false)
    private Cliente cliente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cajero")
    private Empleado cajero;

    @PrePersist
    public void prePersist() {
        if (this.fechaHora == null) this.fechaHora = LocalDateTime.now();
        if (this.estadoPago == null) this.estadoPago = EstadoPago.COMPLETADO;
    }
}