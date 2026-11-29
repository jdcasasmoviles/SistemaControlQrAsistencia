package com.programacion.avanzada.appasistenciaqr.view;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    private final PanelRegistroUsuario panelRegistro;
    private final PanelListaUsuarios panelLista;
    private final PanelValidacionQR panelValidacion;
    private final PanelAsistencia panelAsistencia;

    public VentanaPrincipal() {
        setTitle("Sistema de Control de Acceso por QR — UAP");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 680);
        setMinimumSize(new Dimension(880, 600));
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UITheme.BG_APP);
        setContentPane(root);

        root.add(crearHeader(), BorderLayout.NORTH);

        // Tabs estilizadas
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(UITheme.FONT_SUBTITLE);
        tabs.setBackground(UITheme.BG_APP);
        tabs.setBorder(BorderFactory.createEmptyBorder(0, 16, 16, 16));

        panelRegistro   = new PanelRegistroUsuario();
        panelLista      = new PanelListaUsuarios();
        panelValidacion = new PanelValidacionQR();
        panelAsistencia = new PanelAsistencia();

        tabs.addTab("  ➕  Registrar Usuario  ", panelRegistro);
        tabs.addTab("  👥  Usuarios  ",            panelLista);
        tabs.addTab("  🔍  Validar QR  ",          panelValidacion);
        tabs.addTab("  📋  Asistencia  ",          panelAsistencia);

        root.add(tabs, BorderLayout.CENTER);
    }

    private JPanel crearHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(UITheme.PRIMARY);
        header.setBorder(BorderFactory.createEmptyBorder(18, 24, 18, 24));

        JLabel titulo = new JLabel("Control de Acceso por QR");
        titulo.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 22));
        titulo.setForeground(Color.WHITE);

        JLabel subtitulo = new JLabel("Universidad Autónoma del Perú · Gestión de Asistencia");
        subtitulo.setFont(UITheme.FONT_BODY);
        subtitulo.setForeground(new Color(0xC7D2FE));

        JPanel textos = new JPanel();
        textos.setOpaque(false);
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        textos.add(titulo);
        textos.add(Box.createVerticalStrut(2));
        textos.add(subtitulo);

        JLabel badge = new JLabel(" v1.0 ");
        badge.setFont(UITheme.FONT_LABEL);
        badge.setForeground(Color.WHITE);
        badge.setOpaque(true);
        badge.setBackground(UITheme.PRIMARY_LIGHT);
        badge.setBorder(BorderFactory.createEmptyBorder(4, 10, 4, 10));

        header.add(textos, BorderLayout.WEST);
        header.add(badge, BorderLayout.EAST);
        return header;
    }

    public PanelRegistroUsuario getPanelRegistro()   { return panelRegistro; }
    public PanelListaUsuarios   getPanelLista()      { return panelLista; }
    public PanelValidacionQR    getPanelValidacion() { return panelValidacion; }
    public PanelAsistencia      getPanelAsistencia() { return panelAsistencia; }
}