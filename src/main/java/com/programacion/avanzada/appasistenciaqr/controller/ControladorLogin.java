package com.programacion.avanzada.appasistenciaqr.controller;

import com.programacion.avanzada.appasistenciaqr.model.ServicioAutenticacion;
import com.programacion.avanzada.appasistenciaqr.model.Sesion;
import com.programacion.avanzada.appasistenciaqr.view.LoginFrame;

/**
 * Orquesta el flujo de login. La vista solo reporta eventos;
 * el controlador decide qué hacer (validar, mostrar error, navegar).
 */
public class ControladorLogin {

    private final ServicioAutenticacion servicio;
    private LoginFrame vista;

    public ControladorLogin(ServicioAutenticacion servicio) {
        this.servicio = servicio;
    }

    /** Crea y muestra la vista de login. */
    public void iniciar() {
        vista = new LoginFrame(this);
        vista.setVisible(true);
    }

    /** Llamado por la vista cuando el usuario pulsa "Ingresar". */
    public void intentarLogin(String usuario, String clave) {
        // Validación de presentación (campos vacíos) → sigue siendo responsabilidad
        // del controlador decidir cómo comunicarlo.
        if (usuario == null || usuario.isBlank() || clave == null || clave.isEmpty()) {
            vista.mostrarError("Debe completar usuario y contraseña.");
            return;
        }
 System.out.println("entre 3");
        Sesion sesion = servicio.autenticar(usuario, clave);
 System.out.println("entre 4");
        if (sesion == null) {
            vista.mostrarError("Credenciales incorrectas. Prueba con admin/admin");
            vista.limpiarClave();
            return;
        }
 System.out.println("entre 5");
        // Credenciales válidas: aquí el controlador decide a dónde ir.
        try {
            System.out.println("entre 6");
             vista.cerrar();
             System.out.println("entre 7");
            new ControladorPrincipal(sesion);
            System.out.println("entre 8");
        } catch (Exception ex) {
            vista.mostrarError("No se pudo abrir el sistema: " + ex.getMessage());
            ex.printStackTrace();
        }
        
    }
}