package com.programacion.avanzada.sistemacontrolqrasistencia.ui.vistas;

import com.programacion.avanzada.sistemacontrolqrasistencia.ui.util.Tema;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ListaUsuariosPanel extends JPanel {

    private DefaultTableModel modelo;

    public ListaUsuariosPanel() {
        setBackground(Tema.FONDO);
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(25, 30, 25, 30));

        JLabel titulo = new JLabel("Lista de Usuarios Registrados");
        titulo.setFont(Tema.FUENTE_TITULO);
        titulo.setForeground(Tema.TEXTO);
        titulo.setBorder(new EmptyBorder(0, 0, 15, 0));
        add(titulo, BorderLayout.NORTH);

        modelo = new DefaultTableModel(
                new Object[]{"Tipo", "Código", "Nombre", "Correo", "Detalle"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tabla = new JTable(modelo);
        tabla.setRowHeight(30);
        tabla.setFont(Tema.FUENTE_NORMAL);
        tabla.getTableHeader().setFont(Tema.FUENTE_SUBTITULO);
        tabla.getTableHeader().setBackground(Tema.PRIMARIO);
        tabla.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createLineBorder(Tema.BORDE));
        add(scroll, BorderLayout.CENTER);

        cargarDatosEjemplo();
    }

    /** Solo para pruebas de UI. En producción, recibe List<Usuario> desde el controlador. */
    private void cargarDatosEjemplo() {
        modelo.addRow(new Object[]{"Estudiante", "EST001", "Ana Torres", "ana@uni.edu", "Ing. Sistemas - Ciclo 3"});
        modelo.addRow(new Object[]{"Estudiante", "EST002", "Luis Pérez", "luis@uni.edu", "Ing. Civil - Ciclo 5"});
        modelo.addRow(new Object[]{"Docente",    "DOC001", "Carlos Ruiz", "carlos@uni.edu", "Ciencias de la Computación"});
    }
}