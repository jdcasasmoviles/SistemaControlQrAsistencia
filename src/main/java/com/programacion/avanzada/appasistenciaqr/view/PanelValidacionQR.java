package com.programacion.avanzada.appasistenciaqr.view;

import com.github.sarxos.webcam.Webcam;
import com.github.sarxos.webcam.WebcamPanel;
import com.github.sarxos.webcam.WebcamResolution;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.LuminanceSource;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.client.j2se.BufferedImageLuminanceSource;
import com.google.zxing.common.HybridBinarizer;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.image.BufferedImage;
import java.util.function.Consumer;

public class PanelValidacionQR extends JPanel {

    private final JButton btnCamara = UITheme.primaryButton("Escanear con cámara");
    private final JLabel lblResultado = new JLabel("Esperando un código QR", SwingConstants.CENTER);
    private final JLabel lblIcono = new JLabel(UIIcons.qr(39, UITheme.PRIMARY_LIGHT), SwingConstants.CENTER);

    private Webcam webcam;
    private WebcamPanel webcamPanel;
    private JDialog dialogoCamara;
    private Thread hiloEscaneo;
    private volatile boolean escaneando = false;
    private Consumer<String> onQRDetectado;

    public PanelValidacionQR() {
        setLayout(new BorderLayout(12, 16));
        setBackground(UITheme.BG_APP);
        setBorder(BorderFactory.createEmptyBorder(10, 4, 4, 4));

        JPanel heading = UITheme.pageHeading("Validación de acceso",
                "Ingresa el código QR o escanéalo con la cámara para comprobar la autorización.");
        heading.add(new JLabel(UIIcons.qr(23, UITheme.PRIMARY_LIGHT)), 0);
        add(heading, BorderLayout.NORTH);

        btnCamara.setIcon(UIIcons.qr(16, Color.WHITE));
        btnCamara.setIconTextGap(9);
        // Ajustamos el tamaño del botón para que sea más grande y llamativo
        btnCamara.setPreferredSize(new Dimension(220, 45));

        JPanel outer = new JPanel(new GridBagLayout());
        outer.setOpaque(false);
        JPanel card = UITheme.card(new GridBagLayout());
        card.setPreferredSize(new Dimension(720, 400));

        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0; c.gridy = 0; c.gridwidth = 1;
        c.insets = new Insets(15, 15, 15, 15);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.anchor = GridBagConstraints.CENTER;

        lblIcono.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 36));
        lblIcono.setForeground(UITheme.PRIMARY_LIGHT);
        lblIcono.setOpaque(true);
        lblIcono.setBackground(new Color(235, 243, 253));
        lblIcono.setPreferredSize(new Dimension(84, 84));
        card.add(lblIcono, c);

        c.gridy++;
        JLabel title = new JLabel("Verificar identidad", SwingConstants.CENTER);
        title.setFont(UITheme.FONT_TITLE);
        title.setForeground(UITheme.TEXT_PRIMARY);
        card.add(title, c);

        c.gridy++;
        JLabel hint = new JLabel("Escanea el código generado durante el registro.", SwingConstants.CENTER);
        hint.setFont(UITheme.FONT_BODY);
        hint.setForeground(UITheme.TEXT_MUTED);
        card.add(hint, c);

        // --- AQUÍ ESTÁ EL CAMBIO: Solo el botón de la cámara, sin JTextField ---
        c.gridy++;
        c.fill = GridBagConstraints.NONE;
        card.add(btnCamara, c);

        c.gridy++; 
        c.fill = GridBagConstraints.HORIZONTAL;
        lblResultado.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 14));
        lblResultado.setForeground(UITheme.TEXT_MUTED);
        lblResultado.setOpaque(true);
        lblResultado.setBackground(new Color(247, 249, 252));
        lblResultado.setBorder(BorderFactory.createEmptyBorder(16, 14, 16, 14));
        card.add(lblResultado, c);

        outer.add(card);
        add(outer, BorderLayout.CENTER);

        btnCamara.addActionListener(e -> abrirCamara());
    }

    private void abrirCamara() {
        if (webcam == null) {
            webcam = Webcam.getDefault();
            if (webcam == null) {
                JOptionPane.showMessageDialog(this, "No se detectó cámara.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            webcam.setViewSize(WebcamResolution.VGA.getSize());
            webcamPanel = new WebcamPanel(webcam);
            webcamPanel.setFPSDisplayed(true);
            webcamPanel.setMirrored(true);
        }

        dialogoCamara = new JDialog(SwingUtilities.getWindowAncestor(this),
                "Escáner QR", Dialog.ModalityType.APPLICATION_MODAL);
        dialogoCamara.setLayout(new BorderLayout());
        dialogoCamara.add(webcamPanel, BorderLayout.CENTER);

        JButton btnCerrar = UITheme.primaryButton("Detener escaneo");
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottom.setBackground(UITheme.BG_APP);
        bottom.add(btnCerrar);
        dialogoCamara.add(bottom, BorderLayout.SOUTH);

        btnCerrar.addActionListener(e -> cerrarDialogo());
        dialogoCamara.addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent e) { detenerEscaneo(); }
        });

        dialogoCamara.setSize(700, 580);
        dialogoCamara.setLocationRelativeTo(this);
        iniciarEscaneo();
        dialogoCamara.setVisible(true);
    }

    private void iniciarEscaneo() {
        if (escaneando) return;
        if (!webcam.isOpen()) webcam.open();
        escaneando = true;

        hiloEscaneo = new Thread(() -> {
            while (escaneando && webcam.isOpen()) {
                try {
                    BufferedImage img = webcam.getImage();
                    if (img == null) continue;
                    LuminanceSource src = new BufferedImageLuminanceSource(img);
                    BinaryBitmap bmp = new BinaryBitmap(new HybridBinarizer(src));
                    try {
                        Result r = new MultiFormatReader().decode(bmp);
                        if (r != null && onQRDetectado != null) {
                            escaneando = false;
                            String codigo = r.getText();
                            SwingUtilities.invokeLater(() -> {
                                if (onQRDetectado != null) onQRDetectado.accept(codigo);
                                cerrarDialogo();
                            });
                        }
                    } catch (NotFoundException ignored) { }
                } catch (Exception ex) { ex.printStackTrace(); }
            }
        });
        hiloEscaneo.setDaemon(true);
        hiloEscaneo.start();
    }

    private void detenerEscaneo() {
        escaneando = false;
        if (webcam != null && webcam.isOpen()) webcam.close();
    }

    private void cerrarDialogo() {
        detenerEscaneo();
        // Forzar recreación de la cámara en el próximo escaneo
        webcam = null; 
        webcamPanel = null;
        
        if (dialogoCamara != null) {
            dialogoCamara.dispose();
            dialogoCamara = null;
        }
    }

    // ============ API que el controlador usa ============
    public void setOnQRDetectado(Consumer<String> callback) { this.onQRDetectado = callback; }

    public void mostrarExito(String mensaje) {
        lblResultado.setForeground(new Color(17, 112, 82));
        lblResultado.setBackground(new Color(226, 247, 239));
        lblResultado.setText("ACCESO AUTORIZADO   ·   " + mensaje);
        lblIcono.setIcon(UIIcons.check(39, new Color(17, 145, 96)));
    }
    
    public void mostrarError(String mensaje) {
        lblResultado.setForeground(new Color(170, 48, 48));
        lblResultado.setBackground(new Color(253, 235, 235));
        lblResultado.setText("ACCESO DENEGADO   ·   " + mensaje);
        lblIcono.setIcon(UIIcons.times(39, new Color(190, 58, 58)));
    }
    
    public void limpiar() {
        lblResultado.setText("Esperando un código QR");
        lblResultado.setForeground(UITheme.TEXT_MUTED);
        lblResultado.setBackground(new Color(247, 249, 252));
        lblIcono.setIcon(UIIcons.qr(39, UITheme.PRIMARY_LIGHT));
    }
}