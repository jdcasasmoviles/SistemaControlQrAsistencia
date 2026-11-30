package com.programacion.avanzada.appasistenciaqr.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Representa un registro de ingreso. Asociación con Usuario (trazabilidad, RF4).
 */
public class Acceso {

    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    private final Usuario usuario;
    private final LocalDateTime fechaHora;
    private final String tipoAcceso;

    public Acceso(Usuario usuario, String tipoAcceso) {
        this.usuario = usuario;
        this.tipoAcceso = tipoAcceso;
        this.fechaHora = LocalDateTime.now();
    }

    public Acceso(Usuario usuario, String tipoAcceso, LocalDateTime fechaHora) {
      this.usuario = usuario;
        this.tipoAcceso = tipoAcceso;
        this.fechaHora = fechaHora;
    }
    

    public Usuario getUsuario() { return usuario; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public String getTipoAcceso() { return tipoAcceso; }

    public String getFechaHoraFormateada() { return fechaHora.format(FMT); }

     public LocalDate getFecha() { return fechaHora.toLocalDate(); }
     
    @Override
    public String toString() {
        return usuario.getNombre() + " (" + usuario.getRol() + ")"
                + " | " + tipoAcceso + " | " + getFechaHoraFormateada();
    }
}