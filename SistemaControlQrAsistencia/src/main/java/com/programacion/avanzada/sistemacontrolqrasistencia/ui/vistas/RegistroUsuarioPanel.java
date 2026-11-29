package com.programacion.avanzada.sistemacontrolqrasistencia.ui.vistas;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.programacion.avanzada.sistemacontrolqrasistencia.ui.util.ValidadorUI;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.swing.FontIcon;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;

public class RegistroUsuarioPanel extends JPanel {

    // Colores extraídos de la imagen
    private static final Color COLOR_FONDO = new Color(245, 247, 250);
    private static final Color COLOR_TARJETA = Color.WHITE;
    private static final Color COLOR_BORDE = new Color(225, 228, 232);
    private static final Color COLOR_TEXTO_OSCURO = new Color(33, 37, 41);
    private static final Color COLOR_TEXTO_GRIS = new Color(108, 117, 125);
    private static final Color COLOR_AZUL_BOTON = new Color(13, 110, 253);
    private static final Color COLOR_GRIS_BOTON = new Color(108, 117, 125);
    private static final Color COLOR_NARANJA_BOTON = new Color(253, 126, 20);

    private JTextField txtCodigo, txtNombres, txtApellidos, txtCorreo, txtCarrera;
    private JComboBox<String> cmbTipo;
    private JLabel lblQRCode;

    public RegistroUsuarioPanel() {
        setBackground(COLOR_FONDO);
        // Layout principal para centrar todo el bloque
        setLayout(new GridBagLayout()); 
        setBorder(new EmptyBorder(20, 20, 20, 20));

        // Contenedor principal que agrupa las dos tarjetas
        JPanel contenedorPrincipal = new JPanel(new BorderLayout(20, 0)); // 20px de separación entre tarjetas
        contenedorPrincipal.setOpaque(false);

        // 1. Panel Izquierdo (Formulario)
        contenedorPrincipal.add(construirTarjetaFormulario(), BorderLayout.CENTER);

        // 2. Panel Derecho (Vista Previa QR)
        contenedorPrincipal.add(construirTarjetaVistaPrevia(), BorderLayout.EAST);

        add(contenedorPrincipal);
    }

    // =====================================================================
    // TARJETA IZQUIERDA (FORMULARIO)
    // =====================================================================
    private JPanel construirTarjetaFormulario() {
        JPanel tarjeta = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(COLOR_TARJETA);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 15, 15));
                g2.dispose();
            }
        };
        tarjeta.setOpaque(false);
        tarjeta.setLayout(new BoxLayout(tarjeta, BoxLayout.Y_AXIS)); // Apilado vertical
        tarjeta.setBorder(new EmptyBorder(25, 30, 25, 30));

        // --- Cabecera de la tarjeta ---
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        headerPanel.setOpaque(false);
        
        JLabel iconoHeader = new JLabel();
        iconoHeader.setIcon(FontIcon.of(FontAwesomeSolid.USER_PLUS, 24, COLOR_AZUL_BOTON));
        
        JLabel lblTitulo = new JLabel("Registro de Nuevo Usuario");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitulo.setForeground(COLOR_TEXTO_OSCURO);
        lblTitulo.setBorder(new EmptyBorder(0, 10, 0, 0));

        headerPanel.add(iconoHeader);
        headerPanel.add(lblTitulo);
        headerPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        tarjeta.add(headerPanel);
        tarjeta.add(Box.createVerticalStrut(20)); // Espacio debajo del título

        // --- Campos del formulario ---
        txtCodigo = new JTextField("202100123");
        txtNombres = new JTextField("Juan Manuel");
        txtApellidos = new JTextField("Suica Arotinco");
        txtCorreo = new JTextField("juan.suica@autonoma.edu.pe");
        txtCarrera = new JTextField("Ingeniería de Sistemas");
        
        cmbTipo = new JComboBox<>(new String[]{"Estudiante", "Docente", "Administrativo"});
        cmbTipo.addActionListener(e -> actualizarCamposTipo());

        agregarCampoVertical(tarjeta, "Tipo de usuario", cmbTipo);
        agregarCampoVertical(tarjeta, "Código / DNI", txtCodigo);
        agregarCampoVertical(tarjeta, "Nombres", txtNombres);
        agregarCampoVertical(tarjeta, "Apellidos", txtApellidos);
        agregarCampoVertical(tarjeta, "Correo", txtCorreo);
        agregarCampoVertical(tarjeta, "Carrera / Área", txtCarrera);

        tarjeta.add(Box.createVerticalStrut(15)); // Espacio antes de los botones

        // --- Botones ---
        JPanel botonesPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        botonesPanel.setOpaque(false);
        botonesPanel.setAlignmentX(Component.LEFT_ALIGNMENT); // Alineado a la izquierda dentro del BoxLayout
        
        JButton btnLimpiar = crearBoton("Limpiar", COLOR_GRIS_BOTON);
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        
        JButton btnGuardar = crearBoton("Guardar", COLOR_NARANJA_BOTON);
        btnGuardar.addActionListener(e -> onGuardar());

        botonesPanel.add(btnLimpiar);
        botonesPanel.add(btnGuardar);

        // Envolver los botones para que no se estiren en el BoxLayout
        JPanel wrapperBotones = new JPanel(new BorderLayout());
        wrapperBotones.setOpaque(false);
        wrapperBotones.add(botonesPanel, BorderLayout.EAST);
        wrapperBotones.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        tarjeta.add(wrapperBotones);

        return tarjeta;
    }

    // Método auxiliar para agregar campos en BoxLayout vertical
    private void agregarCampoVertical(JPanel panel, String label, JComponent comp) {
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lbl.setForeground(COLOR_TEXTO_GRIS);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        comp.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        comp.setForeground(COLOR_TEXTO_OSCURO);
        if (comp instanceof JTextField) {
            ((JTextField) comp).setBackground(new Color(248, 249, 250));
        }
        
        // Forzar altura del componente
        comp.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        comp.setPreferredSize(new Dimension(comp.getPreferredSize().width, 36));
        comp.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(lbl);
        panel.add(Box.createVerticalStrut(5)); // Espacio entre label y campo
        panel.add(comp);
        panel.add(Box.createVerticalStrut(10)); // Espacio entre campos
    }

    // =====================================================================
    // TARJETA DERECHA (VISTA PREVIA QR)
    // =====================================================================
    private JPanel construirTarjetaVistaPrevia() {
        JPanel tarjeta = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(COLOR_TARJETA);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 15, 15));
                g2.dispose();
            }
        };
        tarjeta.setOpaque(false);
        tarjeta.setLayout(new BoxLayout(tarjeta, BoxLayout.Y_AXIS));
        tarjeta.setBorder(new EmptyBorder(25, 20, 25, 20));
        
        // Ancho fijo para la tarjeta derecha
        tarjeta.setPreferredSize(new Dimension(280, 0));

        // 1. Avatar (Icono grande)
        JLabel lblAvatar = new JLabel();
        lblAvatar.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblAvatar.setIcon(FontIcon.of(FontAwesomeSolid.USER_CIRCLE, 100, new Color(176, 190, 197)));
        
        tarjeta.add(Box.createVerticalStrut(20));
        tarjeta.add(lblAvatar);
        tarjeta.add(Box.createVerticalStrut(25));

        // 2. Contenedor del QR
        lblQRCode = new JLabel("Esperando datos...", SwingConstants.CENTER);
        lblQRCode.setOpaque(true);
        lblQRCode.setBackground(Color.WHITE);
        lblQRCode.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblQRCode.setMaximumSize(new Dimension(220, 220));
        lblQRCode.setPreferredSize(new Dimension(220, 220));
        lblQRCode.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDE, 1, true),
                new EmptyBorder(10, 10, 10, 10)
        ));
        
        tarjeta.add(lblQRCode);
        tarjeta.add(Box.createVerticalStrut(20));

        // 3. Botón Generar QR
        JButton btnGenerarQR = crearBoton("Generar QR", COLOR_AZUL_BOTON);
        btnGenerarQR.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnGenerarQR.setMaximumSize(new Dimension(220, 40));
        btnGenerarQR.setPreferredSize(new Dimension(220, 40));
        btnGenerarQR.addActionListener(e -> generarCodigoQR());
        
        tarjeta.add(btnGenerarQR);

        return tarjeta;
    }

    private JButton crearBoton(String texto, Color colorFondo) {
        JButton btn = new JButton(texto) {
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
        btn.setBackground(colorFondo);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(100, 36));

        // Hover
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

    // =====================================================================
    // LÓGICA DE LA VISTA
    // =====================================================================
    private void actualizarCamposTipo() {
        String tipo = (String) cmbTipo.getSelectedItem();
        if ("Estudiante".equals(tipo)) {
            txtCarrera.setText("Ingeniería de Sistemas");
        } else if ("Docente".equals(tipo)) {
            txtCarrera.setText("Ciencias de la Computación");
        }
    }

    private void limpiarFormulario() {
        txtCodigo.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
        txtCorreo.setText("");
        txtCarrera.setText("");
        cmbTipo.setSelectedIndex(0);
        lblQRCode.setIcon(null);
        lblQRCode.setText("Esperando datos...");
    }

    private void onGuardar() {
        if (ValidadorUI.camposVacios(txtCodigo, txtNombres, txtApellidos, txtCorreo, txtCarrera)) {
            ValidadorUI.mostrarError("Todos los campos son obligatorios.");
            return;
        }
        if (!ValidadorUI.emailValido(txtCorreo.getText())) {
            ValidadorUI.mostrarError("El correo no es válido.");
            return;
        }
        if (lblQRCode.getIcon() == null) {
            ValidadorUI.mostrarError("Debe generar el código QR antes de guardar.");
            return;
        }

        // TODO: Enviar datos a la Capa Lógica (Controlador)
        ValidadorUI.mostrarInfo("Usuario registrado correctamente.\n");
    }

    private void generarCodigoQR() {
        String codigo = txtCodigo.getText().trim();
        if (codigo.isEmpty()) {
            ValidadorUI.mostrarError("Ingrese un código para generar el QR.");
            return;
        }

        try {
            // Generar QR usando ZXing
            String contenidoQR = "AUTONOMA-" + codigo;
            QRCodeWriter qrWriter = new QRCodeWriter();
            BitMatrix matrix = qrWriter.encode(contenidoQR, BarcodeFormat.QR_CODE, 200, 200);
            BufferedImage qrImage = MatrixToImageWriter.toBufferedImage(matrix);

            lblQRCode.setIcon(new ImageIcon(qrImage));
            lblQRCode.setText(""); // Quitar el texto de espera
            
        } catch (WriterException ex) {
            ValidadorUI.mostrarError("Error al generar el código QR: " + ex.getMessage());
        }
    }
}