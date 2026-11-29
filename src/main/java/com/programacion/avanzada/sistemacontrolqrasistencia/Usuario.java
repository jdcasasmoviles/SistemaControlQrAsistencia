package com.programacion.avanzada.sistemacontrolqrasistencia;

public abstract class Usuario {
    // Encapsulamiento: atributos privados
    private String nombre;
    private String codigo;
    private String correo;

    public Usuario(String nombre, String codigo, String correo) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.correo = correo;
    }

    // Método abstracto que será implementado por las subclases (Polimorfismo)
    public abstract void mostrarDatos();

    // Getters y Setters (Encapsulamiento)
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
}
