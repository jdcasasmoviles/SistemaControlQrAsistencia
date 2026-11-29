package com.programacion.avanzada.appasistenciaqr.view;

import javax.swing.*;
import java.awt.*;

public class PanelRegistroUsuario extends JPanel {

    private final JTextField txtNombre = UITheme.textField();
    private final JTextField txtCodigo = UITheme.textField();
    private final JTextField txtCorreo = UITheme.textField();

    private final JComboBox<String> cmbTipo = new JComboBox<>(
            new String[]{"Estudiante", "Docente", "Administrativo"});

    private final JTextField txtCarrera      = UITheme.textField();
    private final JTextField txtCiclo        = UITheme.textField();
    private final JTextField txtDepartamento = UITheme.textField();
    private final JTextField txtArea         = UITheme.textField();

    private final JLabel lblCarrera      = UITheme.fieldLabel("Carrera");
    private final JLabel lblCiclo        = UITheme.fieldLabel("Ciclo");
    private final JLabel lblDepartamento = UITheme.fieldLabel("Departamento");
    private final JLabel lblArea         = UITheme.fieldLabel("Área");

    private final JButton btnRegistrar = UITheme.primaryButton("➕  Registrar y generar QR");
    private final JTextArea txtResultado = new JTextArea(5, 40);

    public PanelRegistroUsuario() {
        setLayout(new BorderLayout(16, 16));
        setBackground(UITheme.BG_APP);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // ----- Tarjeta del formulario -----
        JPanel card = UITheme.card(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int row = 0;
        agregarCampo(card, gbc, row++, "Tipo de usuario", cmbTipo);
        agregarCampo(card, gbc, row++, "Nombre completo", txtNombre);
        agregarCampo(card, gbc, row++, "Código", txtCodigo);
        agregarCampo(card, gbc, row++, "Correo", txtCorreo);
        agregarCampo(card, gbc, row++, lblCarrera, txtCarrera);
        agregarCampo(card, gbc, row++, lblCiclo, txtCiclo);
        agregarCampo(card, gbc, row++, lblDepartamento, txtDepartamento);
        agregarCampo(card, gbc, row++, lblArea, txtArea);

        cmbTipo.setFont(UITheme.FONT_BODY);
        cmbTipo.setBackground(Color.WHITE);

        // ----- Tarjeta lateral de resultado -----
        JPanel resultCard = UITheme.card(new BorderLayout(8, 8));
        JLabel tituloResultado = new JLabel("Resultado");
        tituloResultado.setFont(UITheme.FONT_SUBTITLE);
        tituloResultado.setForeground(UITheme.TEXT_PRIMARY);

        txtResultado.setEditable(false);
        txtResultado.setLineWrap(true);
        txtResultado.setWrapStyleWord(true);
        txtResultado.setFont(UITheme.FONT_MONO);
        txtResultado.setForeground(UITheme.TEXT_PRIMARY);
        txtResultado.setBackground(new Color(0xF8FAFC));
        txtResultado.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        resultCard.add(tituloResultado, BorderLayout.NORTH);
        resultCard.add(new JScrollPane(txtResultado), BorderLayout.CENTER);

        // ----- Layout principal -----
        JPanel centro = new JPanel(new BorderLayout(16, 0));
        centro.setOpaque(false);
        centro.add(card, BorderLayout.CENTER);
        centro.add(resultCard, BorderLayout.EAST);
        resultCard.setPreferredSize(new Dimension(320, 0));

        JPanel sur = new JPanel(new BorderLayout());
        sur.setOpaque(false);
        sur.add(btnRegistrar, BorderLayout.EAST);

        add(centro, BorderLayout.CENTER);
        add(sur, BorderLayout.SOUTH);

        cmbTipo.addActionListener(e -> actualizarCamposSegunTipo());
        actualizarCamposSegunTipo();
    }

    private void agregarCampo(JPanel panel, GridBagConstraints gbc, int row,
                              String etiqueta, JComponent campo) {
        agregarCampo(panel, gbc, row, UITheme.fieldLabel(etiqueta), campo);
    }

    private void agregarCampo(JPanel panel, GridBagConstraints gbc, int row,
                              JLabel etiqueta, JComponent campo) {
        gbc.gridx = 0; gbc.gridy = row; gbc.weightx = 0;
        panel.add(etiqueta, gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(campo, gbc);
    }

    private void actualizarCamposSegunTipo() {
        String tipo = (String) cmbTipo.getSelectedItem();
        boolean esEst = "Estudiante".equals(tipo);
        boolean esDoc = "Docente".equals(tipo);
        boolean esAdm = "Administrativo".equals(tipo);

        setVisiblePair(lblCarrera, txtCarrera, esEst);
        setVisiblePair(lblCiclo, txtCiclo, esEst);
        setVisiblePair(lblDepartamento, txtDepartamento, esDoc);
        setVisiblePair(lblArea, txtArea, esAdm);

        revalidate();
        repaint();
    }

    private void setVisiblePair(JComponent l, JComponent c, boolean v) {
        l.setVisible(v); c.setVisible(v);
    }

    // ===== API Controlador (sin cambios) =====
    public String getTipoSeleccionado() { return (String) cmbTipo.getSelectedItem(); }
    public String getNombre()           { return txtNombre.getText().trim(); }
    public String getCodigo()           { return txtCodigo.getText().trim(); }
    public String getCorreo()           { return txtCorreo.getText().trim(); }
    public String getCarrera()          { return txtCarrera.getText().trim(); }
    public String getCiclo()            { return txtCiclo.getText().trim(); }
    public String getDepartamento()     { return txtDepartamento.getText().trim(); }
    public String getArea()             { return txtArea.getText().trim(); }

    public void mostrarResultado(String mensaje) { txtResultado.setText(mensaje); }

    public void limpiarFormulario() {
        txtNombre.setText(""); txtCodigo.setText(""); txtCorreo.setText("");
        txtCarrera.setText(""); txtCiclo.setText("");
        txtDepartamento.setText(""); txtArea.setText("");
        txtResultado.setText("");
    }

    public void onRegistrar(Runnable accion) {
        btnRegistrar.addActionListener(e -> accion.run());
    }
}