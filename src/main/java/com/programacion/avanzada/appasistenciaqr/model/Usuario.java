package com.programacion.avanzada.appasistenciaqr.model;

/**
 * Clase abstracta base. Encapsula los datos comunes de todo usuario. Aplica:
 * Encapsulamiento, Herencia (base), Polimorfismo (mostrarDatos).
 */
public abstract class Usuario {

    private String nombre;
    private String codigo;
    private String correo;
    private String codigoQR;

    public Usuario(String nombre, String codigo, String correo) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.correo = correo;
    }

    /**
     * Método abstracto: cada subclase define cómo se presenta.
     */
    public abstract void mostrarDatos();

    /**
     * Devuelve el rol del usuario: "ESTUDIANTE", "DOCENTE", "ADMINISTRATIVO".
     */
    public abstract String getRol();

    // Getters / Setters (encapsulamiento)
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getCodigoQR() {
        return codigoQR;
    }

    public void setCodigoQR(String codigoQR) {
        this.codigoQR = codigoQR;
    }
}
