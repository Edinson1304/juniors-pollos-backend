package com.juniors.pollos.entity;

import com.juniors.pollos.entity.enums.EstadoEntrega;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "entrega")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Entrega {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_entrega")
    private Integer idEntrega;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_entrega", columnDefinition = "ENUM('ASIGNADO','EN_CAMINO','ENTREGADO','NO_ENTREGADO')")
    private EstadoEntrega estadoEntrega = EstadoEntrega.ASIGNADO;

    @Column(name = "fecha_hora_entrega")
    private LocalDateTime fechaHoraEntrega;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_pedido", nullable = false, unique = true)
    private Pedido pedido;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_repartidor", nullable = false)
    private Empleado repartidor;

    @Column(name = "latitud_actual")
    private Double latitudActual;

    @Column(name = "longitud_actual")
    private Double longitudActual;
}