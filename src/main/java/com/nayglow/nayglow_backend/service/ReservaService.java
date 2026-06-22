package com.nayglow.nayglow_backend.service;

import com.nayglow.nayglow_backend.entity.Reserva;
import com.nayglow.nayglow_backend.repository.ReservaRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class ReservaService {

private final ReservaRepository repository;

public ReservaService(
ReservaRepository repository
){
this.repository=repository;
}

public List<Reserva> obtenerTodas(){

return repository.findAll();

}

public Optional<Reserva> obtenerPorId(
Long id
){

return repository.findById(id);

}

public Reserva guardar(
Reserva reserva
){

return repository.save(
reserva
);

}

public Reserva actualizar(
Long id,
Reserva nueva
){

Reserva actual=
repository
.findById(id)
.orElseThrow();

actual.setFecha(
nueva.getFecha()
);

actual.setEstado(
nueva.getEstado()
);

actual.setUsuario(
nueva.getUsuario()
);

actual.setServicio(
nueva.getServicio()
);

return repository.save(
actual
);

}

public void eliminar(
Long id
){

repository.deleteById(
id
);

}

}