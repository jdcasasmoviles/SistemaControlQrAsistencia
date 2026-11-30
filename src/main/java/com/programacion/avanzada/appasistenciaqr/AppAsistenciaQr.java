/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.programacion.avanzada.appasistenciaqr;
import com.programacion.avanzada.appasistenciaqr.controller.ControladorLogin;
import com.programacion.avanzada.appasistenciaqr.controller.ControladorPrincipal;
import com.programacion.avanzada.appasistenciaqr.model.*;
import com.programacion.avanzada.appasistenciaqr.model.persistencia.ConexionSQLite;
import com.programacion.avanzada.appasistenciaqr.model.persistencia.ServicioAutenticacionSQLite;
import com.programacion.avanzada.appasistenciaqr.view.VentanaPrincipal;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
/**
 *
 * @author HP
 */
public class AppAsistenciaQr {

    public static void main(String[] args) {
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
            ConexionSQLite conexion = new ConexionSQLite();
            System.out.println("entre 1");
            ServicioAutenticacion servicio = new ServicioAutenticacionSQLite(conexion);
            System.out.println("entre 2");
            new ControladorLogin(servicio).iniciar();
        });

    }
}
