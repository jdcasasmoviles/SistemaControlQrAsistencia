/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.programacion.avanzada.appasistenciaqr;
import com.programacion.avanzada.appasistenciaqr.controller.ControladorLogin;
import com.programacion.avanzada.appasistenciaqr.controller.ControladorPrincipal;
import com.programacion.avanzada.appasistenciaqr.model.*;
import com.programacion.avanzada.appasistenciaqr.view.VentanaPrincipal;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
/**
 *
 * @author HP
 */
public class AppAsistenciaQr {

    public static void main(String[] args) {
        /*
  // Composición manual (en Paso 3 lo hará el Controlador)
        RepositorioUsuario repo = new RepositorioUsuarioMemoria();
        GeneradorQR qr = new GeneradorQRSimulado();
        GestorAcceso gestor = new GestorAcceso(repo, qr);

        // Registrar
        String qrAna = gestor.registrarUsuario(
                new Estudiante("Ana Torres", "EST001", "ana@uni.edu", "Ing. Sistemas", 3));
        gestor.registrarUsuario(
                new Estudiante("Luis Perez", "EST002", "luis@uni.edu", "Ing. Civil", 5));
        gestor.registrarUsuario(
                new Docente("Carlos Ruiz", "DOC001", "carlos@uni.edu", "Ciencias de la Computación"));
        gestor.registrarUsuario(
                new Administrativo("María López", "ADM001", "maria@uni.edu", "Secretaría"));

        System.out.println("QR generado para Ana: " + qrAna);

        // Listar (simulando lo que hará la JTable)
        System.out.println("\n--- USUARIOS ---");
        gestor.listarUsuarios().forEach(System.out::println);

        // Validar
        System.out.println("\n--- VALIDACIONES ---");
        System.out.println(gestor.validarAcceso(qrAna).getMensaje());
        System.out.println(gestor.validarAcceso("QR-DOC001-9999").getMensaje());
        System.out.println(gestor.validarAcceso("QR-EST999-0000").getMensaje());

        System.out.println("\nTotal accesos: " + gestor.totalAccesos());
    */
        
        /*
            SwingUtilities.invokeLater(() -> {
            VentanaPrincipal v = new VentanaPrincipal();
            v.setVisible(true);
        });
         */
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
            UIManager.put("control", java.awt.Color.WHITE);
            UIManager.put("nimbusBase", new java.awt.Color(0x1E3A8A));
            UIManager.put("nimbusFocus", new java.awt.Color(0x3B82F6));
            UIManager.put("nimbusSelectionBackground", new java.awt.Color(0xDBEAFE));
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> {
            ServicioAutenticacion servicio = new ServicioAutenticacionMemoria();
            new ControladorLogin(servicio).iniciar();
        });

    }
}
