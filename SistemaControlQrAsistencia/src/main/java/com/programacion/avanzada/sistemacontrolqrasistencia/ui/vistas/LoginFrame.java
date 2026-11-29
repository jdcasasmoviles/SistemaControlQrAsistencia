package com.programacion.avanzada.sistemacontrolqrasistencia.ui.vistas;

import com.programacion.avanzada.sistemacontrolqrasistencia.ui.util.ValidadorUI;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.swing.FontIcon;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

public class LoginFrame extends JFrame {

    // Colores para el diseño oscuro sobre imagen
    private static final Color COLOR_FONDO_TARJETA = new Color(30, 45, 60, 220);
    private static final Color COLOR_TEXTO_BLANCO = Color.WHITE;
    private static final Color COLOR_TEXTO_GRIS = new Color(200, 200, 200);
    private static final Color COLOR_BOTON_AZUL = new Color(0, 120, 215);
    private static final Color COLOR_LINK = new Color(150, 200, 255);
    private static final Color COLOR_BORDE_CAMPO = new Color(255, 255, 255, 80);

    private JTextField txtUsuario;
    private JPasswordField txtClave;

    public LoginFrame() {
        setTitle("Sistema de Control de Acceso");
        setSize(1000, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // 1. Panel de fondo con la imagen del campus
        ImagePanel panelFondo = new ImagePanel("/images/fondo.jpg");
        panelFondo.setLayout(new GridBagLayout()); // Para centrar la tarjeta de login
        setContentPane(panelFondo);

        // 2. Construir y añadir la tarjeta de login centrada
        panelFondo.add(construirTarjetaLogin());
    }

    // =====================================================================
    // CONSTRUCCIÓN DE LA TARJETA DE LOGIN
    // =====================================================================
    private JPanel construirTarjetaLogin() {
        JPanel tarjeta = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(COLOR_FONDO_TARJETA);
                // Dibujar rectángulo redondeado
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 20, 20));
                g2.dispose();
            }
        };
        tarjeta.setOpaque(false);
        tarjeta.setBorder(new EmptyBorder(40, 50, 40, 50));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.gridx = 0;

        // --- Título ---
        JLabel lblTitulo = new JLabel("Iniciar Sesión", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulo.setForeground(COLOR_TEXTO_BLANCO);
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 25, 0);
        tarjeta.add(lblTitulo, gbc);

        // --- Campo Usuario ---
        txtUsuario = crearCampoTextoConIcono("Usuario o código", FontAwesomeSolid.USER);
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 15, 0);
        tarjeta.add(txtUsuario, gbc);

        // --- Campo Contraseña ---
        txtClave = crearCampoPasswordConIcono("Contraseña", FontAwesomeSolid.LOCK);
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 15, 0);
        tarjeta.add(txtClave, gbc);

        // --- Checkbox Recordar ---
        JCheckBox chkRecordar = new JCheckBox("Recordar usuario");
        chkRecordar.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        chkRecordar.setForeground(COLOR_TEXTO_GRIS);
        chkRecordar.setOpaque(false);
        chkRecordar.setFocusPainted(false);
        gbc.gridy = 3;
        gbc.insets = new Insets(0, 0, 20, 0);
        tarjeta.add(chkRecordar, gbc);

        // --- Botón Ingresar ---
        JButton btnLogin = crearBotonIngresar();
        gbc.gridy = 4;
        gbc.insets = new Insets(0, 0, 15, 0);
        tarjeta.add(btnLogin, gbc);

        // --- Link Olvidaste contraseña ---
        JLabel lblOlvido = new JLabel("¿Olvidaste tu contraseña?", SwingConstants.CENTER);
        lblOlvido.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblOlvido.setForeground(COLOR_LINK);
        lblOlvido.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lblOlvido.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                lblOlvido.setText("<html><u>¿Olvidaste tu contraseña?</u></html>");
            }
            @Override
            public void mouseExited(MouseEvent e) {
                lblOlvido.setText("¿Olvidaste tu contraseña?");
            }
        });
        gbc.gridy = 5;
        tarjeta.add(lblOlvido, gbc);

        // Eventos
        btnLogin.addActionListener(e -> onLogin());
        txtClave.addActionListener(e -> onLogin());

        return tarjeta;
    }

    // =====================================================================
    // MÉTODOS AUXILIARES
    // =====================================================================

    private JTextField crearCampoTextoConIcono(String placeholder, org.kordamp.ikonli.Ikon icono) {
        JTextField campo = new JTextField() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                
                // Dibujar icono
                FontIcon fi = FontIcon.of(icono, 16);
                fi.setIconColor(COLOR_TEXTO_GRIS);
                fi.paintIcon(this, g2, 10, (getHeight() - 16) / 2);

                // Dibujar placeholder
                if (getText().isEmpty() && !hasFocus()) {
                    g2.setColor(COLOR_TEXTO_GRIS);
                    g2.setFont(getFont());
                    g2.drawString(placeholder, 35, getHeight() / 2 + 5);
                }
                g2.dispose();
            }
        };
        configurarCampoBase(campo);
        return campo;
    }

    private JPasswordField crearCampoPasswordConIcono(String placeholder, org.kordamp.ikonli.Ikon icono) {
        JPasswordField campo = new JPasswordField() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                
                FontIcon fi = FontIcon.of(icono, 16);
                fi.setIconColor(COLOR_TEXTO_GRIS);
                fi.paintIcon(this, g2, 10, (getHeight() - 16) / 2);

                if (getPassword().length == 0 && !hasFocus()) {
                    g2.setColor(COLOR_TEXTO_GRIS);
                    g2.setFont(getFont());
                    g2.drawString(placeholder, 35, getHeight() / 2 + 5);
                }
                g2.dispose();
            }
        };
        configurarCampoBase(campo);
        return campo;
    }

    private void configurarCampoBase(JTextField campo) {
        campo.setPreferredSize(new Dimension(300, 40));
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        campo.setForeground(COLOR_TEXTO_BLANCO);
        campo.setBackground(new Color(40, 55, 70));
        campo.setCaretColor(COLOR_TEXTO_BLANCO);
        
        // Borde redondeado y margen izquierdo para el icono
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDE_CAMPO, 1, true),
                new EmptyBorder(5, 35, 5, 10)
        ));
    }

    private JButton crearBotonIngresar() {
        JButton boton = new JButton("Ingresar") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                g2.setColor(getBackground());
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 10, 10));
                
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("Segoe UI", Font.BOLD, 15));
                FontMetrics fm = g2.getFontMetrics();
                int textX = (getWidth() - fm.stringWidth(getText())) / 2;
                int textY = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
                g2.drawString(getText(), textX, textY);
                g2.dispose();
            }
        };
        boton.setBackground(COLOR_BOTON_AZUL);
        boton.setForeground(Color.WHITE);
        boton.setPreferredSize(new Dimension(300, 42));
        boton.setBorderPainted(false);
        boton.setContentAreaFilled(false);
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        boton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                boton.setBackground(COLOR_BOTON_AZUL.darker());
                boton.repaint();
            }
            @Override
            public void mouseExited(MouseEvent e) {
                boton.setBackground(COLOR_BOTON_AZUL);
                boton.repaint();
            }
        });

        return boton;
    }

    // =====================================================================
    // LÓGICA DE LOGIN
    // =====================================================================
    private void onLogin() {
        String usuario = txtUsuario.getText().trim();
        String clave = new String(txtClave.getPassword());

        if (ValidadorUI.camposVacios(txtUsuario, txtClave)) {
            ValidadorUI.mostrarError("Debe completar usuario y contraseña.");
            return;
        }
new MenuPrincipalFrame(usuario).setVisible(true);
            dispose();
        // Lógica simulada para pruebas
        if (usuario.equals("admin") && clave.equals("admin")) {
            new MenuPrincipalFrame(usuario).setVisible(true);
            dispose();
        } else {
            ValidadorUI.mostrarError("Credenciales incorrectas. Prueba con admin/admin");
        }
    }

    // =====================================================================
    // CLASE INTERNA PARA DIBUJAR LA IMAGEN DE FONDO
    // =====================================================================
    class ImagePanel extends JPanel {
        private Image backgroundImage;

        public ImagePanel(String resourcePath) {
            try {
                InputStream is = getClass().getResourceAsStream(resourcePath);
                if (is != null) {
                    backgroundImage = ImageIO.read(is);
                }
            } catch (IOException e) {
                System.out.println("No se pudo cargar la imagen: " + resourcePath);
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                // Escalar la imagen para cubrir todo el panel manteniendo proporción
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            } else {
                // Fondo de respaldo si no se encuentra la imagen
                g.setColor(new Color(40, 45, 60));
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        }
    }
}