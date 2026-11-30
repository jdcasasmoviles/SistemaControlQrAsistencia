package com.programacion.avanzada.appasistenciaqr.service;

import com.programacion.avanzada.appasistenciaqr.model.Acceso;
import com.programacion.avanzada.appasistenciaqr.repository.RepositorioAcceso;
import com.programacion.avanzada.appasistenciaqr.repository.RepositorioUsuario;
import com.programacion.avanzada.appasistenciaqr.model.ResultadoValidacion;
import com.programacion.avanzada.appasistenciaqr.model.Usuario;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Núcleo del sistema. Compone las colecciones y coordina la lógica.
 * NO imprime: devuelve datos para que el Controlador/Vista decidan.
 *
 * SRP: solo gestión.
 * DIP: recibe RepositorioUsuario, GeneradorQR y (opcionalmente) RepositorioAcceso.
 */
public class GestorAcceso {

    private final RepositorioUsuario repositorio;
    private final GeneradorQR generadorQR;
    private final RepositorioAcceso repoAccesos;   // puede ser null
    private final List<Acceso> accesosMemoria;     // respaldo si repoAccesos == null

    // Constructor sin persistencia de accesos (para tests o arranque sin BD)
    public GestorAcceso(RepositorioUsuario repositorio, GeneradorQR generadorQR) {
        this(repositorio, generadorQR, null);
    }

    // Constructor con persistencia SQLite
    public GestorAcceso(RepositorioUsuario repositorio,
                        GeneradorQR generadorQR,
                        RepositorioAcceso repoAccesos) {
        this.repositorio = repositorio;
        this.generadorQR = generadorQR;
        this.repoAccesos = repoAccesos;
        this.accesosMemoria = new ArrayList<>();
    }

    /**
     * Registra un usuario. Retorna el QR generado.
     * Lanza IllegalArgumentException si el código ya existe.
     */
    public String registrarUsuario(Usuario usuario) {
        // 1. Validar que el código no exista
        if (repositorio.existeCodigo(usuario.getCodigo())) {
            throw new IllegalArgumentException(
                    "Ya existe un usuario con el código: " + usuario.getCodigo());
        }
        
        // 2. Validar que el nombre no exista (Nueva regla)
        if (repositorio.existeNombre(usuario.getNombre())) {
            throw new IllegalArgumentException(
                    "El usuario con nombre '" + usuario.getNombre() + "' ya tiene un código QR generado.");
        }

        // 3. Generar el QR
        String qrGenerado = generadorQR.generarQR(usuario);
        
        // 4. Asignar el QR al modelo Usuario para que se guarde en BD
        usuario.setCodigoQR(qrGenerado);

        // 5. Guardar en el repositorio (SQLite)
        repositorio.guardar(usuario);
        
        // 6. Retornar el QR para mostrarlo en la vista
        return qrGenerado;
    }

    public List<Usuario> listarUsuarios() {
        return repositorio.listarTodos();
    }

    public List<Acceso> listarAccesos() {
        return repoAccesos != null
                ? repoAccesos.listarTodos()
                : new ArrayList<>(accesosMemoria);
    }

    public int totalAccesos() {
        return repoAccesos != null ? repoAccesos.total() : accesosMemoria.size();
    }

    /**
     * Valida un QR. Si es válido, registra el acceso (RF3/RF4). REGLA DE
     * NEGOCIO: Solo se permite un acceso por usuario al día.
     */
    public ResultadoValidacion validarAcceso(String qrLeido) {
        if (qrLeido == null || qrLeido.isBlank()) {
            return ResultadoValidacion.fallo("QR vacío o nulo.");
        }

        // 1. Buscar al usuario
        Usuario encontrado = repositorio.listarTodos().stream()
                .filter(u -> qrLeido.contains(u.getCodigo()))
                .findFirst()
                .orElse(null);

        if (encontrado == null) {
            return ResultadoValidacion.fallo("Acceso denegado. Código QR no válido.");
        }

        // 2. Aplicar regla de negocio: ¿Ya asistió hoy?
        // Formateamos la fecha de hoy para que coincida con el formato de tu BD
        String fechaHoyStr = java.time.LocalDate.now()
                .format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        boolean yaAsistioHoy;

        if (repoAccesos != null) {
            // SQLite: Consulta directa y ultra rápida a la BD (No trae todo a memoria)
            yaAsistioHoy = repoAccesos.existeAccesoEnFecha(encontrado.getCodigo(), fechaHoyStr);
        } else {
            // En memoria (Fallback): Verifica en la lista en RAM
            java.time.LocalDate hoy = java.time.LocalDate.now();
            yaAsistioHoy = accesosMemoria.stream()
                    .anyMatch(a -> a.getUsuario().getCodigo().equals(encontrado.getCodigo())
                    && a.getFecha().equals(hoy));
        }

        if (yaAsistioHoy) {
            return ResultadoValidacion.fallo(
                    "Acceso denegado. El usuario " + encontrado.getNombre()
                    + " ya se registró hoy.");
        }

        // 3. Registrar el nuevo acceso
        Acceso nuevo = new Acceso(encontrado, "Entrada Principal");

        if (repoAccesos != null) {
            repoAccesos.guardar(nuevo);
        } else {
            accesosMemoria.add(nuevo);
        }

        return ResultadoValidacion.ok(nuevo);
    }

}
