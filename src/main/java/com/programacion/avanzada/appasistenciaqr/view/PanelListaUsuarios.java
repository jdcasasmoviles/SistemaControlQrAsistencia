package com.programacion.avanzada.appasistenciaqr.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PanelListaUsuarios extends JPanel {

    private final DefaultTableModel modelo;
    private final JTable tabla;
    private final JButton btnRefrescar = UITheme.ghostButton("↻  Refrescar");
    private final JLabel lblContador = new JLabel("0 usuarios");

    public PanelListaUsuarios() {
        setLayout(new BorderLayout(12, 12));
        setBackground(UITheme.BG_APP);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Barra superior
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setOpaque(false);

        JLabel titulo = new JLabel("Usuarios registrados");
        titulo.setFont(UITheme.FONT_SUBTITLE);
        titulo.setForeground(UITheme.TEXT_PRIMARY);

        lblContador.setFont(UITheme.FONT_LABEL);
        lblContador.setForeground(UITheme.TEXT_MUTED);

        JPanel left = new JPanel();
        left.setOpaque(false);
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.add(titulo);
        left.add(Box.createVerticalStrut(2));
        left.add(lblContador);

        topBar.add(left, BorderLayout.WEST);
        topBar.add(btnRefrescar, BorderLayout.EAST);

        // Tabla
        modelo = new DefaultTableModel(
                new Object[]{"Tipo", "Nombre", "Código", "Correo", "Detalle"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modelo);
        UITheme.styleTable(tabla);

        // Anchos de columna sugeridos
        tabla.getColumnModel().getColumn(0).setPreferredWidth(110);
        tabla.getColumnModel().getColumn(1).setPreferredWidth(180);
        tabla.getColumnModel().getColumn(2).setPreferredWidth(110);
        tabla.getColumnModel().getColumn(3).setPreferredWidth(220);
        tabla.getColumnModel().getColumn(4).setPreferredWidth(220);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createLineBorder(UITheme.BORDER_SOFT));
        scroll.getViewport().setBackground(UITheme.BG_CARD);

        add(topBar, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        // Listener para actualizar contador
        modelo.addTableModelListener(e -> actualizarContador());
    }

    private void actualizarContador() {
        int n = modelo.getRowCount();
        lblContador.setText(n + (n == 1 ? " usuario" : " usuarios"));
    }

    // ===== API Controlador (sin cambios) =====
    public void limpiarTabla() { modelo.setRowCount(0); }

    public void agregarFila(String tipo, String nombre, String codigo,
                            String correo, String detalle) {
        modelo.addRow(new Object[]{tipo, nombre, codigo, correo, detalle});
    }

    public void onRefrescar(Runnable accion) {
        btnRefrescar.addActionListener(e -> accion.run());
    }
}