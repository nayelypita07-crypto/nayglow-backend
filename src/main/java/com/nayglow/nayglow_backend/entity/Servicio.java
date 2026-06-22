package com.nayglow.nayglow_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name="servicios")

public class Servicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    private String descripcion;

    private String imagen;

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getImagen() {
        return imagen;
    }

    public void setId(Long id) {
        this.id=id;
    }

    public void setNombre(String nombre) {
        this.nombre=nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion=descripcion;
    }

    public void setImagen(String imagen) {
        this.imagen=imagen;
    }

}