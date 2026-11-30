package com.programacion.avanzada.appasistenciaqr.model;

import java.util.List;
import java.util.Optional;

/**
 * Contrato de persistencia de usuarios (DIP).
 * Hoy: memoria. Fase final: BD / archivo. Sin cambiar GestorAcceso.
 */
public interface RepositorioUsuario {
    void guardar(Usuario usuario);
    Optional<Usuario> buscarPorCodigo(String codigo);
    List<Usuario> listarTodos();
    boolean existeCodigo(String codigo);
    boolean existeNombre(String nombre); 
}