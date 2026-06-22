package com.nayglow.nayglow_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name="reservas")

public class Reserva {

@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)

private Long id;

private String fecha;

private String estado;

@ManyToOne
@JoinColumn(name="usuario_id")

private Usuario usuario;

@ManyToOne
@JoinColumn(name="servicio_id")

private Servicio servicio;

public Reserva(){}

// GETTERS

public Long getId(){
return id;
}

public String getFecha(){
return fecha;
}

public String getEstado(){
return estado;
}

public Usuario getUsuario(){
return usuario;
}

public Servicio getServicio(){
return servicio;
}

// SETTERS

public void setId(Long id){
this.id=id;
}

public void setFecha(String fecha){
this.fecha=fecha;
}

public void setEstado(String estado){
this.estado=estado;
}

public void setUsuario(Usuario usuario){
this.usuario=usuario;
}

public void setServicio(Servicio servicio){
this.servicio=servicio;
}

}