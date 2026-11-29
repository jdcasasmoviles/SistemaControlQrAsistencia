package com.programacion.avanzada.sistemacontrolqrasistencia;

public class Estudiante extends Usuario {
    private String carrera;
    private int ciclo;

    public Estudiante(String nombre, String codigo, String correo, String carrera, int ciclo) {
        super(nombre, codigo, correo); // Llamada al constructor de la clase padre
        this.carrera = carrera;
        this.ciclo = ciclo;
    }

    @Override
    public void mostrarDatos() {
        System.out.println(" [ESTUDIANTE] Nombre: " + getNombre() + 
                           " | Código: " + getCodigo() + 
                           " | Carrera: " + carrera + 
                           " | Ciclo: " + ciclo);
    }
}
