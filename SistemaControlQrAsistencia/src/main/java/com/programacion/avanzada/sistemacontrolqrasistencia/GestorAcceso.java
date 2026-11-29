package com.programacion.avanzada.sistemacontrolqrasistencia;

import java.util.ArrayList;

public class GestorAcceso implements GeneradorQR {
    private ArrayList<Usuario> usuarios;
    private ArrayList<Acceso> accesos;

    public GestorAcceso() {
        this.usuarios = new ArrayList<>();
        this.accesos = new ArrayList<>();
    }

    public void registrarUsuario(Usuario u) {
        usuarios.add(u);
        System.out.println("Usuario registrado: " + u.getNombre() + " con QR: " + generarQR(u));
    }

    // Implementación de la interfaz
    @Override
    public String generarQR(Usuario usuario) {
        // Simulación de generación de QR (en fase final se usará ZXing)
        return "QR-" + usuario.getCodigo() + "-" + System.currentTimeMillis();
    }

    public void validarAcceso(String codigoQR) {
        // Lógica simplificada: busca al usuario por código y registra el acceso
        for (Usuario u : usuarios) {
            if (codigoQR.contains(u.getCodigo())) {
                Acceso nuevoAcceso = new Acceso(u, "Entrada Principal");
                accesos.add(nuevoAcceso);
                nuevoAcceso.mostrarRegistro();
                return;
            }
        }
        System.out.println("Acceso denegado. Código QR no válido.");
    }

    public void mostrarTodosLosUsuarios() {
        System.out.println("\n--- LISTA DE USUARIOS REGISTRADOS ---");
        for (Usuario u : usuarios) {
            u.mostrarDatos(); // Polimorfismo en acción
        }
    }

    public void mostrarTotalAccesos() {
        System.out.println("\nTotal de accesos registrados: " + accesos.size());
    }
}