package com.programacion.avanzada.appasistenciaqr.repository;

import com.programacion.avanzada.appasistenciaqr.repository.RepositorioUsuario;
import com.programacion.avanzada.appasistenciaqr.model.*;
import com.programacion.avanzada.appasistenciaqr.config.ConexionSQLite;
import com.programacion.avanzada.appasistenciaqr.repository.RepositorioAcceso;

import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

public class RepositorioAccesoSQLite implements RepositorioAcceso {

    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    private final ConexionSQLite conexion;
    private final RepositorioUsuario usuarios;

    public RepositorioAccesoSQLite(ConexionSQLite conexion, RepositorioUsuario usuarios) {
        this.conexion = conexion;
        this.usuarios = usuarios;
    }

    @Override
    public void guardar(Acceso acceso) {
       String sql =
        "INSERT INTO accesos (usuario_codigo, tipo_acceso, fecha_hora) " +
        "VALUES (?, ?, ?)";
        try (Connection c = conexion.abrir();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, acceso.getUsuario().getCodigo());
            ps.setString(2, acceso.getTipoAcceso());
            ps.setString(3, acceso.getFechaHora().format(FMT));
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Error al guardar acceso", e);
        }
    }

    @Override
    public List<Acceso> listarTodos() {
        String sql
                = "SELECT a.tipo_acceso, a.fecha_hora, "
                + "       u.codigo, u.nombre, u.correo, u.rol, "
                + "       u.carrera, u.ciclo, u.departamento, u.area "
                + "FROM accesos a "
                + "JOIN usuarios u ON u.codigo = a.usuario_codigo "
                + "ORDER BY a.id";

        List<Acceso> lista = new ArrayList<>();

        try (Connection c = conexion.abrir(); Statement st = c.createStatement(); ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                // 1) Construir el Usuario directamente desde la fila del JOIN
                Usuario u = mapearUsuarioDesdeJoin(rs);

                // 2) Reconstruir la fecha persistida
                LocalDateTime fecha = LocalDateTime.parse(
                        rs.getString("fecha_hora"), FMT);

                // 3) Crear el Acceso con la fecha original (constructor nuevo de Acceso)
                lista.add(new Acceso(u, rs.getString("tipo_acceso"), fecha));
            }
            return lista;
        } catch (SQLException e) {
            throw new IllegalStateException("Error al listar accesos", e);
        }
    }

    /**
     * Mapea un Usuario a partir de un ResultSet que ya trae columnas de
     * usuarios.
     */
    private Usuario mapearUsuarioDesdeJoin(ResultSet rs) throws SQLException {
        String rol = rs.getString("rol");
        String nombre = rs.getString("nombre");
        String codigo = rs.getString("codigo");
        String correo = rs.getString("correo");

        switch (rol) {
            case "ESTUDIANTE":
                return new Estudiante(nombre, codigo, correo,
                        rs.getString("carrera"),
                        rs.getInt("ciclo"));
            case "DOCENTE":
                return new Docente(nombre, codigo, correo,
                        rs.getString("departamento"));
            case "ADMINISTRATIVO":
                return new Administrativo(nombre, codigo, correo,
                        rs.getString("area"));
            default:
                throw new IllegalStateException("Rol desconocido en BD: " + rol);
        }
    }

    @Override
    public int total() {
        try (Connection c = conexion.abrir();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM accesos")) {
            return rs.next() ? rs.getInt(1) : 0;
        } catch (SQLException e) {
            throw new IllegalStateException("Error al contar accesos", e);
        }
    }

    @Override
   public boolean existeAccesoEnFecha(String codigoUsuario, String fecha) {
        String sql = "SELECT 1 FROM accesos WHERE usuario_codigo = ? AND fecha_hora LIKE ? LIMIT 1";
        
        try (Connection c = conexion.abrir();
             PreparedStatement ps = c.prepareStatement(sql)) {
             
            ps.setString(1, codigoUsuario);
            ps.setString(2, fecha + "%"); // Busca "dd/MM/yyyy %"
            
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next(); // Devuelve true si encontró al menos uno
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Error al verificar asistencia", e);
        }
    }

}
