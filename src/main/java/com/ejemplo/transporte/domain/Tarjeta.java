package com.ejemplo.transporte.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "TARJETA")
public class Tarjeta {
    @Id
    @Column(name = "CAR_ID")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PER_ID")
    private Perfil perfil;

    @Column(name = "ESTADO")
    private String estado;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Perfil getPerfil() { return perfil; }
    public void setPerfil(Perfil perfil) { this.perfil = perfil; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
