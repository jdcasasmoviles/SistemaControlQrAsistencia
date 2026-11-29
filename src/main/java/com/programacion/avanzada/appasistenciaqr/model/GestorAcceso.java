package com.programacion.avanzada.appasistenciaqr.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Núcleo del sistema. Compone las colecciones y coordina la lógica.
 * NO imprime: devuelve datos para que el Controlador/Vista decidan.
 *
 * Aplica SRP: solo gestión. DIP: recibe GeneradorQR y RepositorioUsuario.
 */
public class GestorAcceso {

    private final RepositorioUsuario repositorio;
    private final GeneradorQR generadorQR;
    private final List<Acceso> accesos;

    public GestorAcceso(RepositorioUsuario repositorio, GeneradorQR generadorQR) {
        this.repositorio = repositorio;
        this.generadorQR = generadorQR;
        this.accesos = new ArrayList<>();
    }

    /**
     * Registra un usuario. Retorna el QR generado.
     * Lanza IllegalArgumentException si el código ya existe.
     */
    public String registrarUsuario(Usuario usuario) {
        if (repositorio.existeCodigo(usuario.getCodigo())) {
            throw new IllegalArgumentException(
                    "Ya existe un usuario con el código: " + usuario.getCodigo());
        }
        repositorio.guardar(usuario);
        return generadorQR.generarQR(usuario);
    }

    public List<Usuario> listarUsuarios() {
        return repositorio.listarTodos();
    }

    public List<Acceso> listarAccesos() {
        return new ArrayList<>(accesos);
    }

    public int totalAccesos() {
        return accesos.size();
    }

    /**
     * Valida un QR. Si es válido, registra el acceso (RF3/RF4).
     * El QR contiene el código del usuario embebido (formato "QR-CODIGO-...".
     */
    public ResultadoValidacion validarAcceso(String qrLeido) {
        if (qrLeido == null || qrLeido.isBlank()) {
            return ResultadoValidacion.fallo("QR vacío o nulo.");
        }

        // Buscar el usuario cuyo código esté contenido en el QR
        Usuario encontrado = repositorio.listarTodos().stream()
                .filter(u -> qrLeido.contains(u.getCodigo()))
                .findFirst()
                .orElse(null);

        if (encontrado == null) {
            return ResultadoValidacion.fallo("Acceso denegado. Código QR no válido.");
        }

        Acceso nuevo = new Acceso(encontrado, "Entrada Principal");
        accesos.add(nuevo);
        return ResultadoValidacion.ok(nuevo);
    }

    public GeneradorQR getGeneradorQR() { return generadorQR; }
}