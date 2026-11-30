package com.programacion.avanzada.appasistenciaqr.service;

import com.programacion.avanzada.appasistenciaqr.model.Usuario;

/**
 * Contrato de generación de QR (RF2). ISP: interfaz pequeña y específica.
 */
public interface GeneradorQR {
     // Devuelve la ruta o nombre del archivo de imagen generado
    String generarQR(Usuario usuario);
}