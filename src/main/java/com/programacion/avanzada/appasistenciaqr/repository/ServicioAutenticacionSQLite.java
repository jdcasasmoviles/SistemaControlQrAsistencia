package com.programacion.avanzada.appasistenciaqr.repository;

import com.programacion.avanzada.appasistenciaqr.service.ServicioAutenticacion;
import com.programacion.avanzada.appasistenciaqr.model.Sesion;
import com.programacion.avanzada.appasistenciaqr.config.ConexionSQLite;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Autenticación contra SQLite. Mantiene el contrato ServicioAutenticacion,
 * por lo que ControladorLogin no cambia (DIP).
 */
public class ServicioAutenticacionSQLite implements ServicioAutenticacion {

    private final ConexionSQLite conexion;

    public ServicioAutenticacionSQLite(ConexionSQLite conexion) {
        this.conexion = conexion;
    }

    @Override
    public Sesion autenticar(String usuario, String clave) {
        if (usuario == null || clave == null) return null;
        String sql = "SELECT rol FROM credenciales WHERE usuario = ? AND clave = ?";
        try (Connection c = conexion.abrir();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, usuario.trim());
            ps.setString(2, clave);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Sesion(usuario.trim(), rs.getString("rol"));
                }
                return null;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Error al autenticar", e);
        }
    }
}