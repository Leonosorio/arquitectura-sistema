package com.ejemplo.transporte.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "TRANSACAOUSOVALIDA")
public class UsoTransaccion {
    @Id
    @Column(name = "TVA_ID")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CAR_ID")
    private Tarjeta tarjeta;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ROT_ID")
    private Rota rota;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "LOC_ID")
    private LocalEquipamento localEquipamento;

    @Column(name = "TVA_DTA_CONTABILIZACAO")
    private Instant fechaContabilizacion;

    @Column(name = "TVA_VALOR")
    private BigDecimal valor;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Tarjeta getTarjeta() { return tarjeta; }
    public void setTarjeta(Tarjeta tarjeta) { this.tarjeta = tarjeta; }
    public Rota getRota() { return rota; }
    public void setRota(Rota rota) { this.rota = rota; }
    public LocalEquipamento getLocalEquipamento() { return localEquipamento; }
    public void setLocalEquipamento(LocalEquipamento localEquipamento) { this.localEquipamento = localEquipamento; }
    public Instant getFechaContabilizacion() { return fechaContabilizacion; }
    public void setFechaContabilizacion(Instant fechaContabilizacion) { this.fechaContabilizacion = fechaContabilizacion; }
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal valor) { this.valor = valor; }
}
