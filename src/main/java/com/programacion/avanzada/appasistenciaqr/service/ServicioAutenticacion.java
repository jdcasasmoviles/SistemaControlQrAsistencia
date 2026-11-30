package com.programacion.avanzada.appasistenciaqr.service;

import com.programacion.avanzada.appasistenciaqr.model.Sesion;

public interface ServicioAutenticacion {
    /** Devuelve la sesión si las credenciales son válidas, o null si no. */
    Sesion autenticar(String usuario, String clave);
}