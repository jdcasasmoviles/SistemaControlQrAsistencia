package com.programacion.avanzada.appasistenciaqr.model;

public interface ServicioAutenticacion {
    /** Devuelve la sesión si las credenciales son válidas, o null si no. */
    Sesion autenticar(String usuario, String clave);
}