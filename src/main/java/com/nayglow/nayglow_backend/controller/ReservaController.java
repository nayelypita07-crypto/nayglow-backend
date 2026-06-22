package com.nayglow.nayglow_backend.controller;

import com.nayglow.nayglow_backend.entity.Reserva;
import com.nayglow.nayglow_backend.service.ReservaService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservas")

public class ReservaController {

private final ReservaService service;

public ReservaController(
ReservaService service
){
this.service=service;
}

@GetMapping

public List<Reserva> listar(){

return service.obtenerTodas();

}

@GetMapping("/{id}")

public Reserva buscar(

@PathVariable
Long id

){

return service
.obtenerPorId(id)
.orElseThrow();

}

@PostMapping

public Reserva crear(

@RequestBody
Reserva reserva

){

return service.guardar(
reserva
);

}

@PutMapping("/{id}")

public Reserva actualizar(

@PathVariable
Long id,

@RequestBody
Reserva reserva

){

return service.actualizar(
id,
reserva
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