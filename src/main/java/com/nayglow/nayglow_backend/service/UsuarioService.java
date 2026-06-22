package com.nayglow.nayglow_backend.service;

import com.nayglow.nayglow_backend.entity.Usuario;
import com.nayglow.nayglow_backend.repository.UsuarioRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public List<Usuario> listar() {
        return repository.findAll();
    }

    public Optional<Usuario> obtenerPorId(Long id) {
        return repository.findById(id);
    }

    public Usuario guardar(Usuario usuario) {
        return repository.save(usuario);
    }

    public Optional<Usuario> login(String correo) {
        return repository.findByCorreo(correo);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}