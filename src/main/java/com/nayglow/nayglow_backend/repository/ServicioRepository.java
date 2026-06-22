package com.nayglow.nayglow_backend.repository;

import com.nayglow.nayglow_backend.entity.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServicioRepository
extends JpaRepository<Servicio, Long> {

}