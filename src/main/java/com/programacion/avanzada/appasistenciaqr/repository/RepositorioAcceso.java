package com.programacion.avanzada.appasistenciaqr.repository;

import com.programacion.avanzada.appasistenciaqr.model.Acceso;
import java.util.List;

public interface RepositorioAcceso {
    void guardar(Acceso acceso);
    List<Acceso> listarTodos();
    int total();
    boolean existeAccesoEnFecha(String codigoUsuario, String fecha); 
}