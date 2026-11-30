package com.programacion.avanzada.appasistenciaqr.service;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.programacion.avanzada.appasistenciaqr.model.Usuario;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class GeneradorQRZXing implements GeneradorQR {

    private static final String CARPETA_QR = "qrcodes/";

    @Override
    public String generarQR(Usuario usuario) {
        try {
            File dir = new File(CARPETA_QR);
            if (!dir.exists()) dir.mkdirs();

            String datos = usuario.getCodigo(); // El QR contiene solo el código
            String ruta = CARPETA_QR + "qr_" + usuario.getCodigo() + ".png";

            Map<EncodeHintType, Object> hints = new HashMap<>();
            hints.put(EncodeHintType.CHARACTER_SET, "UTF-8");
            hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.H);
            hints.put(EncodeHintType.MARGIN, 1);

            BitMatrix matrix = new MultiFormatWriter().encode(
                    datos, BarcodeFormat.QR_CODE, 350, 350, hints);
            MatrixToImageWriter.writeToPath(matrix, "PNG", new File(ruta).toPath());
            return ruta;
        } catch (Exception e) {
            throw new RuntimeException("Error al generar QR real", e);
        }
    }
}