package com.programacion.avanzada.sistemacontrolqrasistencia.ui;

import com.formdev.flatlaf.FlatLightLaf;
import com.programacion.avanzada.sistemacontrolqrasistencia.ui.vistas.LoginFrame;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class SistemaAsistenciaApp {
    public static void main(String[] args) {
        // Configurar FlatLaf
        FlatLightLaf.setup();
        
        // Hacer que los campos de texto y botones tengan un poco de curva por defecto
        UIManager.put("TextComponent.arc", 10);
        UIManager.put("Component.focusWidth", 0); // Quitar el borde de foco azul por defecto

        SwingUtilities.invokeLater(() -> {
            LoginFrame login = new LoginFrame();
            //  VentanaLogin login = new VentanaLogin();
            login.setVisible(true);
        });
    }
}