/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.programacion.avanzada.appasistenciaqr.controller;
import com.programacion.avanzada.appasistenciaqr.model.*;
import com.programacion.avanzada.appasistenciaqr.model.persistencia.ConexionSQLite;
import com.programacion.avanzada.appasistenciaqr.model.persistencia.RepositorioAccesoSQLite;
import com.programacion.avanzada.appasistenciaqr.model.persistencia.RepositorioUsuarioSQLite;
import com.programacion.avanzada.appasistenciaqr.view.*;
import javax.swing.*;
import java.util.List;

/**
 * Controlador principal (MVC).
 * - Conoce Modelo y Vista.
 * - La Vista NO conoce el Modelo.
 * - El Modelo NO conoce la Vista.
 */
public class ControladorPrincipal {

    private final GestorAcceso gestor;   
    private final Sesion sesion;
    private VentanaPrincipal ventana;
    

    // Constructor que usa ControladorLogin
    public ControladorPrincipal(Sesion sesion) {
         this.sesion = sesion;
 System.out.println("entre 9");
        // 1) Composición del MODELO con persistencia SQLite
        ConexionSQLite conexion = new ConexionSQLite();
 System.out.println("entre 10");
        RepositorioUsuario repoUsuarios = new RepositorioUsuarioSQLite(conexion);
         System.out.println("entre 11");
        RepositorioAcceso repoAccesos  = new RepositorioAccesoSQLite(conexion, repoUsuarios);
         System.out.println("entre 12");
        GeneradorQR generadorQR = new GeneradorQRSimulado();
 System.out.println("entre 13");
        this.gestor = new GestorAcceso(repoUsuarios, generadorQR, repoAccesos);
 System.out.println("entre 14");
        // 2) Crear la VISTA
        this.ventana = new VentanaPrincipal();
 System.out.println("entre 15");
        // 3) Wiring
        conectarEventos();
 System.out.println("entre 16");
        // 4) Estado inicial
        refrescarTablaUsuarios();
         System.out.println("entre 17");
        refrescarTablaAsistencia();
         System.out.println("entre 18");
        ventana.setVisible(true);
    }


    public Sesion getSesion() {
        return sesion;
    }
    

    // ============================================================
    // WIRING
    // ============================================================
    private void conectarEventos() {
        // Registro
        ventana.getPanelRegistro().onRegistrar(this::manejarRegistro);

        // Lista de usuarios
        ventana.getPanelLista().onRefrescar(this::refrescarTablaUsuarios);

        // Validación QR
        ventana.getPanelValidacion().onValidar(this::manejarValidacion);

        // Asistencia
        ventana.getPanelAsistencia().onRefrescar(this::refrescarTablaAsistencia);
    }

    // ============================================================
    // CASO DE USO: REGISTRAR USUARIO
    // ============================================================
    private void manejarRegistro() {
        PanelRegistroUsuario p = ventana.getPanelRegistro();

        try {
            // Validación básica (fail-fast en el Controlador, no en la Vista)
            if (p.getNombre().isEmpty() || p.getCodigo().isEmpty() || p.getCorreo().isEmpty()) {
                throw new IllegalArgumentException(
                        "Nombre, código y correo son obligatorios.");
            }

            // Crear el usuario concreto vía fábrica
            Usuario nuevo = FabricaUsuario.crear(
                    p.getTipoSeleccionado(),
                    p.getNombre(),
                    p.getCodigo(),
                    p.getCorreo(),
                    p.getCarrera(),
                    p.getCiclo(),
                    p.getDepartamento(),
                    p.getArea());

            // Registrar en el Modelo (devuelve el QR generado)
            String qr = gestor.registrarUsuario(nuevo);

            // Feedback en la Vista
            p.mostrarResultado(
                    "✔ Usuario registrado correctamente.\n" +
                    "Nombre: " + nuevo.getNombre() + "\n" +
                    "Rol: " + nuevo.getRol() + "\n" +
                    "Código QR generado:\n" + qr);

            p.limpiarFormulario();
            // Nota: limpiarFormulario borra el JTextArea; reescribimos el mensaje
            p.mostrarResultado(
                    "✔ Usuario registrado correctamente.\n" +
                    "Nombre: " + nuevo.getNombre() + "\n" +
                    "Rol: " + nuevo.getRol() + "\n" +
                    "Código QR generado:\n" + qr);

            // Refrescar tabla de usuarios
            refrescarTablaUsuarios();

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(ventana,
                    ex.getMessage(),
                    "No se pudo registrar",
                    JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(ventana,
                    "Error inesperado: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // ============================================================
    // CASO DE USO: VALIDAR QR
    // ============================================================
    private void manejarValidacion() {
        PanelValidacionQR p = ventana.getPanelValidacion();
        String qr = p.getQR();

        if (qr.isEmpty()) {
            p.mostrarError("Debe ingresar o escanear un código QR.");
            return;
        }

        ResultadoValidacion resultado = gestor.validarAcceso(qr);

        if (resultado.isExitoso()) {
            p.mostrarExito(resultado.getMensaje());
            refrescarTablaAsistencia(); // nuevo acceso registrado
        } else {
            p.mostrarError(resultado.getMensaje());
        }

        // Limpia el campo para el siguiente escaneo
        SwingUtilities.invokeLater(() -> {
            // No borramos el label de resultado para que el usuario lo vea;
            // solo limpiamos el campo de texto.
        });
    }

    // ============================================================
    // REFRESCAR VISTAS DESDE EL MODELO
    // ============================================================
    private void refrescarTablaUsuarios() {
        PanelListaUsuarios panel = ventana.getPanelLista();
        panel.limpiarTabla();

        List<Usuario> usuarios = gestor.listarUsuarios();
        for (Usuario u : usuarios) {
            panel.agregarFila(
                    u.getRol(),
                    u.getNombre(),
                    u.getCodigo(),
                    u.getCorreo(),
                    detalleDe(u));
        }
    }

    private void refrescarTablaAsistencia() {
        PanelAsistencia panel = ventana.getPanelAsistencia();
        panel.limpiarTabla();

        List<Acceso> accesos = gestor.listarAccesos();
        int i = 1;
        for (Acceso a : accesos) {
            panel.agregarFila(
                    i++,
                    a.getUsuario().getNombre(),
                    a.getUsuario().getRol(),
                    a.getTipoAcceso(),
                    a.getFechaHoraFormateada());
        }
        panel.actualizarTotal(gestor.totalAccesos());
    }

    /** Extrae el detalle específico de cada tipo de usuario sin instanceof feo. */
    private String detalleDe(Usuario u) {
        switch (u.getRol()) {
            case "ESTUDIANTE": {
                var e = (Estudiante) u;
                return e.getCarrera() + " - Ciclo " + e.getCiclo();
            }
            case "DOCENTE": {
                var d = (Docente) u;
                return d.getDepartamento();
            }
            case "ADMINISTRATIVO": {
                var a = (Administrativo) u;
                return a.getArea();
            }
            default:
                return "";
        }
    }
}