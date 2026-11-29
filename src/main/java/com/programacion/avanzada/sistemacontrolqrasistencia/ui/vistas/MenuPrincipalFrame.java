package com.programacion.avanzada.sistemacontrolqrasistencia.ui.vistas;

import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.swing.FontIcon;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

public class MenuPrincipalFrame extends JFrame {

    // Paleta de colores
    private static final Color COLOR_SIDEBAR = new Color(33, 37, 41); 
    private static final Color COLOR_SIDEBAR_HOVER = new Color(50, 55, 60);
    private static final Color COLOR_NARANJA = new Color(255, 108, 0);
    private static final Color COLOR_FONDO_PRINCIPAL = new Color(250, 251, 252); 
    private static final Color COLOR_TEXTO_CLARO = new Color(240, 240, 240);
    private static final Color COLOR_TEXTO_GRIS = new Color(150, 150, 150);

    private final JPanel contenedorContenido = new JPanel(new BorderLayout());
    private final String usuarioLogueado;
    
    // Lista para controlar qué botón está activo
    private final List<JButton> botonesMenu = new ArrayList<>();

    public MenuPrincipalFrame(String usuarioLogueado) {
        this.usuarioLogueado = usuarioLogueado;
        setTitle("Sistema de Control de Acceso - Panel Principal");
        setSize(1250, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(construirSidebar(), BorderLayout.WEST);
        
        contenedorContenido.setBackground(COLOR_FONDO_PRINCIPAL);
        add(contenedorContenido, BorderLayout.CENTER);

        // Iniciar mostrando el panel de Inicio
        mostrarPanel(new InicioPanel(), botonesMenu.get(0));
    }

    private JPanel construirSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setBackground(COLOR_SIDEBAR);
        sidebar.setPreferredSize(new Dimension(260, 0)); // Un poco más ancho
        sidebar.setLayout(new BorderLayout());

        // --- Cabecera del Sidebar (Logo) ---
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(COLOR_SIDEBAR);
        headerPanel.setBorder(new EmptyBorder(30, 25, 20, 25));
        
        JLabel logo = new JLabel("Autónoma");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        logo.setForeground(COLOR_NARANJA);
        
        JLabel subLogo = new JLabel("Universidad Autónoma del Perú");
        subLogo.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        subLogo.setForeground(COLOR_TEXTO_GRIS);
        
        JPanel logoWrapper = new JPanel();
        logoWrapper.setOpaque(false);
        logoWrapper.setLayout(new BoxLayout(logoWrapper, BoxLayout.Y_AXIS));
        logoWrapper.add(logo);
        logoWrapper.add(Box.createVerticalStrut(5));
        logoWrapper.add(subLogo);
        headerPanel.add(logoWrapper, BorderLayout.CENTER);

        // --- Perfil de Usuario ---
        JPanel perfilPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        perfilPanel.setBackground(COLOR_SIDEBAR);
        perfilPanel.setBorder(new EmptyBorder(0, 25, 30, 25)); // Más espacio abajo
        
        JLabel lblAvatar = new JLabel();
        lblAvatar.setIcon(FontIcon.of(FontAwesomeSolid.USER_CIRCLE, 45, COLOR_TEXTO_CLARO));
        
        JPanel infoUser = new JPanel();
        infoUser.setOpaque(false);
        infoUser.setLayout(new BoxLayout(infoUser, BoxLayout.Y_AXIS));
        
        JLabel lblNombre = new JLabel(usuarioLogueado);
        lblNombre.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblNombre.setForeground(COLOR_TEXTO_CLARO);
        
        JLabel lblRol = new JLabel("Administrador");
        lblRol.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblRol.setForeground(COLOR_TEXTO_GRIS);
        
        infoUser.add(lblNombre);
        infoUser.add(Box.createVerticalStrut(3));
        infoUser.add(lblRol);
        
        perfilPanel.add(lblAvatar);
        perfilPanel.add(infoUser);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.add(headerPanel, BorderLayout.NORTH);
        topPanel.add(perfilPanel, BorderLayout.CENTER);

        // --- Menú de Navegación ---
        JPanel menuPanel = new JPanel();
        menuPanel.setBackground(COLOR_SIDEBAR);
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        menuPanel.setBorder(new EmptyBorder(10, 20, 10, 20)); // Márgenes laterales

        // Creamos los botones y los guardamos en la lista
        JButton btnInicio = crearBotonMenu("Inicio", FontAwesomeSolid.HOME, () -> new InicioPanel());
        JButton btnUsuarios = crearBotonMenu("Usuarios", FontAwesomeSolid.USERS, () -> new RegistroUsuarioPanel());
        JButton btnAsistencia = crearBotonMenu("Asistencia", FontAwesomeSolid.CLOCK, () -> new AsistenciaPanel());
        JButton btnEscanear = crearBotonMenu("Escanear QR", FontAwesomeSolid.QRCODE, () -> new LectorQRPanel());
        JButton btnReportes = crearBotonMenu("Reportes", FontAwesomeSolid.CHART_BAR, () -> new ReportesPanel());
        
        botonesMenu.add(btnInicio);
        botonesMenu.add(btnUsuarios);
        botonesMenu.add(btnAsistencia);
        botonesMenu.add(btnEscanear);
        botonesMenu.add(btnReportes);

        menuPanel.add(btnInicio);
        menuPanel.add(Box.createVerticalStrut(20)); // Espacio entre botones
        menuPanel.add(btnUsuarios);
        menuPanel.add(Box.createVerticalStrut(20));
        menuPanel.add(btnAsistencia);
        menuPanel.add(Box.createVerticalStrut(20));
        menuPanel.add(btnEscanear);
        menuPanel.add(Box.createVerticalStrut(20));
        menuPanel.add(btnReportes);
        
        menuPanel.add(Box.createVerticalGlue()); // Empuja el resto hacia abajo



        sidebar.add(topPanel, BorderLayout.NORTH);
        sidebar.add(menuPanel, BorderLayout.CENTER);

        return sidebar;
    }

    /**
     * Crea un botón personalizado para el menú lateral con efecto hover y estado activo.
     */
    private JButton crearBotonMenu(String texto, org.kordamp.ikonli.Ikon icono, java.util.function.Supplier<JPanel> panelSupplier) {
        JButton btn = new JButton(texto);
        
        // Configuración básica del botón
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setIconTextGap(15);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50)); // Botones más altos
        btn.setBorder(new EmptyBorder(0, 20, 0, 0)); // Margen interno izquierdo
        btn.setForeground(COLOR_TEXTO_GRIS); // Color inicial

        // Icono
        FontIcon fi = FontIcon.of(icono, 18);
        fi.setIconColor(COLOR_TEXTO_GRIS);
        btn.setIcon(fi);

        // Lógica de pintado para fondo naranja/gris
        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        // Usamos un panel de fondo personalizado a través del UI o simplemente pintamos
        btn.setUI(new javax.swing.plaf.basic.BasicButtonUI() {
            @Override
            public void paint(Graphics g, JComponent c) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Si está activo (se controla desde el ActionListener)
                if (Boolean.TRUE.equals(btn.getClientProperty("activo"))) {
                    g2.setColor(COLOR_NARANJA);
                    g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), 12, 12);
                } else if (btn.getModel().isRollover()) {
                    g2.setColor(COLOR_SIDEBAR_HOVER);
                    g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), 12, 12);
                }
                
                g2.dispose();
                super.paint(g, c);
            }
        });

        // Acción al hacer clic
        btn.addActionListener(e -> {
            mostrarPanel(panelSupplier.get(), btn);
        });
        
        // Efectos Hover
        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (!Boolean.TRUE.equals(btn.getClientProperty("activo"))) {
                    btn.setForeground(Color.WHITE);
                    fi.setIconColor(Color.WHITE);
                    btn.repaint();
                }
            }
            @Override
            public void mouseExited(MouseEvent e) {
                if (!Boolean.TRUE.equals(btn.getClientProperty("activo"))) {
                    btn.setForeground(COLOR_TEXTO_GRIS);
                    fi.setIconColor(COLOR_TEXTO_GRIS);
                    btn.repaint();
                }
            }
        });

        return btn;
    }

    /**
     * Cambia el panel central y actualiza el estado visual de los botones del menú.
     */
    private void mostrarPanel(JPanel panel, JButton botonSeleccionado) {
        // 1. Cambiar el contenido central
        contenedorContenido.removeAll();
        contenedorContenido.add(panel, BorderLayout.CENTER);
        contenedorContenido.revalidate();
        contenedorContenido.repaint();

        // 2. Actualizar los estados de los botones
        for (JButton btn : botonesMenu) {
            if (btn == botonSeleccionado) {
                btn.putClientProperty("activo", true);
                btn.setForeground(Color.WHITE);
                // Cambiar color del icono a blanco
                if (btn.getIcon() instanceof FontIcon) {
                    ((FontIcon) btn.getIcon()).setIconColor(Color.WHITE);
                }
            } else {
                btn.putClientProperty("activo", false);
                btn.setForeground(COLOR_TEXTO_GRIS);
                // Cambiar color del icono a gris
                if (btn.getIcon() instanceof FontIcon) {
                    ((FontIcon) btn.getIcon()).setIconColor(COLOR_TEXTO_GRIS);
                }
            }
            btn.repaint();
        }
    }
}