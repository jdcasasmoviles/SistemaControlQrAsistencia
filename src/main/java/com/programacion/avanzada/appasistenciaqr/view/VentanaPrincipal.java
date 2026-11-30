package com.programacion.avanzada.appasistenciaqr.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class VentanaPrincipal extends JFrame {
    private final PanelRegistroUsuario panelRegistro;
    private final PanelListaUsuarios panelLista;
    private final PanelValidacionQR panelValidacion;
    private final PanelAsistencia panelAsistencia;

    public VentanaPrincipal() {
        setTitle("Sistema de Control de Acceso por QR");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1180, 760);
        setMinimumSize(new Dimension(980, 660));
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UITheme.BG_APP);
        setContentPane(root);
        root.add(crearHeader(), BorderLayout.NORTH);

        panelRegistro = new PanelRegistroUsuario();
        panelLista = new PanelListaUsuarios();
        panelValidacion = new PanelValidacionQR();
        panelAsistencia = new PanelAsistencia();

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 13));
        tabs.setForeground(UITheme.TEXT_PRIMARY);
        tabs.setBackground(UITheme.BG_APP);
        tabs.setBorder(new EmptyBorder(14, 20, 18, 20));
        tabs.addTab("  Registro de usuarios  ", panelRegistro);
        tabs.addTab("  Directorio  ", panelLista);
        tabs.addTab("  Validación QR  ", panelValidacion);
        tabs.addTab("  Asistencia  ", panelAsistencia);
        tabs.setFocusable(false);
        root.add(tabs, BorderLayout.CENTER);
    }

    private JPanel crearHeader() {
        JPanel header = new JPanel(new BorderLayout(20, 0)) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setPaint(new GradientPaint(0, 0, new Color(19, 48, 98),
                        getWidth(), getHeight(), new Color(43, 100, 174)));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        header.setBorder(new EmptyBorder(22, 30, 22, 30));
        header.setPreferredSize(new Dimension(0, 112));

        JPanel brand = new JPanel(new BorderLayout(14, 0));
        brand.setOpaque(false);
        JLabel mark = new JLabel("QR", SwingConstants.CENTER);
        mark.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 19));
        mark.setForeground(Color.WHITE);
        mark.setOpaque(true);
        mark.setBackground(new Color(255, 255, 255, 35));
        mark.setBorder(BorderFactory.createLineBorder(new Color(255,255,255,80), 1, true));
        mark.setPreferredSize(new Dimension(54, 54));

        JPanel labels = new JPanel();
        labels.setOpaque(false);
        labels.setLayout(new BoxLayout(labels, BoxLayout.Y_AXIS));
        JLabel title = new JLabel("Control de Acceso por QR");
        title.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 23));
        title.setForeground(Color.WHITE);
        JLabel subtitle = new JLabel("GESTIÓN DE USUARIOS Y ASISTENCIA");
        subtitle.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 10));
        subtitle.setForeground(new Color(205, 220, 244));
        labels.add(title);
        labels.add(Box.createVerticalStrut(5));
        labels.add(subtitle);
        brand.add(mark, BorderLayout.WEST);
        brand.add(labels, BorderLayout.CENTER);

        JLabel version = new JLabel("  SISTEMA ACADÉMICO  ");
        version.setFont(UITheme.FONT_LABEL);
        version.setForeground(Color.WHITE);
        version.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(255,255,255,90), 1, true),
                new EmptyBorder(8, 10, 8, 10)));
        header.add(brand, BorderLayout.WEST);
        header.add(version, BorderLayout.EAST);
        return header;
    }

    public PanelRegistroUsuario getPanelRegistro() { return panelRegistro; }
    public PanelListaUsuarios getPanelLista() { return panelLista; }
    public PanelValidacionQR getPanelValidacion() { return panelValidacion; }
    public PanelAsistencia getPanelAsistencia() { return panelAsistencia; }
}
