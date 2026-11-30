package com.programacion.avanzada.appasistenciaqr.view;

import javax.swing.*;
import java.awt.*;

public class PanelValidacionQR extends JPanel {
    private final JTextField txtQR = UITheme.textField();
    private final JButton btnValidar = UITheme.primaryButton("Validar acceso");
    private final JLabel lblResultado = new JLabel("Esperando un código QR", SwingConstants.CENTER);
    private final JLabel lblIcono = new JLabel(UIIcons.qr(39, UITheme.PRIMARY_LIGHT), SwingConstants.CENTER);

    public PanelValidacionQR() {
        setLayout(new BorderLayout(12, 16));
        setBackground(UITheme.BG_APP);
        setBorder(BorderFactory.createEmptyBorder(10, 4, 4, 4));
        JPanel heading = UITheme.pageHeading("Validación de acceso",
                "Ingresa el código QR del usuario para comprobar su autorización.");
        heading.add(new JLabel(UIIcons.qr(23, UITheme.PRIMARY_LIGHT)), 0);
        add(heading, BorderLayout.NORTH);
        btnValidar.setIcon(UIIcons.check(16, Color.WHITE));
        btnValidar.setIconTextGap(9);

        JPanel outer = new JPanel(new GridBagLayout());
        outer.setOpaque(false);
        JPanel card = UITheme.card(new GridBagLayout());
        card.setPreferredSize(new Dimension(700, 430));
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0; c.gridy = 0; c.gridwidth = 2;
        c.insets = new Insets(12, 12, 12, 12);
        c.fill = GridBagConstraints.HORIZONTAL;

        lblIcono.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 36));
        lblIcono.setForeground(UITheme.PRIMARY_LIGHT);
        lblIcono.setOpaque(true);
        lblIcono.setBackground(new Color(235, 243, 253));
        lblIcono.setPreferredSize(new Dimension(84, 84));
        card.add(lblIcono, c);

        c.gridy++;
        JLabel title = new JLabel("Verificar identidad", SwingConstants.CENTER);
        title.setFont(UITheme.FONT_TITLE);
        title.setForeground(UITheme.TEXT_PRIMARY);
        card.add(title, c);

        c.gridy++;
        JLabel hint = new JLabel("Escanea o pega el código generado durante el registro.", SwingConstants.CENTER);
        hint.setFont(UITheme.FONT_BODY);
        hint.setForeground(UITheme.TEXT_MUTED);
        card.add(hint, c);

        c.gridy++;
        c.gridwidth = 1; c.weightx = 1;
        card.add(txtQR, c);
        c.gridx = 1; c.weightx = 0;
        card.add(btnValidar, c);

        c.gridx = 0; c.gridy++; c.gridwidth = 2;
        lblResultado.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 14));
        lblResultado.setForeground(UITheme.TEXT_MUTED);
        lblResultado.setOpaque(true);
        lblResultado.setBackground(new Color(247, 249, 252));
        lblResultado.setBorder(BorderFactory.createEmptyBorder(16, 14, 16, 14));
        card.add(lblResultado, c);

        outer.add(card);
        add(outer, BorderLayout.CENTER);
        txtQR.addActionListener(e -> btnValidar.doClick());
    }
    public String getQR() { return txtQR.getText().trim(); }
    public void mostrarExito(String mensaje) {
        lblResultado.setForeground(new Color(17, 112, 82));
        lblResultado.setBackground(new Color(226, 247, 239));
        lblResultado.setText("ACCESO AUTORIZADO   ·   " + mensaje);
        lblIcono.setIcon(UIIcons.check(39, new Color(17, 145, 96)));
    }
    public void mostrarError(String mensaje) {
        lblResultado.setForeground(new Color(170, 48, 48));
        lblResultado.setBackground(new Color(253, 235, 235));
        lblResultado.setText("ACCESO DENEGADO   ·   " + mensaje);
        lblIcono.setIcon(UIIcons.times(39, new Color(190, 58, 58)));
    }
    public void limpiar() {
        txtQR.setText("");
        lblResultado.setText("Esperando un código QR");
        lblResultado.setForeground(UITheme.TEXT_MUTED);
        lblResultado.setBackground(new Color(247, 249, 252));
        lblIcono.setIcon(UIIcons.qr(39, UITheme.PRIMARY_LIGHT));
    }
    public void onValidar(Runnable accion) {
        btnValidar.addActionListener(e -> accion.run());
        txtQR.addActionListener(e -> accion.run());
    }
}
