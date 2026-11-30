package com.programacion.avanzada.appasistenciaqr.repository;

import com.programacion.avanzada.appasistenciaqr.model.Administrativo;
import com.programacion.avanzada.appasistenciaqr.model.Docente;
import com.programacion.avanzada.appasistenciaqr.model.Estudiante;
import com.programacion.avanzada.appasistenciaqr.repository.RepositorioUsuario;
import com.programacion.avanzada.appasistenciaqr.model.Usuario;
import com.programacion.avanzada.appasistenciaqr.config.ConexionSQLite;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Persistencia SQLite de usuarios. Implementa el contrato RepositorioUsuario
 * sin tocar GestorAcceso (DIP aplicado).
 */
public class RepositorioUsuarioSQLite implements RepositorioUsuario {

    private final ConexionSQLite conexion;

    public RepositorioUsuarioSQLite(ConexionSQLite conexion) {
        this.conexion = conexion;
    }

    // ------------------------------------------------------------------
    // Contrato
    // ------------------------------------------------------------------
    @Override
    public void guardar(Usuario usuario) {
       String sql = 
            "INSERT INTO usuarios " +
            "(codigo, nombre, correo, rol, codigo_qr, carrera, ciclo, departamento, area) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection c = conexion.abrir();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, usuario.getCodigo());
            ps.setString(2, usuario.getNombre());
            ps.setString(3, usuario.getCorreo());
            ps.setString(4, usuario.getRol());
            ps.setString(5, usuario.getCodigoQR());

            // Mapeo polimórfico de atributos específicos
            if (usuario instanceof Estudiante) {
                Estudiante e = (Estudiante) usuario;
               ps.setString(6, e.getCarrera());
                ps.setInt(7, e.getCiclo());
                ps.setNull(8, Types.VARCHAR);
                ps.setNull(9, Types.VARCHAR);
            } else if (usuario instanceof Docente) {
                Docente d = (Docente) usuario;
                 ps.setNull(6, Types.VARCHAR);
                ps.setNull(7, Types.INTEGER);
                ps.setString(8, d.getDepartamento());
                ps.setNull(9, Types.VARCHAR);
            } else if (usuario instanceof Administrativo) {
                Administrativo a = (Administrativo) usuario;
                 ps.setNull(6, Types.VARCHAR);
                ps.setNull(7, Types.INTEGER);
                ps.setNull(8, Types.VARCHAR);
                ps.setString(9, a.getArea());
            } else {
                throw new IllegalArgumentException(
                        "Tipo de usuario no soportado: " + usuario.getClass().getName());
            }

            ps.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Error al guardar usuario " + usuario.getCodigo(), e);
        }
    }

    @Override
    public Optional<Usuario> buscarPorCodigo(String codigo) {
        String sql = "SELECT * FROM usuarios WHERE codigo = ? COLLATE NOCASE";
        try (Connection c = conexion.abrir();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(mapearUsuario(rs)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Error al buscar usuario " + codigo, e);
        }
    }

    @Override
    public List<Usuario> listarTodos() {
        String sql = "SELECT * FROM usuarios ORDER BY nombre";
        List<Usuario> lista = new ArrayList<>();
        try (Connection c = conexion.abrir();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) lista.add(mapearUsuario(rs));
            return lista;
        } catch (SQLException e) {
            throw new IllegalStateException("Error al listar usuarios", e);
        }
    }

    @Override
    public boolean existeCodigo(String codigo) {
        String sql = "SELECT 1 FROM usuarios WHERE codigo = ? COLLATE NOCASE";
        try (Connection c = conexion.abrir();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Error al verificar código " + codigo, e);
        }
    }

// ------------------------------------------------------------------
// Mapeo fila → dominio (único punto de traducción)
// ------------------------------------------------------------------
    private Usuario mapearUsuario(ResultSet rs) throws SQLException {
        String rol = rs.getString("rol");
        String nombre = rs.getString("nombre");
        String codigo = rs.getString("codigo");
        String correo = rs.getString("correo");
        String codigoQR = rs.getString("codigo_qr"); // <-- 1. Leemos el QR de la BD
        Usuario usuario;

        switch (rol) {
            case "ESTUDIANTE":
                usuario = new Estudiante(
                        nombre, codigo, correo,
                        rs.getString("carrera"),
                        rs.getInt("ciclo"));
                break;
            case "DOCENTE":
                usuario = new Docente(
                        nombre, codigo, correo,
                        rs.getString("departamento"));
                break;
            case "ADMINISTRATIVO":
                usuario = new Administrativo(
                        nombre, codigo, correo,
                        rs.getString("area"));
                break;
            default:
                throw new IllegalStateException("Rol desconocido en BD: " + rol);
        }

        // 2. Asignamos el QR recuperado al objeto
        usuario.setCodigoQR(codigoQR);

        // 3. Retornamos el usuario ya completo
        return usuario;
    }

    @Override
    public boolean existeNombre(String nombre) {
        String sql = "SELECT 1 FROM usuarios WHERE nombre = ? COLLATE NOCASE";
        try (Connection c = conexion.abrir(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, nombre);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Error al verificar nombre", e);
        }
    }

}
