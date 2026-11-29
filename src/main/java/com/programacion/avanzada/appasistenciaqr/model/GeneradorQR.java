package com.programacion.avanzada.appasistenciaqr.model;

/**
 * Contrato de generación de QR (RF2). ISP: interfaz pequeña y específica.
 */
public interface GeneradorQR {
    String generarQR(Usuario usuario);
}