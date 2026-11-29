package com.programacion.avanzada.sistemacontrolqrasistencia.ui.vistas;

import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.swing.FontIcon;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class InicioPanel extends JPanel {

    private static final Color COLOR_FONDO = new Color(250, 251, 252);
    private static final Color COLOR_TEXTO_OSCURO = new Color(33, 37, 41);
    private static final Color COLOR_TEXTO_GRIS = new Color(108, 117, 125);

    public InicioPanel() {
        setBackground(COLOR_FONDO);
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(20, 30, 20, 30));

        add(construirCabecera(), BorderLayout.NORTH);
        add(construirTarjetas(), BorderLayout.CENTER);
    }

    private JPanel construirCabecera() {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(new EmptyBorder(10, 0, 30, 0));

        // Textos de Bienvenida (Izquierda)
        JPanel textos = new JPanel();
        textos.setOpaque(false);
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));

        JLabel lblBienvenida = new JLabel("Bienvenido al Sistema");
        lblBienvenida.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblBienvenida.setForeground(COLOR_TEXTO_OSCURO);

        JLabel lblSub = new JLabel("<html>Sistema de Control de Acceso por QR<br>y Gestión de Asistencia</html>");
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSub.setForeground(COLOR_TEXTO_GRIS);

        textos.add(lblBienvenida);
        textos.add(Box.createVerticalStrut(5));
        textos.add(lblSub);

        // Fecha y Hora (Derecha)
        JPanel fechaHoraPanel = new JPanel();
        fechaHoraPanel.setOpaque(false);
        fechaHoraPanel.setLayout(new BoxLayout(fechaHoraPanel, BoxLayout.Y_AXIS));

        LocalDateTime ahora = LocalDateTime.now();
        DateTimeFormatter formatterFecha = DateTimeFormatter.ofPattern("EEEE, d 'de' MMMM 'de' yyyy", new Locale("es", "ES"));
        DateTimeFormatter formatterHora = DateTimeFormatter.ofPattern("HH:mm a", new Locale("es", "ES"));
        
        String fechaStr = ahora.format(formatterFecha);
        fechaStr = fechaStr.substring(0, 1).toUpperCase() + fechaStr.substring(1); // Capitalizar

        JLabel lblFecha = new JLabel(fechaStr);
        lblFecha.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblFecha.setForeground(COLOR_TEXTO_GRIS);
        lblFecha.setAlignmentX(Component.RIGHT_ALIGNMENT);

        JLabel lblHora = new JLabel(ahora.format(formatterHora));
        lblHora.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblHora.setForeground(COLOR_TEXTO_OSCURO);
        lblHora.setAlignmentX(Component.RIGHT_ALIGNMENT);

        fechaHoraPanel.add(lblFecha);
        fechaHoraPanel.add(Box.createVerticalStrut(5));
        fechaHoraPanel.add(lblHora);

        header.add(textos, BorderLayout.WEST);
        header.add(fechaHoraPanel, BorderLayout.EAST);

        return header;
    }

    private JPanel construirTarjetas() {
        // Panel contenedor con GridLayout 2x2 para las tarjetas
        JPanel gridTarjetas = new JPanel(new GridLayout(2, 2, 20, 20));
        gridTarjetas.setOpaque(false);
        
        // Panel superior para empujar las tarjetas hacia arriba y no ocupen todo el alto
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);
        wrapper.add(gridTarjetas, BorderLayout.NORTH);

        // 1. Usuarios (Azul)
        gridTarjetas.add(crearTarjeta("Usuarios", "Gestiona usuarios", 
                FontAwesomeSolid.USER_FRIENDS, new Color(235, 243, 255), new Color(0, 123, 255),
                () -> { /* Acción para ir a usuarios */ }));

        // 2. Generar QR (Verde)
        gridTarjetas.add(crearTarjeta("Generar QR", "Crea códigos QR", 
                FontAwesomeSolid.QRCODE, new Color(232, 248, 237), new Color(40, 167, 69),
                () -> { /* Acción */ }));

        // 3. Registrar Asistencia (Morado)
        gridTarjetas.add(crearTarjeta("Registrar Asistencia", "Control de ingreso", 
                FontAwesomeSolid.CLIPBOARD_CHECK, new Color(243, 235, 255), new Color(111, 66, 193),
                () -> { /* Acción */ }));

        // 4. Reportes (Naranja)
        gridTarjetas.add(crearTarjeta("Reportes", "Estadísticas y reportes", 
                FontAwesomeSolid.CHART_PIE, new Color(255, 243, 235), new Color(253, 126, 20),
                () -> { /* Acción */ }));

        return wrapper;
    }

    private JPanel crearTarjeta(String titulo, String subtitulo, org.kordamp.ikonli.Ikon icono, 
                                Color colorFondoTarjeta, Color colorIcono, Runnable accion) {
        
        JPanel tarjeta = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(colorFondoTarjeta);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 15, 15));
                g2.dispose();
            }
        };
        tarjeta.setOpaque(false);
        tarjeta.setBorder(new EmptyBorder(20, 20, 20, 20));
        tarjeta.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Icono en un cuadrado redondeado
        JPanel iconoWrapper = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(colorIcono);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 12, 12));
                
                // Dibujamos el icono blanco en el centro
                FontIcon fi = FontIcon.of(icono, 28, Color.WHITE);
                fi.paintIcon(this, g2, (getWidth() - 28) / 2, (getHeight() - 28) / 2);
                
                g2.dispose();
            }
        };
        iconoWrapper.setOpaque(false);
        iconoWrapper.setPreferredSize(new Dimension(60, 60));

        // Textos
        JPanel textos = new JPanel();
        textos.setOpaque(false);
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        textos.setBorder(new EmptyBorder(0, 20, 0, 0));

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitulo.setForeground(COLOR_TEXTO_OSCURO);

        JLabel lblSub = new JLabel(subtitulo);
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblSub.setForeground(COLOR_TEXTO_GRIS);

        textos.add(lblTitulo);
        textos.add(Box.createVerticalStrut(5));
        textos.add(lblSub);

        tarjeta.add(iconoWrapper, BorderLayout.WEST);
        tarjeta.add(textos, BorderLayout.CENTER);

        // Efecto click
        tarjeta.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                accion.run();
            }
            @Override
            public void mouseEntered(MouseEvent e) {
                tarjeta.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(colorIcono, 2, true),
                        new EmptyBorder(18, 18, 18, 18)
                ));
            }
            @Override
            public void mouseExited(MouseEvent e) {
                tarjeta.setBorder(new EmptyBorder(20, 20, 20, 20));
            }
        });

        return tarjeta;
    }
}