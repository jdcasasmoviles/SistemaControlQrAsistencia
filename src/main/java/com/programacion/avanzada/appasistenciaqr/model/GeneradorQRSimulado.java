package com.programacion.avanzada.appasistenciaqr.model;

/**
 * Implementación simulada (fase parcial). En la fase final se reemplaza
 * por una implementación con ZXing sin tocar GestorAcceso (OCP/DIP).
 */
public class GeneradorQRSimulado implements GeneradorQR {

    @Override
    public String generarQR(Usuario usuario) {
        return "QR-" + usuario.getCodigo() + "-" + System.currentTimeMillis();
    }
}