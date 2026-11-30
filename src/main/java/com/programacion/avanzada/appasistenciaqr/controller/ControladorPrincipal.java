package com.programacion.avanzada.appasistenciaqr.controller;

import com.programacion.avanzada.appasistenciaqr.repository.RepositorioAcceso;
import com.programacion.avanzada.appasistenciaqr.repository.RepositorioUsuario;
import com.programacion.avanzada.appasistenciaqr.service.FabricaUsuario;
import com.programacion.avanzada.appasistenciaqr.service.GeneradorQR;
import com.programacion.avanzada.appasistenciaqr.service.GestorAcceso;
import com.programacion.avanzada.appasistenciaqr.model.*;
import com.programacion.avanzada.appasistenciaqr.config.ConexionSQLite;
import com.programacion.avanzada.appasistenciaqr.repository.RepositorioAccesoSQLite;
import com.programacion.avanzada.appasistenciaqr.repository.RepositorioUsuarioSQLite;
import com.programacion.avanzada.appasistenciaqr.service.GeneradorQRZXing;
import com.programacion.avanzada.appasistenciaqr.service.ExportadorAsistencia; // <-- NUEVO IMPORT
import com.programacion.avanzada.appasistenciaqr.view.*;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter; // <-- NUEVO IMPORT
import java.util.List;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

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
    private final ExportadorAsistencia exportador = new ExportadorAsistencia(); // <-- NUEVA INSTANCIA

    // Constructor que usa ControladorLogin
    public ControladorPrincipal(Sesion sesion) {
        this.sesion = sesion;
        // 1) Composición del MODELO con persistencia SQLite
        ConexionSQLite conexion = new ConexionSQLite();
        RepositorioUsuario repoUsuarios = new RepositorioUsuarioSQLite(conexion);
        RepositorioAcceso repoAccesos  = new RepositorioAccesoSQLite(conexion, repoUsuarios);
        GeneradorQR generadorQR = new GeneradorQRZXing();
        this.gestor = new GestorAcceso(repoUsuarios, generadorQR, repoAccesos);
        
        // 2) Crear la VISTA
        this.ventana = new VentanaPrincipal();
        
        // 3) Wiring
        conectarEventos();
        
        // 4) Estado inicial
        refrescarTablaUsuarios();
        refrescarTablaAsistencia();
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

        // Asistencia
        ventana.getPanelAsistencia().onRefrescar(this::refrescarTablaAsistencia);
        
        // --- NUEVAS CONEXIONES PARA EXPORTAR ---
        ventana.getPanelAsistencia().onExportarPDF(this::manejarExportarPDF);
        ventana.getPanelAsistencia().onExportarExcel(this::manejarExportarExcel);

        // Validación QR (solo por cámara)
        ventana.getPanelValidacion().setOnQRDetectado(codigo -> {
            manejarValidacionConCodigo(codigo);
        });

        // Descargar QR
        ventana.getPanelRegistro().onDescargarQR(this::manejarDescargaQR);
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

            // Registrar en el Modelo (devuelve la RUTA del archivo PNG generado)
            String rutaQr = gestor.registrarUsuario(nuevo);

            // Preparamos el mensaje que se mostrará en el área de texto
            String mensaje = "✔ Usuario registrado correctamente.\n"
                    + "Nombre: " + nuevo.getNombre() + "\n"
                    + "Rol: " + nuevo.getRol() + "\n"
                    + "Código QR generado:\n" + rutaQr;

            // Feedback en la Vista (Muestra texto e imagen)
            p.mostrarResultado(mensaje, rutaQr);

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
            ex.printStackTrace();
        }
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

    private void manejarValidacionConCodigo(String qr) {
        PanelValidacionQR p = ventana.getPanelValidacion();
        ResultadoValidacion resultado = gestor.validarAcceso(qr);
        if (resultado.isExitoso()) {
            p.mostrarExito(resultado.getMensaje());
            refrescarTablaAsistencia();
        } else {
            p.mostrarError(resultado.getMensaje());
        }
    }

    /**
     * Extrae el detalle específico de cada tipo de usuario sin instanceof feo.
     */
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

    // ============================================================
    // CASO DE USO: DESCARGAR QR
    // ============================================================
    private void manejarDescargaQR() {
        PanelRegistroUsuario p = ventana.getPanelRegistro();
        String rutaOrigen = p.getRutaQRActual();

        if (rutaOrigen == null || !new File(rutaOrigen).exists()) {
            JOptionPane.showMessageDialog(ventana, "No hay un código QR generado para descargar.", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Guardar Código QR");
        fileChooser.setSelectedFile(new File("MiCodigoQR.png"));

        int userSelection = fileChooser.showSaveDialog(ventana);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File archivoDestino = fileChooser.getSelectedFile();

            // Asegurar extensión .png
            if (!archivoDestino.getName().toLowerCase().endsWith(".png")) {
                archivoDestino = new File(archivoDestino.getAbsolutePath() + ".png");
            }

            try {
                File archivoOrigen = new File(rutaOrigen);
                Files.copy(archivoOrigen.toPath(), archivoDestino.toPath(), StandardCopyOption.REPLACE_EXISTING);

                JOptionPane.showMessageDialog(ventana,
                        "Código QR guardado exitosamente en:\n" + archivoDestino.getAbsolutePath(),
                        "Descarga Exitosa", JOptionPane.INFORMATION_MESSAGE);

            } catch (IOException ex) {
                JOptionPane.showMessageDialog(ventana,
                        "Error al guardar el archivo: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // ============================================================
    // CASOS DE USO: EXPORTAR ASISTENCIA (PDF / EXCEL)
    // ============================================================
    private void manejarExportarPDF() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Guardar Reporte PDF");
        fileChooser.setFileFilter(new FileNameExtensionFilter("Archivos PDF (*.pdf)", "pdf"));
        fileChooser.setSelectedFile(new File("Reporte_Asistencia.pdf"));

        if (fileChooser.showSaveDialog(ventana) == JFileChooser.APPROVE_OPTION) {
            File destino = fileChooser.getSelectedFile();
            if (!destino.getName().toLowerCase().endsWith(".pdf")) {
                destino = new File(destino.getAbsolutePath() + ".pdf");
            }

            try {
                List<Acceso> accesos = gestor.listarAccesos();
                exportador.exportarPDF(accesos, destino);
                JOptionPane.showMessageDialog(ventana, "PDF exportado exitosamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(ventana, "Error al exportar PDF: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    private void manejarExportarExcel() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Guardar Reporte Excel");
        fileChooser.setFileFilter(new FileNameExtensionFilter("Archivos Excel (*.xlsx)", "xlsx"));
        fileChooser.setSelectedFile(new File("Reporte_Asistencia.xlsx"));

        if (fileChooser.showSaveDialog(ventana) == JFileChooser.APPROVE_OPTION) {
            File destino = fileChooser.getSelectedFile();
            if (!destino.getName().toLowerCase().endsWith(".xlsx")) {
                destino = new File(destino.getAbsolutePath() + ".xlsx");
            }

            try {
                List<Acceso> accesos = gestor.listarAccesos();
                exportador.exportarExcel(accesos, destino);
                JOptionPane.showMessageDialog(ventana, "Excel exportado exitosamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(ventana, "Error al exportar Excel: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }
}