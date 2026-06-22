package com.nayglow.nayglow_backend.service;

import com.nayglow.nayglow_backend.entity.Servicio;
import com.nayglow.nayglow_backend.repository.ServicioRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServicioService {

private final ServicioRepository repository;

public ServicioService(
ServicioRepository repository
){
this.repository=repository;
}

public List<Servicio> obtenerTodos(){
return repository.findAll();
}

public Optional<Servicio> obtenerPorId(
Long id
){
return repository.findById(id);
}

public Servicio guardar(
Servicio servicio
){
return repository.save(servicio);
}

public Servicio actualizar(
Long id,
Servicio nuevo
){

Servicio actual=
repository.findById(id)
.orElseThrow();

actual.setNombre(
nuevo.getNombre()
);

actual.setDescripcion(
nuevo.getDescripcion()
);

actual.setImagen(
nuevo.getImagen()
);

return repository.save(
actual
);

}

public void eliminar(
Long id
){
repository.deleteById(id);
}

}