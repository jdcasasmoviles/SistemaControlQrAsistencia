package com.programacion.avanzada.appasistenciaqr.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PanelAsistencia extends JPanel {

    private final DefaultTableModel modelo;
    private final JTable tabla;
    private final JButton btnRefrescar = UITheme.ghostButton("↻  Refrescar");
    private final JLabel lblTotal = new JLabel("0");

    public PanelAsistencia() {
        setLayout(new BorderLayout(12, 12));
        setBackground(UITheme.BG_APP);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Barra superior con tarjeta de total
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setOpaque(false);

        JPanel tituloBox = new JPanel();
        tituloBox.setOpaque(false);
        tituloBox.setLayout(new BoxLayout(tituloBox, BoxLayout.Y_AXIS));
        JLabel titulo = new JLabel("Registro de asistencia");
        titulo.setFont(UITheme.FONT_SUBTITLE);
        titulo.setForeground(UITheme.TEXT_PRIMARY);
        tituloBox.add(titulo);

        // Tarjeta KPI total
        JPanel kpi = new JPanel(new BorderLayout());
        kpi.setBackground(UITheme.PRIMARY);
        kpi.setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));
        JLabel kpiLabel = new JLabel("TOTAL ACCESOS");
        kpiLabel.setFont(UITheme.FONT_LABEL);
        kpiLabel.setForeground(new Color(0xC7D2FE));
        lblTotal.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 28));
        lblTotal.setForeground(Color.WHITE);
        kpi.add(kpiLabel, BorderLayout.NORTH);
        kpi.add(lblTotal, BorderLayout.CENTER);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        right.setOpaque(false);
        right.add(kpi);
        right.add(btnRefrescar);

        topBar.add(tituloBox, BorderLayout.WEST);
        topBar.add(right, BorderLayout.EAST);

        // Tabla
        modelo = new DefaultTableModel(
                new Object[]{"#", "Usuario", "Rol", "Tipo de acceso", "Fecha y hora"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modelo);
        UITheme.styleTable(tabla);

        tabla.getColumnModel().getColumn(0).setPreferredWidth(50);
        tabla.getColumnModel().getColumn(1).setPreferredWidth(200);
        tabla.getColumnModel().getColumn(2).setPreferredWidth(130);
        tabla.getColumnModel().getColumn(3).setPreferredWidth(180);
        tabla.getColumnModel().getColumn(4).setPreferredWidth(200);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createLineBorder(UITheme.BORDER_SOFT));
        scroll.getViewport().setBackground(UITheme.BG_CARD);

        add(topBar, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
    }

    // ===== API Controlador (sin cambios) =====
    public void limpiarTabla() { modelo.setRowCount(0); }

    public void agregarFila(int indice, String usuario, String rol,
                            String tipoAcceso, String fechaHora) {
        modelo.addRow(new Object[]{indice, usuario, rol, tipoAcceso, fechaHora});
    }

    public void actualizarTotal(int total) { lblTotal.setText(String.valueOf(total)); }

    public void onRefrescar(Runnable accion) {
        btnRefrescar.addActionListener(e -> accion.run());
    }
}