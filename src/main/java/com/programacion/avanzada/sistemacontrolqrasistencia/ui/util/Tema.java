package com.programacion.avanzada.sistemacontrolqrasistencia.ui.util;

import java.awt.Color;
import java.awt.Font;

public final class Tema {
    // Paleta basada en el diseño de capas del proyecto
    public static final Color PRIMARIO        = new Color(0x1E, 0x88, 0xE5); // Azul
    public static final Color PRIMARIO_OSCURO = new Color(0x15, 0x65, 0xC0);
    public static final Color EXITO           = new Color(0x43, 0xA0, 0x47); // Verde
    public static final Color ERROR           = new Color(0xE5, 0x39, 0x35); // Rojo
    public static final Color ADVERTENCIA     = new Color(0xFB, 0x8C, 0x00); // Naranja
    public static final Color FONDO           = new Color(0xF5, 0xF7, 0xFA);
    public static final Color SUPERFICIE      = Color.WHITE;
    public static final Color TEXTO           = new Color(0x21, 0x21, 0x21);
    public static final Color TEXTO_SECUNDARIO= new Color(0x75, 0x75, 0x75);
    public static final Color BORDE           = new Color(0xE0, 0xE0, 0xE0);

    public static final Font FUENTE_TITULO  = new Font("Segoe UI", Font.BOLD, 22);
    public static final Font FUENTE_SUBTITULO = new Font("Segoe UI", Font.BOLD, 15);
    public static final Font FUENTE_NORMAL  = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FUENTE_BOTON   = new Font("Segoe UI", Font.BOLD, 13);

    private Tema() {}
}