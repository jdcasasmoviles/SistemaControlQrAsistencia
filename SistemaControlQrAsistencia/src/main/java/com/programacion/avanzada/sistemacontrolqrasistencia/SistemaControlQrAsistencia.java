package com.programacion.avanzada.sistemacontrolqrasistencia;


public class SistemaControlQrAsistencia {
    public static void main(String[] args) {
        GestorAcceso gestor = new GestorAcceso();

        // 1. Crear usuarios
        Estudiante est1 = new Estudiante("Ana Torres", "EST001", "ana@uni.edu", "Ing. Sistemas", 3);
        Estudiante est2 = new Estudiante("Luis Perez", "EST002", "luis@uni.edu", "Ing. Civil", 5);
        Docente doc1 = new Docente("Carlos Ruiz", "DOC001", "carlos@uni.edu", "Ciencias de la Computación");

        // 2. Registrar usuarios (Genera QR)
        gestor.registrarUsuario(est1);
        gestor.registrarUsuario(est2);
        gestor.registrarUsuario(doc1);

        // 3. Mostrar información (Polimorfismo)
        gestor.mostrarTodosLosUsuarios();

        // 4. Simular validación de accesos
        System.out.println("\n--- SIMULACIÓN DE ACCESOS ---");
        gestor.validarAcceso("QR-EST001-12345"); // Acceso válido
        gestor.validarAcceso("QR-DOC001-67890"); // Acceso válido
        gestor.validarAcceso("QR-EST999-00000"); // Acceso denegado

        // 5. Mostrar total
        gestor.mostrarTotalAccesos();
    }
}
