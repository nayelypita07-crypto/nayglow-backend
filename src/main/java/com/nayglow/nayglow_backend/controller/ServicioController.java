package com.nayglow.nayglow_backend.controller;

import com.nayglow.nayglow_backend.entity.Servicio;
import com.nayglow.nayglow_backend.service.ServicioService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/servicios")

public class ServicioController {

private final ServicioService service;

public ServicioController(
ServicioService service
){
this.service=service;
}

@GetMapping
public List<Servicio> listar(){

return service.obtenerTodos();

}

@GetMapping("/{id}")
public Servicio buscar(

@PathVariable
Long id

){

return service
.obtenerPorId(id)
.orElseThrow();

}

@PostMapping
public Servicio crear(

@RequestBody
Servicio servicio

){

return service.guardar(
servicio
);

}

@PutMapping("/{id}")
public Servicio actualizar(

@PathVariable
Long id,

@RequestBody
Servicio servicio

){

return service.actualizar(
id,
servicio
);

}

@DeleteMapping("/{id}")
public void eliminar(

@PathVariable
Long id

){

service.eliminar(
id
);

}

}