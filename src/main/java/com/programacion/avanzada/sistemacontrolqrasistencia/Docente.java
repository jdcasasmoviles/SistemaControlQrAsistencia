package com.programacion.avanzada.sistemacontrolqrasistencia;

public class Docente extends Usuario {
    private String departamento;

    public Docente(String nombre, String codigo, String correo, String departamento) {
        super(nombre, codigo, correo);
        this.departamento = departamento;
    }

    @Override
    public void mostrarDatos() {
        System.out.println(" [DOCENTE] Nombre: " + getNombre() + 
                           " | Código: " + getCodigo() + 
                           " | Departamento: " + departamento);
    }
}