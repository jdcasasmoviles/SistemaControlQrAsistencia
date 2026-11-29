package com.programacion.avanzada.sistemacontrolqrasistencia.ui.vistas;

import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.swing.FontIcon;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class AsistenciaPanel extends JPanel {

    // Paleta de colores basada en la imagen
    private static final Color COLOR_FONDO = new Color(255, 255, 255);
    private static final Color COLOR_TEXTO_OSCURO = new Color(33, 37, 41);
    private static final Color COLOR_TEXTO_GRIS = new Color(108, 117, 125);
    private static final Color COLOR_AZUL_BOTON = new Color(13, 110, 253);
    private static final Color COLOR_BORDE_TABLA = new Color(222, 226, 230);
    private static final Color COLOR_FILA_PAR = new Color(248, 249, 250); // Gris muy tenue
    private static final Color COLOR_FILA_IMPAR = Color.WHITE;
    private static final Color COLOR_VERDE_ESTADO = new Color(25, 135, 84);

    public AsistenciaPanel() {
        setBackground(COLOR_FONDO);
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(20, 25, 20, 25));

        add(construirCabecera(), BorderLayout.NORTH);
        add(construirTabla(), BorderLayout.CENTER);
    }

    // =====================================================================
    // CABECERA (Título y Filtros)
    // =====================================================================
    private JPanel construirCabecera() {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(new EmptyBorder(0, 0, 15, 0));

        // 1. Título con Icono
        JPanel panelTitulo = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        panelTitulo.setOpaque(false);
        
        JLabel lblIcono = new JLabel(FontIcon.of(FontAwesomeSolid.CLIPBOARD_LIST, 24, COLOR_AZUL_BOTON));
        JLabel lblTitulo = new JLabel("Registro de Asistencia");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setForeground(COLOR_TEXTO_OSCURO);
        lblTitulo.setBorder(new EmptyBorder(0, 10, 0, 0));

        panelTitulo.add(lblIcono);
        panelTitulo.add(lblTitulo);
        header.add(panelTitulo, BorderLayout.WEST);

        // 2. Filtros (Desde, Hasta, Buscar)
        JPanel panelFiltros = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        panelFiltros.setOpaque(false);

        JLabel lblDesde = new JLabel("Desde:");
        lblDesde.setForeground(COLOR_TEXTO_GRIS);
        lblDesde.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JTextField txtDesde = new JTextField("12/05/2026");
        txtDesde.setPreferredSize(new Dimension(110, 32));
        txtDesde.setBackground(COLOR_FONDO);
        txtDesde.setBorder(BorderFactory.createLineBorder(COLOR_BORDE_TABLA, 1, true));
        // Icono de calendario simulado a la derecha
        txtDesde.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDE_TABLA, 1, true),
                new EmptyBorder(0, 5, 0, 25)));

        JLabel lblHasta = new JLabel("Hasta:");
        lblHasta.setForeground(COLOR_TEXTO_GRIS);
        lblHasta.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JTextField txtHasta = new JTextField("12/05/2026");
        txtHasta.setPreferredSize(new Dimension(110, 32));
        txtHasta.setBackground(COLOR_FONDO);
        txtHasta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDE_TABLA, 1, true),
                new EmptyBorder(0, 5, 0, 5)));

        JButton btnBuscar = new JButton("Buscar") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 8, 8));
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btnBuscar.setBackground(COLOR_AZUL_BOTON);
        btnBuscar.setForeground(Color.WHITE);
        btnBuscar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnBuscar.setBorderPainted(false);
        btnBuscar.setContentAreaFilled(false);
        btnBuscar.setFocusPainted(false);
        btnBuscar.setPreferredSize(new Dimension(90, 32));
        btnBuscar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        panelFiltros.add(lblDesde);
        panelFiltros.add(txtDesde);
        panelFiltros.add(Box.createHorizontalStrut(10));
        panelFiltros.add(lblHasta);
        panelFiltros.add(txtHasta);
        panelFiltros.add(Box.createHorizontalStrut(15));
        panelFiltros.add(btnBuscar);

        header.add(panelFiltros, BorderLayout.EAST);
        return header;
    }

    // =====================================================================
    // TABLA PERSONALIZADA
    // =====================================================================
    private JScrollPane construirTabla() {
        // 1. Modelo de datos
        DefaultTableModel modelo = new DefaultTableModel(
                new Object[]{"#", "Fecha", "Hora", "Código", "Nombre", "Tipo", "Estado"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Bloquear edición
            }
        };

        // Agregar datos de ejemplo
        modelo.addRow(new Object[]{"1", "12/05/2026", "08:00", "202100123", "Juan Manuel Suica", "Estudiante", "Ingreso"});
        modelo.addRow(new Object[]{"2", "12/05/2026", "08:05", "202100456", "Oriana Vegas", "Estudiante", "Ingreso"});
        modelo.addRow(new Object[]{"3", "12/05/2026", "08:10", "201900321", "Antony Valiente", "Docente", "Ingreso"});
        modelo.addRow(new Object[]{"4", "12/05/2026", "09:15", "202100789", "Robert Anchivilca", "Estudiante", "Ingreso"});
        modelo.addRow(new Object[]{"5", "12/05/2026", "10:20", "201800654", "Tomas Casas", "Docente", "Ingreso"});

        // 2. Configuración de la JTable
        JTable tabla = new JTable(modelo);
        tabla.setRowHeight(40);
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabla.setForeground(COLOR_TEXTO_OSCURO);
        tabla.setGridColor(COLOR_BORDE_TABLA);
        tabla.setShowVerticalLines(true);
        tabla.setShowHorizontalLines(true);
        tabla.setIntercellSpacing(new Dimension(1, 1));
        tabla.setSelectionBackground(new Color(235, 243, 255));
        tabla.setSelectionForeground(COLOR_TEXTO_OSCURO);

        // 3. Personalizar Cabecera
        JTableHeader header = tabla.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(new Color(248, 249, 250));
        header.setForeground(COLOR_TEXTO_OSCURO);
        header.setPreferredSize(new Dimension(0, 40));
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(SwingConstants.CENTER);

        // 4. Renderizador de Celdas (Para colores alternos y el icono de Estado)
        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                
                // Colores de filas alternas
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? COLOR_FILA_PAR : COLOR_FILA_IMPAR);
                }
                
                // Centrar la mayoría de columnas (excepto Nombre)
                if (column == 4) { // Columna Nombre
                    setHorizontalAlignment(SwingConstants.LEFT);
                } else {
                    setHorizontalAlignment(SwingConstants.CENTER);
                }

                // Lógica para la columna de Estado (Última columna)
                if (column == 6) {
                    // Creamos un panel para mostrar el icono + texto
                    JPanel panelEstado = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
                    panelEstado.setOpaque(false);
                    
                    JLabel iconoCheck = new JLabel(FontIcon.of(FontAwesomeSolid.CHECK_CIRCLE, 16, COLOR_VERDE_ESTADO));
                    JLabel lblTexto = new JLabel(value.toString());
                    lblTexto.setFont(new Font("Segoe UI", Font.BOLD, 13));
                    lblTexto.setForeground(COLOR_TEXTO_OSCURO);
                    
                    panelEstado.add(iconoCheck);
                    panelEstado.add(lblTexto);
                    
                    // El color de fondo del panel debe coincidir con la fila
                    panelEstado.setBackground(row % 2 == 0 ? COLOR_FILA_PAR : COLOR_FILA_IMPAR);
                    
                    return panelEstado;
                }

                return c;
            }
        };

        // Aplicar el renderizador a todas las columnas
        for (int i = 0; i < tabla.getColumnCount(); i++) {
            tabla.getColumnModel().getColumn(i).setCellRenderer(renderer);
        }

        // Ajustar anchos de columnas
        tabla.getColumnModel().getColumn(0).setPreferredWidth(40);  // #
        tabla.getColumnModel().getColumn(1).setPreferredWidth(90);  // Fecha
        tabla.getColumnModel().getColumn(2).setPreferredWidth(70);  // Hora
        tabla.getColumnModel().getColumn(3).setPreferredWidth(100); // Código
        tabla.getColumnModel().getColumn(4).setPreferredWidth(180); // Nombre
        tabla.getColumnModel().getColumn(5).setPreferredWidth(100); // Tipo
        tabla.getColumnModel().getColumn(6).setPreferredWidth(100); // Estado

        // 5. ScrollPane
        JScrollPane scrollPane = new JScrollPane(tabla);
        scrollPane.getViewport().setBackground(Color.WHITE);
        scrollPane.setBorder(BorderFactory.createLineBorder(COLOR_BORDE_TABLA, 1, true));
        
        return scrollPane;
    }
}