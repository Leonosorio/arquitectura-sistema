package com.ejemplo.transporte.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "ROTA")
public class Rota {
    @Id
    @Column(name = "ROT_ID")
    private Long id;

    @Column(name = "ROT_NOME")
    private String nombre;

    @Column(name = "ACTIVO")
    private String activo;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getActivo() { return activo; }
    public void setActivo(String activo) { this.activo = activo; }
}
