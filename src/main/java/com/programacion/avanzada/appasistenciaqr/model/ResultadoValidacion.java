package com.programacion.avanzada.appasistenciaqr.model;
/**
 * Resultado de una validación de QR. Evita retornar boolean suelto
 * (Clean Code) y permite llevar mensaje + acceso asociado.
 */
public class ResultadoValidacion {

    private final boolean exitoso;
    private final String mensaje;
    private final Acceso acceso; // null si falló

    private ResultadoValidacion(boolean exitoso, String mensaje, Acceso acceso) {
        this.exitoso = exitoso;
        this.mensaje = mensaje;
        this.acceso = acceso;
    }

    public static ResultadoValidacion ok(Acceso acceso) {
        return new ResultadoValidacion(true, "Acceso permitido: " + acceso.getUsuario().getNombre(), acceso);
    }

    public static ResultadoValidacion fallo(String mensaje) {
        return new ResultadoValidacion(false, mensaje, null);
    }

    public boolean isExitoso() { return exitoso; }
    public String getMensaje() { return mensaje; }
    public Acceso getAcceso() { return acceso; }
}