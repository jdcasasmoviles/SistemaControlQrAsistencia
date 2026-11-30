package com.programacion.avanzada.appasistenciaqr.view;

import javax.swing.*;
import java.awt.*;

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
    private final JTextArea txtResultado = new JTextArea(7, 25);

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
        result.add(resultHead, BorderLayout.NORTH);
        result.add(new JScrollPane(txtResultado), BorderLayout.CENTER);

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
    public void mostrarResultado(String mensaje) { txtResultado.setText(mensaje); }
    public void limpiarFormulario() {
        txtNombre.setText(""); txtCodigo.setText(""); txtCorreo.setText("");
        txtCarrera.setText(""); txtCiclo.setText(""); txtDepartamento.setText("");
        txtArea.setText(""); txtResultado.setText("");
    }
    public void onRegistrar(Runnable accion) { btnRegistrar.addActionListener(e -> accion.run()); }
}
