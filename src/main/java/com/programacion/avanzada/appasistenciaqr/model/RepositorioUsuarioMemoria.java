package com.programacion.avanzada.appasistenciaqr.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RepositorioUsuarioMemoria implements RepositorioUsuario {

    private final List<Usuario> usuarios = new ArrayList<>();

    @Override
    public void guardar(Usuario usuario) {
        usuarios.add(usuario);
    }

    @Override
    public Optional<Usuario> buscarPorCodigo(String codigo) {
        return usuarios.stream()
                .filter(u -> u.getCodigo().equalsIgnoreCase(codigo))
                .findFirst();
    }

    @Override
    public List<Usuario> listarTodos() {
        return new ArrayList<>(usuarios); // copia defensiva
    }

    @Override
    public boolean existeCodigo(String codigo) {
        return usuarios.stream()
                .anyMatch(u -> u.getCodigo().equalsIgnoreCase(codigo));
    }
}