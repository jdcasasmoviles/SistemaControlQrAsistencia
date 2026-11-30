package com.programacion.avanzada.appasistenciaqr.model;


public class Docente extends Usuario {

    private String departamento;

    public Docente(String nombre, String codigo, String correo, String departamento) {
        super(nombre, codigo, correo);
        this.departamento = departamento;
    }

    @Override
    public void mostrarDatos() { /* presentación delegada a toString() */ }

    @Override
    public String getRol() { return "DOCENTE"; }

    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }

    @Override
    public String toString() {
        return "[DOCENTE] " + getNombre() + " | Código: " + getCodigo()
                + " | Departamento: " + departamento;
    }
}