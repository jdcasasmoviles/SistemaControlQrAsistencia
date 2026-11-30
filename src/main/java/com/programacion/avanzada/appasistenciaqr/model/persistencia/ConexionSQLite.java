package com.programacion.avanzada.appasistenciaqr.model.persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public final class ConexionSQLite {

    private final String url;

    public ConexionSQLite() {
        this.url = "jdbc:sqlite:aulapass.db";
        inicializarEsquema();
    }

    public Connection abrir() throws SQLException {
        return DriverManager.getConnection(url);
    }

   private void inicializarEsquema() {
         String sqlUsuarios = 
            "CREATE TABLE IF NOT EXISTS usuarios (\n" +
            "    codigo       TEXT PRIMARY KEY,\n" +
            "    nombre       TEXT NOT NULL UNIQUE,\n" + // <-- NOMBRE ÚNICO
            "    correo       TEXT NOT NULL,\n" +
            "    rol          TEXT NOT NULL,\n" +
            "    codigo_qr    TEXT NOT NULL UNIQUE,\n" + // <-- NUEVA COLUMNA
            "    carrera      TEXT,\n" +
            "    ciclo        INTEGER,\n" +
            "    departamento TEXT,\n" +
            "    area         TEXT\n" +
            ");";

        String sqlAccesos =
                "CREATE TABLE IF NOT EXISTS accesos (\n" +
                "    id             INTEGER PRIMARY KEY AUTOINCREMENT,\n" +
                "    usuario_codigo TEXT NOT NULL,\n" +
                "    tipo_acceso    TEXT NOT NULL,\n" +
                "    fecha_hora     TEXT NOT NULL,\n" +
                "    FOREIGN KEY (usuario_codigo) REFERENCES usuarios(codigo)\n" +
                ");";

        String sqlCredenciales =
                "CREATE TABLE IF NOT EXISTS credenciales (\n" +
                "    usuario TEXT PRIMARY KEY,\n" +
                "    clave   TEXT NOT NULL,\n" +
                "    rol     TEXT NOT NULL\n" +
                ");";

        try (Connection c = abrir(); Statement st = c.createStatement()) {
            st.execute(sqlUsuarios);
            st.execute(sqlAccesos);
            st.execute(sqlCredenciales);
            sembrarCredencialesIniciales(st);
        } catch (SQLException e) {
            throw new IllegalStateException("No se pudo inicializar la BD SQLite", e);
        }
    }

    private void sembrarCredencialesIniciales(Statement st) throws SQLException {
        st.executeUpdate(
                "INSERT OR IGNORE INTO credenciales (usuario, clave, rol) " +
                "VALUES ('admin', 'admin', 'ADMIN')");
    }
    
}