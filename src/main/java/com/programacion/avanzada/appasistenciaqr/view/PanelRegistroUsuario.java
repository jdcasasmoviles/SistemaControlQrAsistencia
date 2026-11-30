package com.programacion.avanzada.appasistenciaqr.view;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class PanelRegistroUsuario extends JPanel {
    private final JTextField txtNombre = UITheme.textField();
    private final JTextField txtCodigo = UITheme.textField();
    private final JTextField txtCorreo = UITheme.textField();
    private final JComboBox<String> cmbTipo = new JComboBox<>(
            new String[]{"Estudiante", "Docente", "Administrativo"});
    private final JTextField txtCarrera = UITheme.textField();
    private final JTextField txtCiclo = UITheme.textField();
    private final JTextField txtDepartamento = UITheme.textField();
    private final JTextField txtArea = UITheme.textField();
    private final JLabel lblCarrera = UITheme.fieldLabel("Carrera profesional");
    private final JLabel lblCiclo = UITheme.fieldLabel("Ciclo académico");
    private final JLabel lblDepartamento = UITheme.fieldLabel("Departamento");
    private final JLabel lblArea = UITheme.fieldLabel("Área administrativa");
    private final JButton btnRegistrar = UITheme.primaryButton("Registrar y generar QR");
    
    // --- NUEVO: Botón para descargar ---
    private final JButton btnDescargarQR = UITheme.ghostButton("Descargar QR");
    private String rutaQRActual = null; // Guarda la ruta temporalmente para el controlador

    private final JTextArea txtResultado = new JTextArea(7, 25);
    private final JLabel lblImagenQR = new JLabel("", SwingConstants.CENTER);

    public PanelRegistroUsuario() {
        setLayout(new BorderLayout(18, 18));
        setBackground(UITheme.BG_APP);
        setBorder(BorderFactory.createEmptyBorder(10, 4, 4, 4));

        JPanel heading = UITheme.pageHeading("Registro de usuarios",
                "Completa los datos para registrar a un integrante de la comunidad académica.");
        heading.add(new JLabel(UIIcons.userPlus(23, UITheme.PRIMARY_LIGHT)), 0);
        add(heading, BorderLayout.NORTH);
        
        btnRegistrar.setIcon(UIIcons.qr(17, Color.WHITE));
        btnRegistrar.setIconTextGap(10);

        // Configuración del botón de descarga (inicialmente oculto)
        btnDescargarQR.setIcon(UIIcons.download(16, UITheme.PRIMARY));
        btnDescargarQR.setIconTextGap(8);
        btnDescargarQR.setVisible(false);

        JPanel form = UITheme.card(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 8, 8, 8);
        c.anchor = GridBagConstraints.WEST;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        int r = 0;
        agregarCampo(form, c, r++, iconLabel("Tipo de usuario", UIIcons.userCircle(14, UITheme.PRIMARY_LIGHT)), cmbTipo);
        agregarCampo(form, c, r++, iconLabel("Nombre completo", UIIcons.users(14, UITheme.PRIMARY_LIGHT)), txtNombre);
        agregarCampo(form, c, r++, iconLabel("Código de identificación", UIIcons.idCard(14, UITheme.PRIMARY_LIGHT)), txtCodigo);
        agregarCampo(form, c, r++, iconLabel("Correo electrónico", UIIcons.envelope(14, UITheme.PRIMARY_LIGHT)), txtCorreo);
        agregarCampo(form, c, r++, lblCarrera, txtCarrera);
        agregarCampo(form, c, r++, lblCiclo, txtCiclo);
        agregarCampo(form, c, r++, lblDepartamento, txtDepartamento);
        agregarCampo(form, c, r++, lblArea, txtArea);

        cmbTipo.setFont(UITheme.FONT_BODY);
        cmbTipo.setBackground(Color.WHITE);
        cmbTipo.setPreferredSize(new Dimension(220, 40));

        lblImagenQR.setPreferredSize(new Dimension(200, 200));
        lblImagenQR.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel result = UITheme.card(new BorderLayout(8, 12));
        JLabel resultTitle = UITheme.sectionTitle("Resultado del registro");
        resultTitle.setIcon(UIIcons.qr(17, UITheme.PRIMARY_LIGHT));
        resultTitle.setIconTextGap(9);
        JLabel resultHint = new JLabel("El código QR generado se mostrará aquí.", UIIcons.info(14, UITheme.PRIMARY_LIGHT), SwingConstants.LEFT);
        resultHint.setFont(UITheme.FONT_BODY);
        resultHint.setForeground(UITheme.TEXT_MUTED);
        
        JPanel resultHead = new JPanel();
        resultHead.setOpaque(false);
        resultHead.setLayout(new BoxLayout(resultHead, BoxLayout.Y_AXIS));
        resultHead.add(resultTitle);
        resultHead.add(Box.createVerticalStrut(5));
        resultHead.add(resultHint);
        
        txtResultado.setEditable(false);
        txtResultado.setLineWrap(true);
        txtResultado.setWrapStyleWord(true);
        txtResultado.setFont(UITheme.FONT_MONO);
        txtResultado.setForeground(UITheme.TEXT_PRIMARY);
        txtResultado.setBackground(new Color(247, 249, 252));
        txtResultado.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JPanel contentResultado = new JPanel();
        contentResultado.setLayout(new BoxLayout(contentResultado, BoxLayout.Y_AXIS));
        contentResultado.setBackground(new Color(247, 249, 252));
        
        JScrollPane scrollTexto = new JScrollPane(txtResultado);
        scrollTexto.setBorder(BorderFactory.createEmptyBorder());
        scrollTexto.setPreferredSize(new Dimension(300, 120));
        
        contentResultado.add(scrollTexto);
        contentResultado.add(Box.createVerticalStrut(10));
        
        // Panel que contiene la imagen y el botón
        JPanel imgPanel = new JPanel(new BorderLayout());
        imgPanel.setBackground(new Color(247, 249, 252));
        
        JPanel imgCenter = new JPanel(new FlowLayout(FlowLayout.CENTER));
        imgCenter.setBackground(new Color(247, 249, 252));
        imgCenter.add(lblImagenQR);
        
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnPanel.setBackground(new Color(247, 249, 252));
        btnPanel.add(btnDescargarQR);

        imgPanel.add(imgCenter, BorderLayout.CENTER);
        imgPanel.add(btnPanel, BorderLayout.SOUTH);

        contentResultado.add(imgPanel);

        JScrollPane scrollGeneral = new JScrollPane(contentResultado);
        scrollGeneral.setBorder(BorderFactory.createEmptyBorder());
        scrollGeneral.getVerticalScrollBar().setUnitIncrement(16);
        
        result.add(resultHead, BorderLayout.NORTH);
        result.add(scrollGeneral, BorderLayout.CENTER);

        JPanel center = new JPanel(new GridLayout(1, 2, 18, 0));
        center.setOpaque(false);
        center.add(form);
        center.add(result);
        add(center, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        bottom.setOpaque(false);
        bottom.add(btnRegistrar);
        add(bottom, BorderLayout.SOUTH);

        cmbTipo.addActionListener(e -> actualizarCamposSegunTipo());
        actualizarCamposSegunTipo();
    }

    private JLabel iconLabel(String text, Icon icon) {
        JLabel label = UITheme.fieldLabel(text);
        label.setIcon(icon);
        label.setIconTextGap(7);
        return label;
    }
    private void agregarCampo(JPanel p, GridBagConstraints c, int row, String label, JComponent field) {
        agregarCampo(p, c, row, UITheme.fieldLabel(label), field);
    }
    private void agregarCampo(JPanel p, GridBagConstraints c, int row, JLabel label, JComponent field) {
        c.gridy = row; c.gridx = 0; c.weightx = 0.35;
        p.add(label, c);
        c.gridx = 1; c.weightx = 0.65;
        p.add(field, c);
    }
    private void actualizarCamposSegunTipo() {
        String tipo = (String) cmbTipo.getSelectedItem();
        boolean estudiante = "Estudiante".equals(tipo);
        boolean docente = "Docente".equals(tipo);
        boolean administrativo = "Administrativo".equals(tipo);
        setVisiblePair(lblCarrera, txtCarrera, estudiante);
        setVisiblePair(lblCiclo, txtCiclo, estudiante);
        setVisiblePair(lblDepartamento, txtDepartamento, docente);
        setVisiblePair(lblArea, txtArea, administrativo);
        revalidate();
        repaint();
    }
    private void setVisiblePair(JComponent label, JComponent field, boolean visible) {
        label.setVisible(visible);
        field.setVisible(visible);
    }

    public String getTipoSeleccionado() { return (String) cmbTipo.getSelectedItem(); }
    public String getNombre() { return txtNombre.getText().trim(); }
    public String getCodigo() { return txtCodigo.getText().trim(); }
    public String getCorreo() { return txtCorreo.getText().trim(); }
    public String getCarrera() { return txtCarrera.getText().trim(); }
    public String getCiclo() { return txtCiclo.getText().trim(); }
    public String getDepartamento() { return txtDepartamento.getText().trim(); }
    public String getArea() { return txtArea.getText().trim(); }

    /**
     * Muestra el mensaje y renderiza la imagen del QR.
     */
    public void mostrarResultado(String mensaje, String rutaImagen) {
        txtResultado.setText(mensaje);
        this.rutaQRActual = rutaImagen; // Guardamos la ruta para exponerla al controlador
        
        if (rutaImagen != null && !rutaImagen.isEmpty()) {
            File archivo = new File(rutaImagen);
            if (archivo.exists()) {
                try {
                    ImageIcon iconoOriginal = new ImageIcon(rutaImagen);
                    Image imgEscalada = iconoOriginal.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
                    lblImagenQR.setIcon(new ImageIcon(imgEscalada));
                    lblImagenQR.setText(""); 
                    btnDescargarQR.setVisible(true); // Mostrar botón
                } catch (Exception e) {
                    lblImagenQR.setIcon(null);
                    lblImagenQR.setText("Error al cargar la imagen.");
                    btnDescargarQR.setVisible(false);
                }
            } else {
                lblImagenQR.setIcon(null);
                lblImagenQR.setText("Archivo no encontrado.");
                btnDescargarQR.setVisible(false);
            }
        } else {
            lblImagenQR.setIcon(null);
            lblImagenQR.setText("");
            btnDescargarQR.setVisible(false);
        }
        revalidate();
        repaint();
    }

    public void limpiarFormulario() {
        txtNombre.setText(""); txtCodigo.setText(""); txtCorreo.setText("");
        txtCarrera.setText(""); txtCiclo.setText(""); txtDepartamento.setText("");
        txtArea.setText(""); txtResultado.setText("");
        lblImagenQR.setIcon(null);
        lblImagenQR.setText("");
        btnDescargarQR.setVisible(false);
        this.rutaQRActual = null;
    }
    
    // =========================================================
    // API PARA EL CONTROLADOR
    // =========================================================
    public void onRegistrar(Runnable accion) { 
        btnRegistrar.addActionListener(e -> accion.run()); 
    }

    /** Expone la ruta del último QR generado para que el controlador la use */
    public String getRutaQRActual() {
        return rutaQRActual;
    }

    /** El controlador conecta aquí la lógica de descarga */
    public void onDescargarQR(Runnable accion) {
        btnDescargarQR.addActionListener(e -> accion.run());
    }
}