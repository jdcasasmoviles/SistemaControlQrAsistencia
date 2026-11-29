package com.programacion.avanzada.sistemacontrolqrasistencia.ui.util;

import javax.swing.JOptionPane;
import javax.swing.JTextField;

public final class ValidadorUI {

    private ValidadorUI() {}

    public static boolean camposVacios(JTextField... campos) {
        for (JTextField c : campos) {
            if (c.getText() == null || c.getText().trim().isEmpty()) return true;
        }
        return false;
    }

    public static boolean emailValido(String email) {
        return email != null && email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$");
    }

    public static void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, "Error de validación", JOptionPane.ERROR_MESSAGE);
    }

    public static void mostrarInfo(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, "Información", JOptionPane.INFORMATION_MESSAGE);
    }

    public static boolean confirmar(String mensaje) {
        return JOptionPane.showConfirmDialog(null, mensaje, "Confirmar",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }
}