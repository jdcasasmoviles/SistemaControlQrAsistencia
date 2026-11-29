package com.programacion.avanzada.sistemacontrolqrasistencia.ui.vistas;

import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.swing.FontIcon;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;

public class LectorQRPanel extends JPanel {

    // Paleta de colores basada en la imagen (Modo Oscuro)
    private static final Color COLOR_FONDO_OSCURO = new Color(30, 41, 59); // Fondo general
    private static final Color COLOR_PANEL_LATERAL = new Color(15, 23, 42); // Sidebar
    private static final Color COLOR_PANEL_CENTRAL = new Color(30, 41, 59); // Escáner
    private static final Color COLOR_PANEL_DERECHO = new Color(30, 41, 59); // Resultados
    private static final Color COLOR_AZUL_BOTON = new Color(59, 130, 246); // Azul primario
    private static final Color COLOR_VERDE_EXITO = new Color(34, 197, 94); // Verde "Acceso Permitido"
    private static final Color COLOR_TEXTO_BLANCO = Color.WHITE;
    private static final Color COLOR_TEXTO_GRIS = new Color(148, 163, 184);
    private static final Color COLOR_BORDE_AZUL = new Color(56, 189, 248); // Marcos del escáner

    public LectorQRPanel() {
        setBackground(COLOR_FONDO_OSCURO);
        setLayout(new BorderLayout());

        // Contenedor central y derecho para dividir el resto de la pantalla
        JPanel panelContenido = new JPanel(new GridBagLayout());
        panelContenido.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1.0;

        // 2. Área del Escáner (Centro)
        gbc.gridx = 0;
        gbc.weightx = 0.65;
        panelContenido.add(construirAreaEscaner(), gbc);

        // 3. Panel de Resultados (Derecha)
        gbc.gridx = 1;
        gbc.weightx = 0.35;
        panelContenido.add(construirPanelResultados(), gbc);

        add(panelContenido, BorderLayout.CENTER);
    }

    private JButton crearBotonSidebar(String texto, org.kordamp.ikonli.Ikon icono, boolean activo, Runnable accion) {
        JButton btn = new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (activo) {
                    g2.setColor(COLOR_AZUL_BOTON);
                    g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 10, 10));
                } else if (getModel().isRollover()) {
                    g2.setColor(new Color(255, 255, 255, 20));
                    g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 10, 10));
                }
                
                g2.dispose();
                super.paintComponent(g);
            }
        };
        
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setForeground(activo ? COLOR_TEXTO_BLANCO : COLOR_TEXTO_GRIS);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setIconTextGap(15);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        btn.setBorder(new EmptyBorder(0, 15, 0, 0));
        
        FontIcon fi = FontIcon.of(icono, 18);
        fi.setIconColor(activo ? COLOR_TEXTO_BLANCO : COLOR_TEXTO_GRIS);
        btn.setIcon(fi);

        btn.addActionListener(e -> accion.run());
        
        // Hover
        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (!activo) {
                    btn.setForeground(COLOR_TEXTO_BLANCO);
                    fi.setIconColor(COLOR_TEXTO_BLANCO);
                    btn.repaint();
                }
            }
            @Override
            public void mouseExited(MouseEvent e) {
                if (!activo) {
                    btn.setForeground(COLOR_TEXTO_GRIS);
                    fi.setIconColor(COLOR_TEXTO_GRIS);
                    btn.repaint();
                }
            }
        });

        return btn;
    }

    // =====================================================================
    // 2. ÁREA DE ESCANEO (CENTRO)
    // =====================================================================
    private JPanel construirAreaEscaner() {
        JPanel panelEscaneo = new JPanel(new GridBagLayout());
        panelEscaneo.setBackground(COLOR_PANEL_CENTRAL);
        panelEscaneo.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Contenedor del marco de escaneo
        JPanel marcoEscaner = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Fondo del marco
                g2.setColor(new Color(15, 23, 42)); // Fondo más oscuro
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 15, 15));

                // Dibujar esquinas azules
                g2.setColor(COLOR_BORDE_AZUL);
                g2.setStroke(new BasicStroke(3, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                int largoEsquina = 30;
                int margen = 15;

                // Esquina superior izquierda
                g2.drawLine(margen, margen, margen + largoEsquina, margen);
                g2.drawLine(margen, margen, margen, margen + largoEsquina);
                // Esquina superior derecha
                g2.drawLine(getWidth() - margen, margen, getWidth() - margen - largoEsquina, margen);
                g2.drawLine(getWidth() - margen, margen, getWidth() - margen, margen + largoEsquina);
                // Esquina inferior izquierda
                g2.drawLine(margen, getHeight() - margen, margen + largoEsquina, getHeight() - margen);
                g2.drawLine(margen, getHeight() - margen, margen, getHeight() - margen - largoEsquina);
                // Esquina inferior derecha
                g2.drawLine(getWidth() - margen, getHeight() - margen, getWidth() - margen - largoEsquina, getHeight() - margen);
                g2.drawLine(getWidth() - margen, getHeight() - margen, getWidth() - margen, getHeight() - margen - largoEsquina);
                
                g2.dispose();
            }
        };
        marcoEscaner.setOpaque(false);
        marcoEscaner.setPreferredSize(new Dimension(300, 300));
        marcoEscaner.setLayout(new GridBagLayout());

        // Imagen del QR en el centro
        // NOTA: Para que se vea exactamente como la imagen, aquí deberías cargar una imagen de QR
        // de tus resources. Como placeholder, dibujamos un icono grande de QR.
        JLabel lblQR = new JLabel();
        lblQR.setIcon(FontIcon.of(FontAwesomeSolid.QRCODE, 180, Color.WHITE));
        marcoEscaner.add(lblQR);

        panelEscaneo.add(marcoEscaner);
        return panelEscaneo;
    }

    // =====================================================================
    // 3. PANEL DE RESULTADOS (DERECHA)
    // =====================================================================
    private JPanel construirPanelResultados() {
        JPanel panelResultados = new JPanel();
        panelResultados.setBackground(COLOR_PANEL_DERECHO);
        panelResultados.setLayout(new BoxLayout(panelResultados, BoxLayout.Y_AXIS));
        panelResultados.setBorder(new EmptyBorder(30, 30, 30, 30));

        // 1. Icono de Check (Verde)
        JLabel lblCheck = new JLabel();
        lblCheck.setIcon(FontIcon.of(FontAwesomeSolid.CHECK, 40, Color.WHITE));
        lblCheck.setOpaque(true);
        lblCheck.setBackground(COLOR_VERDE_EXITO);
        lblCheck.setHorizontalAlignment(SwingConstants.CENTER);
        lblCheck.setMaximumSize(new Dimension(70, 70));
        lblCheck.setPreferredSize(new Dimension(70, 70));
        // Hacerlo redondo
        lblCheck.setBorder(BorderFactory.createLineBorder(COLOR_VERDE_EXITO, 1, true));
        // NOTA: Para que sea un círculo perfecto, se necesitaría personalizar el paintComponent,
        // pero un borde redondeado con dimensiones iguales da el efecto.
        
        // Wrapper para centrar el icono
        JPanel wrapperCheck = new JPanel(new FlowLayout(FlowLayout.CENTER));
        wrapperCheck.setOpaque(false);
        wrapperCheck.setAlignmentX(Component.CENTER_ALIGNMENT);
        wrapperCheck.add(lblCheck);
        
        // Si quieres que el fondo sea un círculo perfecto, usamos un panel personalizado:
        JPanel circuloVerde = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(COLOR_VERDE_EXITO);
                g2.fillOval(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        circuloVerde.setOpaque(false);
        circuloVerde.setLayout(new GridBagLayout());
        circuloVerde.setPreferredSize(new Dimension(70, 70));
        circuloVerde.setMaximumSize(new Dimension(70, 70));
        JLabel iconoCheck = new JLabel(FontIcon.of(FontAwesomeSolid.CHECK, 36, Color.WHITE));
        circuloVerde.add(iconoCheck);
        
        panelResultados.add(Box.createVerticalStrut(20));
        panelResultados.add(circuloVerde);
        panelResultados.add(Box.createVerticalStrut(20));

        // 2. Texto "¡Acceso Registrado!"
        JLabel lblTitulo = new JLabel("¡Acceso Registrado!");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitulo.setForeground(COLOR_VERDE_EXITO);
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelResultados.add(lblTitulo);
        panelResultados.add(Box.createVerticalStrut(20));

        // 3. Detalles del Usuario (Texto a la izquierda, valores a la derecha)
        JPanel detallesPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        detallesPanel.setOpaque(false);
        detallesPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        detallesPanel.setMaximumSize(new Dimension(300, 100));

        agregarDetalle(detallesPanel, "Nombre:", "Juan Manuel Suica");
        agregarDetalle(detallesPanel, "Tipo:", "Estudiante");
        agregarDetalle(detallesPanel, "Fecha:", "12/05/2026");
        agregarDetalle(detallesPanel, "Hora:", "10:24:15");

        panelResultados.add(detallesPanel);
        panelResultados.add(Box.createVerticalStrut(30));

        // 4. Botón "Acceso Permitido"
        JButton btnAcceso = new JButton("Acceso Permitido") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 10, 10));
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btnAcceso.setBackground(COLOR_VERDE_EXITO);
        btnAcceso.setForeground(Color.WHITE);
        btnAcceso.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnAcceso.setBorderPainted(false);
        btnAcceso.setContentAreaFilled(false);
        btnAcceso.setFocusPainted(false);
        btnAcceso.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnAcceso.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnAcceso.setMaximumSize(new Dimension(250, 45));
        btnAcceso.setPreferredSize(new Dimension(250, 45));

        // Hover
        btnAcceso.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btnAcceso.setBackground(COLOR_VERDE_EXITO.darker());
                btnAcceso.repaint();
            }
            @Override
            public void mouseExited(MouseEvent e) {
                btnAcceso.setBackground(COLOR_VERDE_EXITO);
                btnAcceso.repaint();
            }
        });

        panelResultados.add(btnAcceso);
        panelResultados.add(Box.createVerticalGlue());

        return panelResultados;
    }

    private void agregarDetalle(JPanel panel, String label, String valor) {
        JLabel lblLabel = new JLabel(label);
        lblLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblLabel.setForeground(COLOR_TEXTO_GRIS);

        JLabel lblValor = new JLabel(valor);
        lblValor.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblValor.setForeground(COLOR_TEXTO_BLANCO);

        panel.add(lblLabel);
        panel.add(lblValor);
    }
}