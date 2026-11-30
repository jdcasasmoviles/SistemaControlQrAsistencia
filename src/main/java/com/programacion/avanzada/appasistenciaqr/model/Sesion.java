package com.programacion.avanzada.appasistenciaqr.model;

public class Sesion {
    private final String usuario;
    private final String rol;

    public Sesion(String usuario, String rol) {
        this.usuario = usuario;
        this.rol = rol;
    }

    public String getUsuario() { return usuario; }
    public String getRol()     { return rol; }
}