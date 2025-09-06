package com.ejemplo.transporte.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "LOCAL_EQUIPAMENTO")
public class LocalEquipamento {
    @Id
    @Column(name = "LOC_ID")
    private Long id;

    @Column(name = "LEQ_NOME")
    private String nombre;

    @Column(name = "UBICACION")
    private String ubicacion;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }
}
