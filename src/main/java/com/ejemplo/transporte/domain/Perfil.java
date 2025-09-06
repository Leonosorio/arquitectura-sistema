package com.ejemplo.transporte.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "PERFIL")
public class Perfil {
    @Id
    @Column(name = "PER_ID")
    private Long id;

    @Column(name = "PER_DESC", nullable = false)
    private String descripcion;

    @Column(name = "EMAIL")
    private String email;

    @Column(name = "ESTADO")
    private String estado;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
