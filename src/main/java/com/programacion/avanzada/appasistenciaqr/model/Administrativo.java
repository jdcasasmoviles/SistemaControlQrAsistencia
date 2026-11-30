package com.programacion.avanzada.appasistenciaqr.model;

public class Administrativo extends Usuario {

    private String area;

    public Administrativo(String nombre, String codigo, String correo, String area) {
        super(nombre, codigo, correo);
        this.area = area;
    }

    @Override
    public void mostrarDatos() { }

    @Override
    public String getRol() { return "ADMINISTRATIVO"; }

    public String getArea() { return area; }
    public void setArea(String area) { this.area = area; }

    @Override
    public String toString() {
        return "[ADMINISTRATIVO] " + getNombre() + " | Código: " + getCodigo()
                + " | Área: " + area;
    }
}