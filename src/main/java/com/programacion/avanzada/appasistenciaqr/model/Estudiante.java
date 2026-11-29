package com.programacion.avanzada.appasistenciaqr.model;

public class Estudiante extends Usuario {

    private String carrera;
    private int ciclo;

    public Estudiante(String nombre, String codigo, String correo,
                      String carrera, int ciclo) {
        super(nombre, codigo, correo);
        this.carrera = carrera;
        this.ciclo = ciclo;
    }

    @Override
    public void mostrarDatos() {
        // Sin prints: solo describe. La Vista decide si lo muestra.
    }

    @Override
    public String getRol() { return "ESTUDIANTE"; }

    public String getCarrera() { return carrera; }
    public void setCarrera(String carrera) { this.carrera = carrera; }

    public int getCiclo() { return ciclo; }
    public void setCiclo(int ciclo) { this.ciclo = ciclo; }

    @Override
    public String toString() {
        return "[ESTUDIANTE] " + getNombre() + " | Código: " + getCodigo()
                + " | Carrera: " + carrera + " | Ciclo: " + ciclo;
    }
}