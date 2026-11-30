package com.programacion.avanzada.appasistenciaqr.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PanelAsistencia extends JPanel {
    private final DefaultTableModel modelo;
    private final JTable tabla;
    private final JButton btnRefrescar = UITheme.ghostButton("Actualizar");
    private final JButton btnExportarPDF = UITheme.ghostButton("Exportar PDF");
    private final JButton btnExportarExcel = UITheme.ghostButton("Exportar Excel");
    private final JLabel lblTotal = new JLabel("0");

    public PanelAsistencia() {
        setLayout(new BorderLayout(14, 16));
        setBackground(UITheme.BG_APP);
        setBorder(BorderFactory.createEmptyBorder(10, 4, 4, 4));

        JPanel top = new JPanel(new BorderLayout(16, 0));
        top.setOpaque(false);
        JPanel heading = UITheme.pageHeading("Registro de asistencia",
                "Historial de accesos validados mediante código QR.");
        heading.add(new JLabel(UIIcons.calendar(23, UITheme.PRIMARY_LIGHT)), 0);
        top.add(heading, BorderLayout.WEST);
        
        // Configuración de iconos para los botones
        btnRefrescar.setIcon(UIIcons.sync(15, UITheme.PRIMARY));
        btnRefrescar.setIconTextGap(8);
        
        btnExportarPDF.setIcon(UIIcons.pdf(15, UITheme.DANGER));
        btnExportarPDF.setIconTextGap(8);
        
        btnExportarExcel.setIcon(UIIcons.excel(15, UITheme.ACCENT));
        btnExportarExcel.setIconTextGap(8);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        right.setOpaque(false);
        
        JPanel kpi = new JPanel(new BorderLayout(14, 0));
        kpi.setBackground(UITheme.PRIMARY);
        kpi.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UITheme.PRIMARY, 1, true),
                BorderFactory.createEmptyBorder(8, 16, 8, 16)));
        JLabel kpiTitle = new JLabel("TOTAL DE ACCESOS", UIIcons.clipboard(13, new Color(205, 220, 244)), SwingConstants.LEFT);
        kpiTitle.setIconTextGap(7);
        kpiTitle.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 10));
        kpiTitle.setForeground(new Color(205, 220, 244));
        lblTotal.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 25));
        lblTotal.setForeground(Color.WHITE);
        kpi.add(kpiTitle, BorderLayout.NORTH);
        kpi.add(lblTotal, BorderLayout.CENTER);
        
        right.add(kpi);
        right.add(btnExportarPDF);
        right.add(btnExportarExcel);
        right.add(btnRefrescar);
        
        top.add(right, BorderLayout.EAST);

        modelo = new DefaultTableModel(new Object[]{"N.º", "Usuario", "Rol", "Tipo de acceso", "Fecha y hora"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modelo);
        UITheme.styleTable(tabla);
        tabla.getColumnModel().getColumn(0).setPreferredWidth(55);
        tabla.getColumnModel().getColumn(1).setPreferredWidth(210);
        tabla.getColumnModel().getColumn(2).setPreferredWidth(130);
        tabla.getColumnModel().getColumn(3).setPreferredWidth(170);
        tabla.getColumnModel().getColumn(4).setPreferredWidth(210);

        JPanel tableCard = UITheme.card(new BorderLayout());
        tableCard.add(UITheme.tableScroll(tabla), BorderLayout.CENTER);
        add(top, BorderLayout.NORTH);
        add(tableCard, BorderLayout.CENTER);
    }
    
    public void limpiarTabla() { modelo.setRowCount(0); }
    
    public void agregarFila(int indice, String usuario, String rol, String tipoAcceso, String fechaHora) {
        modelo.addRow(new Object[]{indice, usuario, rol, tipoAcceso, fechaHora});
    }
    
    public void actualizarTotal(int total) { lblTotal.setText(String.valueOf(total)); }
    
    public void onRefrescar(Runnable accion) { btnRefrescar.addActionListener(e -> accion.run()); }
    
    // ============ NUEVOS MÉTODOS PARA CONECTAR CON EL CONTROLADOR ============
    public void onExportarPDF(Runnable accion) { btnExportarPDF.addActionListener(e -> accion.run()); }
    public void onExportarExcel(Runnable accion) { btnExportarExcel.addActionListener(e -> accion.run()); }
}