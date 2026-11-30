package com.programacion.avanzada.appasistenciaqr.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PanelListaUsuarios extends JPanel {
    private final DefaultTableModel modelo;
    private final JTable tabla;
    private final JButton btnRefrescar = UITheme.ghostButton("Actualizar lista");
    private final JLabel lblContador = new JLabel("0 usuarios");

    public PanelListaUsuarios() {
        setLayout(new BorderLayout(14, 16));
        setBackground(UITheme.BG_APP);
        setBorder(BorderFactory.createEmptyBorder(10, 4, 4, 4));

        JPanel top = new JPanel(new BorderLayout(12, 0));
        top.setOpaque(false);
        JPanel heading = UITheme.pageHeading("Directorio de usuarios",
                "Consulta los usuarios registrados en el sistema.");
        heading.add(new JLabel(UIIcons.users(23, UITheme.PRIMARY_LIGHT)), 0);
        top.add(heading, BorderLayout.WEST);
        btnRefrescar.setIcon(UIIcons.sync(15, UITheme.PRIMARY));
        btnRefrescar.setIconTextGap(8);
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        actions.setOpaque(false);
        lblContador.setFont(UITheme.FONT_LABEL);
        lblContador.setForeground(UITheme.TEXT_MUTED);
        actions.add(lblContador);
        actions.add(btnRefrescar);
        top.add(actions, BorderLayout.EAST);

        modelo = new DefaultTableModel(new Object[]{"Tipo", "Nombre completo", "Código", "Correo electrónico", "Detalle"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modelo);
        UITheme.styleTable(tabla);
        tabla.getColumnModel().getColumn(0).setPreferredWidth(115);
        tabla.getColumnModel().getColumn(1).setPreferredWidth(190);
        tabla.getColumnModel().getColumn(2).setPreferredWidth(110);
        tabla.getColumnModel().getColumn(3).setPreferredWidth(220);
        tabla.getColumnModel().getColumn(4).setPreferredWidth(210);

        JPanel tableCard = UITheme.card(new BorderLayout());
        tableCard.add(UITheme.tableScroll(tabla), BorderLayout.CENTER);
        add(top, BorderLayout.NORTH);
        add(tableCard, BorderLayout.CENTER);
        modelo.addTableModelListener(e -> actualizarContador());
    }
    private void actualizarContador() {
        int n = modelo.getRowCount();
        lblContador.setText(n + (n == 1 ? " usuario registrado" : " usuarios registrados"));
    }
    public void limpiarTabla() { modelo.setRowCount(0); }
    public void agregarFila(String tipo, String nombre, String codigo, String correo, String detalle) {
        modelo.addRow(new Object[]{tipo, nombre, codigo, correo, detalle});
    }
    public void onRefrescar(Runnable accion) { btnRefrescar.addActionListener(e -> accion.run()); }
}
