package com.juniors.pollos.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "comprobante_pago")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ComprobantePago {

    public enum TipoComprobante {
        BOLETA,
        FACTURA
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_comprobante")
    private Integer idComprobante;

    @JsonIgnore
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_pedido", nullable = false, unique = true)
    private Pedido pedido;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_comprobante", nullable = false)
    private TipoComprobante tipoComprobante;

    @Column(name = "serie", nullable = false, length = 10)
    private String serie;

    @Column(name = "correlativo", nullable = false)
    private Integer correlativo;

    @Column(name = "ruc_cliente", length = 11)
    private String rucCliente;

    @Column(name = "razon_social_cliente", length = 150)
    private String razonSocialCliente;

    @Column(name = "direccion_fiscal", length = 200)
    private String direccionFiscal;

    @Column(name = "op_gravada", nullable = false, precision = 10, scale = 2)
    private BigDecimal opGravada;

    @Column(name = "igv", nullable = false, precision = 10, scale = 2)
    private BigDecimal igv;

    @Column(name = "importe_total", nullable = false, precision = 10, scale = 2)
    private BigDecimal importeTotal;

    @Column(name = "fecha_emision")
    private LocalDateTime fechaEmision;

    @PrePersist
    public void prePersist() {
        if (this.fechaEmision == null) this.fechaEmision = LocalDateTime.now();
    }

    // Expone el ID del pedido en el JSON sin serializar toda la entidad lazy
    public Integer getIdPedido() {
        return pedido != null ? pedido.getIdPedido() : null;
    }
}