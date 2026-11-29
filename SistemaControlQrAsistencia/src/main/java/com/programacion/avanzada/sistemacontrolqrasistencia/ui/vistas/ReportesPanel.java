package com.programacion.avanzada.sistemacontrolqrasistencia.ui.vistas;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PiePlot;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.chart.renderer.category.StandardBarPainter;
import org.jfree.chart.ui.RectangleEdge;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.swing.FontIcon;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;

public class ReportesPanel extends JPanel {

    // Paleta de colores
    private static final Color COLOR_FONDO = new Color(245, 247, 250); 
    private static final Color COLOR_TEXTO_OSCURO = new Color(33, 37, 41);
    private static final Color COLOR_TEXTO_GRIS = new Color(108, 117, 125);
    private static final Color COLOR_BORDE = new Color(222, 226, 230);
    private static final Color COLOR_AZUL_BOTON = new Color(13, 110, 253);
    private static final Color COLOR_VERDE_BOTON = new Color(25, 135, 84); 
    private static final Color COLOR_VERDE_GRAFICO = new Color(25, 135, 84);
    private static final Color COLOR_ROJO_GRAFICO = new Color(220, 53, 69);

    public ReportesPanel() {
        setBackground(COLOR_FONDO);
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(15, 20, 15, 20));

        add(construirCabecera(), BorderLayout.NORTH);
        add(construirContenidoPrincipal(), BorderLayout.CENTER);
    }

    // =====================================================================
    // CABECERA
    // =====================================================================
    private JPanel construirCabecera() {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(new EmptyBorder(0, 0, 15, 0));

        // Título
        JPanel panelTitulo = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        panelTitulo.setOpaque(false);
        
        JLabel lblIcono = new JLabel(FontIcon.of(FontAwesomeSolid.CHART_BAR, 20, COLOR_TEXTO_OSCURO));
        JLabel lblTitulo = new JLabel("Reportes de Asistencia");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setForeground(COLOR_TEXTO_OSCURO);
        lblTitulo.setBorder(new EmptyBorder(0, 10, 0, 0));

        panelTitulo.add(lblIcono);
        panelTitulo.add(lblTitulo);
        header.add(panelTitulo, BorderLayout.WEST);

        // Filtros
        JPanel panelFiltros = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        panelFiltros.setOpaque(false);

        panelFiltros.add(crearLabelFiltro("Tipo:"));
        JComboBox<String> cmbTipo = new JComboBox<>(new String[]{"Todos", "Estudiante", "Docente"});
        cmbTipo.setPreferredSize(new Dimension(100, 28));
        cmbTipo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        panelFiltros.add(cmbTipo);

        panelFiltros.add(Box.createHorizontalStrut(5));
        panelFiltros.add(crearLabelFiltro("Desde:"));
        JTextField txtDesde = crearCampoFecha("01/05/2026");
        panelFiltros.add(txtDesde);

        panelFiltros.add(Box.createHorizontalStrut(5));
        panelFiltros.add(crearLabelFiltro("Hasta:"));
        JTextField txtHasta = crearCampoFecha("12/05/2026");
        panelFiltros.add(txtHasta);

        panelFiltros.add(Box.createHorizontalStrut(10));
        JButton btnGenerar = crearBoton("Generar", COLOR_AZUL_BOTON, 90, 28);
        panelFiltros.add(btnGenerar);

        header.add(panelFiltros, BorderLayout.EAST);
        return header;
    }

    private JLabel crearLabelFiltro(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lbl.setForeground(COLOR_TEXTO_GRIS);
        return lbl;
    }

    private JTextField crearCampoFecha(String texto) {
        JTextField txt = new JTextField(texto);
        txt.setPreferredSize(new Dimension(95, 28));
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        txt.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDE, 1, true),
                new EmptyBorder(0, 5, 0, 5)));
        return txt;
    }

    // =====================================================================
    // CONTENIDO PRINCIPAL (3 Tarjetas)
    // =====================================================================
    private JPanel construirContenidoPrincipal() {
        JPanel contenido = new JPanel(new GridBagLayout());
        contenido.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1.0;
        gbc.insets = new Insets(0, 0, 0, 15); // Espacio entre tarjetas

        // Tarjeta 1: Barras (32%)
        gbc.gridx = 0;
        gbc.weightx = 0.32;
        contenido.add(crearTarjetaGraficoBarras(), gbc);

        // Tarjeta 2: Pie (43%)
        gbc.gridx = 1;
        gbc.weightx = 0.43;
        contenido.add(crearTarjetaGraficoPie(), gbc);

        // Tarjeta 3: Resumen (25%)
        gbc.gridx = 2;
        gbc.weightx = 0.25;
        gbc.insets = new Insets(0, 0, 0, 0); // Sin margen derecho
        contenido.add(crearTarjetaResumen(), gbc);

        return contenido;
    }

    // =====================================================================
    // TARJETA 1: GRÁFICO DE BARRAS
    // =====================================================================
    private JPanel crearTarjetaGraficoBarras() {
        JPanel tarjeta = crearPanelTarjeta();
        tarjeta.setLayout(new BorderLayout());

        JLabel lblTitulo = new JLabel("Asistencia por Día");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblTitulo.setForeground(COLOR_TEXTO_OSCURO);
        lblTitulo.setBorder(new EmptyBorder(12, 15, 5, 15));
        tarjeta.add(lblTitulo, BorderLayout.NORTH);

        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        dataset.addValue(400, "Presentes", "Lun");
        dataset.addValue(100, "Ausentes", "Lun");
        dataset.addValue(850, "Presentes", "Mar");
        dataset.addValue(100, "Ausentes", "Mar");
        dataset.addValue(500, "Presentes", "Mié");
        dataset.addValue(50, "Ausentes", "Mié");
        dataset.addValue(850, "Presentes", "Jue");
        dataset.addValue(100, "Ausentes", "Jue");
        dataset.addValue(600, "Presentes", "Vie");
        dataset.addValue(300, "Ausentes", "Vie");

        JFreeChart chart = ChartFactory.createBarChart(null, null, null, dataset);
        CategoryPlot plot = chart.getCategoryPlot();
        plot.setBackgroundPaint(Color.WHITE);
        plot.setRangeGridlinePaint(new Color(240, 240, 240)); 
        plot.setOutlineVisible(false);

        BarRenderer renderer = (BarRenderer) plot.getRenderer();
        renderer.setSeriesPaint(0, COLOR_VERDE_GRAFICO);
        renderer.setSeriesPaint(1, COLOR_ROJO_GRAFICO);
        renderer.setBarPainter(new StandardBarPainter());
        renderer.setDrawBarOutline(false);
        renderer.setMaximumBarWidth(0.15);

        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setBackground(Color.WHITE);
        chartPanel.setBorder(new EmptyBorder(0, 5, 5, 5));
        
        // SOLUCIÓN: Envolver el ChartPanel en un contenedor con GridBagLayout
        // Esto evita que JFreeChart se estire verticalmente sin control.
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        // Forzar un tamaño preferido para el gráfico de barras
        chartPanel.setPreferredSize(new Dimension(300, 250));
        wrapper.add(chartPanel, gbc);

        tarjeta.add(wrapper, BorderLayout.CENTER);
        return tarjeta;
    }

    // =====================================================================
    // TARJETA 2: GRÁFICO CIRCULAR
    // =====================================================================
    private JPanel crearTarjetaGraficoPie() {
        JPanel tarjeta = crearPanelTarjeta();
        tarjeta.setLayout(new BorderLayout());

        JLabel lblTitulo = new JLabel("Por Tipo de Usuario");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblTitulo.setForeground(COLOR_TEXTO_OSCURO);
        lblTitulo.setBorder(new EmptyBorder(12, 15, 5, 15));
        tarjeta.add(lblTitulo, BorderLayout.NORTH);

        DefaultPieDataset dataset = new DefaultPieDataset();
        dataset.setValue("Estudiantes (70%)", 70);
        dataset.setValue("Docentes (25%)", 25);
        dataset.setValue("Administrativos (5%)", 5);

        JFreeChart chart = ChartFactory.createPieChart(null, dataset, true, false, false);
        chart.setBackgroundPaint(Color.WHITE);
        
        PiePlot plot = (PiePlot) chart.getPlot();
        plot.setBackgroundPaint(Color.WHITE);
        plot.setOutlineVisible(false);
        plot.setShadowPaint(null); 
        plot.setSectionPaint("Estudiantes (70%)", new Color(13, 110, 253));
        plot.setSectionPaint("Docentes (25%)", new Color(253, 126, 20));
        plot.setSectionPaint("Administrativos (5%)", new Color(128, 128, 128));
        plot.setLabelGenerator(null); 

        // Mover la leyenda abajo
        chart.getLegend().setPosition(RectangleEdge.BOTTOM);
        chart.getLegend().setFrame(org.jfree.chart.block.BlockBorder.NONE);
        chart.getLegend().setMargin(new org.jfree.chart.ui.RectangleInsets(10, 0, 0, 0));

        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setBackground(Color.WHITE);
        chartPanel.setBorder(new EmptyBorder(0, 5, 5, 5));
        chartPanel.setMinimumDrawWidth(0);
        chartPanel.setMinimumDrawHeight(0);
        chartPanel.setMaximumDrawWidth(2000);
        chartPanel.setMaximumDrawHeight(2000);
        
        // SOLUCIÓN CLAVE: Hacer que el gráfico se mantenga cuadrado
        // Envolviéndolo en un GridBagLayout y dándole un tamaño fijo
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.NONE; // No estirar
        gbc.anchor = GridBagConstraints.CENTER;
        // Tamaño específico para que se vea redondo y proporcionado
        chartPanel.setPreferredSize(new Dimension(320, 320));
        wrapper.add(chartPanel, gbc);

        tarjeta.add(wrapper, BorderLayout.CENTER);
        return tarjeta;
    }

    // =====================================================================
    // TARJETA 3: RESUMEN
    // =====================================================================
    private JPanel crearTarjetaResumen() {
        JPanel tarjeta = crearPanelTarjeta();
        tarjeta.setLayout(new BorderLayout());

        JLabel lblTitulo = new JLabel("Resumen");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblTitulo.setForeground(COLOR_TEXTO_OSCURO);
        lblTitulo.setBorder(new EmptyBorder(12, 15, 10, 15));
        tarjeta.add(lblTitulo, BorderLayout.NORTH);

        JPanel panelStats = new JPanel();
        panelStats.setOpaque(false);
        panelStats.setLayout(new BoxLayout(panelStats, BoxLayout.Y_AXIS));
        panelStats.setBorder(new EmptyBorder(10, 15, 10, 15));

        panelStats.add(Box.createVerticalGlue());
        panelStats.add(crearItemResumen(FontAwesomeSolid.USERS, "Total Usuarios", "120"));
        panelStats.add(Box.createVerticalStrut(25)); 
        panelStats.add(crearItemResumen(FontAwesomeSolid.CALENDAR_CHECK, "Asistencias Hoy", "85"));
        panelStats.add(Box.createVerticalStrut(25));
        panelStats.add(crearItemResumen(FontAwesomeSolid.CHART_PIE, "Porcentaje", "85%"));
        panelStats.add(Box.createVerticalGlue());

        tarjeta.add(panelStats, BorderLayout.CENTER);

        JButton btnExportar = crearBoton("Exportar a PDF", COLOR_VERDE_BOTON, 0, 38);
        btnExportar.setIcon(FontIcon.of(FontAwesomeSolid.FILE_PDF, 14, Color.WHITE));
        btnExportar.setIconTextGap(8);
        
        JPanel panelBoton = new JPanel(new BorderLayout());
        panelBoton.setOpaque(false);
        panelBoton.setBorder(new EmptyBorder(0, 15, 15, 15));
        panelBoton.add(btnExportar, BorderLayout.SOUTH);

        tarjeta.add(panelBoton, BorderLayout.SOUTH);

        return tarjeta;
    }

    private JPanel crearItemResumen(org.kordamp.ikonli.Ikon icono, String titulo, String valor) {
        JPanel item = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        item.setOpaque(false);
        item.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel lblIcono = new JLabel(FontIcon.of(icono, 26, COLOR_AZUL_BOTON));
        item.add(lblIcono);

        JPanel textos = new JPanel();
        textos.setOpaque(false);
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));

        JLabel lblTit = new JLabel(titulo);
        lblTit.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblTit.setForeground(COLOR_TEXTO_GRIS);

        JLabel lblVal = new JLabel(valor);
        lblVal.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblVal.setForeground(COLOR_TEXTO_OSCURO);

        textos.add(lblTit);
        textos.add(lblVal);

        item.add(textos);
        return item;
    }

    // =====================================================================
    // MÉTODOS AUXILIARES
    // =====================================================================
    private JPanel crearPanelTarjeta() {
        JPanel tarjeta = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.WHITE);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 12, 12));
                
                g2.setColor(COLOR_BORDE);
                g2.setStroke(new BasicStroke(1));
                g2.draw(new RoundRectangle2D.Float(0, 0, getWidth() - 1, getHeight() - 1, 12, 12));
                g2.dispose();
            }
        };
        tarjeta.setOpaque(false);
        return tarjeta;
    }

    private JButton crearBoton(String texto, Color colorFondo, int ancho, int alto) {
        JButton btn = new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 6, 6));
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setBackground(colorFondo);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        if (ancho > 0) btn.setPreferredSize(new Dimension(ancho, alto));

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(colorFondo.darker());
                btn.repaint();
            }
            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(colorFondo);
                btn.repaint();
            }
        });

        return btn;
    }
}