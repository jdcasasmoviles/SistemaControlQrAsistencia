package com.programacion.avanzada.appasistenciaqr.model;

import java.util.List;

public interface RepositorioAcceso {
    void guardar(Acceso acceso);
    List<Acceso> listarTodos();
    int total();
    boolean existeAccesoEnFecha(String codigoUsuario, String fecha); 
}