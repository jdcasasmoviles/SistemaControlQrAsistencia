/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.programacion.avanzada.appasistenciaqr.controller;
import com.programacion.avanzada.appasistenciaqr.model.*;

/**
 * Factory Method: crea el Usuario concreto según el tipo.
 * Si se agrega un nuevo rol, solo se modifica aquí (OCP).
 */
public class FabricaUsuario {

    private FabricaUsuario() { /* clase utilitaria, no instanciable */ }

    public static Usuario crear(String tipo,
                                String nombre,
                                String codigo,
                                String correo,
                                String carrera,
                                String ciclo,
                                String departamento,
                                String area) {

        switch (tipo) {
            case "Estudiante":
                return new Estudiante(nombre, codigo, correo,
                        carrera, parsearCiclo(ciclo));
            case "Docente":
                return new Docente(nombre, codigo, correo, departamento);
            case "Administrativo":
                return new Administrativo(nombre, codigo, correo, area);
            default:
                throw new IllegalArgumentException("Tipo de usuario no soportado: " + tipo);
        }
    }

    private static int parsearCiclo(String ciclo) {
        try {
            return Integer.parseInt(ciclo);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El ciclo debe ser un número entero.");
        }
    }
}
