package com.programacion.avanzada.sistemacontrolqrasistencia;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Acceso {
    private Usuario usuario;
    private LocalDateTime fechaHora;
    private String tipoAcceso;

    public Acceso(Usuario usuario, String tipoAcceso) {
        this.usuario = usuario;
        this.fechaHora = LocalDateTime.now();
        this.tipoAcceso = tipoAcceso;
    }

    public void mostrarRegistro() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        System.out.println("Acceso registrado: " + usuario.getNombre() + 
                           " | Tipo: " + tipoAcceso + 
                           " | Fecha y Hora: " + fechaHora.format(formatter));
    }

    public Usuario getUsuario() { return usuario; }
}