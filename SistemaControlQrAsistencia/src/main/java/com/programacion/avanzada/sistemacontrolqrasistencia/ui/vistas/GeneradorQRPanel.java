package com.programacion.avanzada.sistemacontrolqrasistencia.ui.vistas;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.programacion.avanzada.sistemacontrolqrasistencia.ui.util.Tema;
import com.programacion.avanzada.sistemacontrolqrasistencia.ui.util.ValidadorUI;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.image.BufferedImage;

public class GeneradorQRPanel extends JPanel {

    private JTextField txtCodigo;
    private JLabel lblQR;

    public GeneradorQRPanel() {
        setBackground(Tema.FONDO);
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(25, 30, 25, 30));

        JLabel titulo = new JLabel("Generador de Código QR");
        titulo.setFont(Tema.FUENTE_TITULO);
        titulo.setForeground(Tema.TEXTO);
        add(titulo, BorderLayout.NORTH);

        JPanel centro = new JPanel(new GridBagLayout());
        centro.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.gridx = 0; gbc.gridy = 0; gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        txtCodigo = new JTextField();
        txtCodigo.setPreferredSize(new Dimension(0, 36));
        centro.add(new JLabel("Código del usuario:"), gbc);

        gbc.gridy = 1;
        centro.add(txtCodigo, gbc);

        JButton btnGenerar = new JButton("Generar QR");
        btnGenerar.setBackground(Tema.PRIMARIO);
        btnGenerar.setForeground(Color.WHITE);
        btnGenerar.setFont(Tema.FUENTE_BOTON);
        btnGenerar.addActionListener(e -> onGenerar());
        gbc.gridy = 2;
        centro.add(btnGenerar, gbc);

        lblQR = new JLabel("Aquí se mostrará el código QR", SwingConstants.CENTER);
        lblQR.setPreferredSize(new Dimension(280, 280));
        lblQR.setBorder(BorderFactory.createDashedBorder(Tema.BORDE, 2, 6, 4, true));
        lblQR.setOpaque(true);
        lblQR.setBackground(Tema.SUPERFICIE);
        gbc.gridy = 3;
        centro.add(lblQR, gbc);

        add(centro, BorderLayout.CENTER);
    }

    private void onGenerar() {
        String codigo = txtCodigo.getText().trim();
        if (codigo.isEmpty()) {
            ValidadorUI.mostrarError("Ingrese un código de usuario.");
            return;
        }
        try {
            BufferedImage qr = generarImagenQR("QR-" + codigo + "-" + System.currentTimeMillis(), 260);
            lblQR.setIcon(new ImageIcon(qr));
            lblQR.setText("");
        } catch (WriterException ex) {
            ValidadorUI.mostrarError("No se pudo generar el QR: " + ex.getMessage());
        }
    }

    private BufferedImage generarImagenQR(String contenido, int size) throws WriterException {
        QRCodeWriter writer = new QRCodeWriter();
        BitMatrix matrix = writer.encode(contenido, BarcodeFormat.QR_CODE, size, size);
        return MatrixToImageWriter.toBufferedImage(matrix);
    }
}