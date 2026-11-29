package com.programacion.avanzada.appasistenciaqr.view;

import javax.swing.*;
import java.awt.*;

public class PanelValidacionQR extends JPanel {

    private final JTextField txtQR = UITheme.textField();
    private final JButton btnValidar = UITheme.primaryButton("🔍  Validar Acceso");
    private final JLabel lblResultado = new JLabel(" ");
    private final JLabel lblIcono = new JLabel("🔒", SwingConstants.CENTER);

    public PanelValidacionQR() {
        setLayout(new GridBagLayout());
        setBackground(UITheme.BG_APP);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel card = UITheme.card(new GridBagLayout());
        card.setPreferredSize(new Dimension(640, 380));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        // Icono grande
        lblIcono.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 64));
        gbc.gridy = 0; gbc.gridwidth = 2;
        card.add(lblIcono, gbc);

        JLabel titulo = new JLabel("Validar código QR", SwingConstants.CENTER);
        titulo.setFont(UITheme.FONT_TITLE);
        titulo.setForeground(UITheme.TEXT_PRIMARY);
        gbc.gridy = 1;
        card.add(titulo, gbc);

        JLabel subt = new JLabel(
                "Escanea o pega el código generado al registrar al usuario",
                SwingConstants.CENTER);
        subt.setFont(UITheme.FONT_BODY);
        subt.setForeground(UITheme.TEXT_MUTED);
        gbc.gridy = 2;
        card.add(subt, gbc);

        // Campo + botón (misma fila)
        gbc.gridwidth = 1;
        gbc.gridy = 3;
        gbc.gridx = 0; gbc.weightx = 1;
        card.add(txtQR, gbc);

        gbc.gridx = 1; gbc.weightx = 0;
        card.add(btnValidar, gbc);

        // Resultado
        lblResultado.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 16));
        lblResultado.setHorizontalAlignment(SwingConstants.CENTER);
        lblResultado.setOpaque(true);
        lblResultado.setBackground(UITheme.BG_APP);
        lblResultado.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));
        gbc.gridy = 4; gbc.gridx = 0; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.HORIZONTAL;
        card.add(lblResultado, gbc);

        add(card);

        // Enter también valida
        txtQR.addActionListener(e -> btnValidar.doClick());
    }

    // ===== API Controlador (sin cambios) =====
    public String getQR() { return txtQR.getText().trim(); }

    public void mostrarExito(String mensaje) {
        lblResultado.setForeground(Color.WHITE);
        lblResultado.setBackground(UITheme.ACCENT);
        lblResultado.setText("✔  " + mensaje);
        lblIcono.setText("✅");
    }

    public void mostrarError(String mensaje) {
        lblResultado.setForeground(Color.WHITE);
        lblResultado.setBackground(UITheme.DANGER);
        lblResultado.setText("✘  " + mensaje);
        lblIcono.setText("🚫");
    }

    public void limpiar() {
        txtQR.setText("");
        lblResultado.setText(" ");
        lblResultado.setBackground(UITheme.BG_APP);
        lblIcono.setText("🔒");
    }

    public void onValidar(Runnable accion) {
        btnValidar.addActionListener(e -> accion.run());
        txtQR.addActionListener(e -> accion.run());
    }
}