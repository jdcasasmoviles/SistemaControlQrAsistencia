package com.programacion.avanzada.appasistenciaqr.model;import java.util.HashMap;
import java.util.Map;

public class ServicioAutenticacionMemoria implements ServicioAutenticacion {
    private final Map<String, String> credenciales = new HashMap<>();

    public ServicioAutenticacionMemoria() {
        // En un sistema real esto vendría de la BD o de RepositorioUsuario
        credenciales.put("admin", "admin");
    }

    @Override
    public Sesion autenticar(String usuario, String clave) {
        if (usuario == null || clave == null) return null;
        String esperada = credenciales.get(usuario.trim());
        if (esperada != null && esperada.equals(clave)) {
            return new Sesion(usuario.trim(), "ADMIN");
        }
        return null;
    }
}