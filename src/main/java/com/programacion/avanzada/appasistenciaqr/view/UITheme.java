package com.programacion.avanzada.appasistenciaqr.view;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

/**
 * Tema visual centralizado. Paleta moderna + fábricas de componentes
 * reutilizables. Cambiar un color aquí se refleja en toda la app (DRY).
 */
public final class UITheme {

    // ===== Paleta =====
    public static final Color PRIMARY        = new Color(0x1E3A8A); // azul profundo
    public static final Color PRIMARY_LIGHT  = new Color(0x3B82F6); // azul brillante
    public static final Color ACCENT         = new Color(0x10B981); // verde éxito
    public static final Color DANGER         = new Color(0xEF4444); // rojo error
    public static final Color WARNING        = new Color(0xF59E0B); // ámbar
    public static final Color BG_APP         = new Color(0xF1F5F9); // gris muy claro
    public static final Color BG_CARD        = Color.WHITE;
    public static final Color BORDER_SOFT    = new Color(0xE2E8F0);
    public static final Color TEXT_PRIMARY   = new Color(0x0F172A);
    public static final Color TEXT_MUTED     = new Color(0x64748B);
    public static final Color ROW_ALT        = new Color(0xF8FAFC);

    // ===== Tipografía =====
    public static final String FONT_FAMILY = "Segoe UI";
    public static final Font FONT_TITLE    = new Font(FONT_FAMILY, Font.BOLD, 20);
    public static final Font FONT_SUBTITLE = new Font(FONT_FAMILY, Font.BOLD, 14);
    public static final Font FONT_BODY     = new Font(FONT_FAMILY, Font.PLAIN, 13);
    public static final Font FONT_LABEL    = new Font(FONT_FAMILY, Font.BOLD, 12);
    public static final Font FONT_BUTTON   = new Font(FONT_FAMILY, Font.BOLD, 13);
    public static final Font FONT_MONO     = new Font("Consolas", Font.PLAIN, 12);

    private UITheme() { }

    // ===== Fábricas =====

    /** Botón primario (azul sólido). */
    public static JButton primaryButton(String texto) {
        return flatButton(texto, PRIMARY, Color.WHITE, PRIMARY_LIGHT);
    }

    /** Botón secundario (contorno). */
    public static JButton ghostButton(String texto) {
        JButton b = flatButton(texto, BG_CARD, PRIMARY, new Color(0xEEF2FF));
        b.setBorder(new CompoundBorder(
                new LineBorder(BORDER_SOFT, 1, true),
                new EmptyBorder(9, 18, 9, 18)));
        return b;
    }

    private static JButton flatButton(String texto, Color bg, Color fg, Color hover) {
        JButton b = new JButton(texto) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                                    RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        b.setFont(FONT_BUTTON);
        b.setForeground(fg);
        b.setBackground(bg);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setContentAreaFilled(false);
        b.setOpaque(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setBorder(new EmptyBorder(10, 20, 10, 20));
        b.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseEntered(java.awt.event.MouseEvent e) { b.setBackground(hover); b.repaint(); }
            @Override public void mouseExited (java.awt.event.MouseEvent e) { b.setBackground(bg);    b.repaint(); }
        });
        return b;
    }

    /** Campo de texto con borde redondeado y padding. */
    public static JTextField textField() {
        JTextField f = new JTextField();
        styleField(f);
        return f;
    }

    public static void styleField(JTextField f) {
        f.setFont(FONT_BODY);
        f.setForeground(TEXT_PRIMARY);
        f.setBackground(BG_CARD);
        f.setBorder(new CompoundBorder(
                new LineBorder(BORDER_SOFT, 1, true),
                new EmptyBorder(8, 12, 8, 12)));
    }

    /** Tarjeta blanca con borde redondeado y padding. */
    public static JPanel card(LayoutManager layout) {
        JPanel p = new JPanel(layout);
        p.setBackground(BG_CARD);
        p.setBorder(new CompoundBorder(
                new LineBorder(BORDER_SOFT, 1, true),
                new EmptyBorder(18, 18, 18, 18)));
        return p;
    }

    /** Etiqueta de campo de formulario. */
    public static JLabel fieldLabel(String texto) {
        JLabel l = new JLabel(texto);
        l.setFont(FONT_LABEL);
        l.setForeground(TEXT_MUTED);
        return l;
    }

    /** Aplica estilo al JTable (header oscuro, filas alternas). */
    public static void styleTable(JTable t) {
        t.setFont(FONT_BODY);
        t.setRowHeight(32);
        t.setShowGrid(false);
        t.setIntercellSpacing(new Dimension(0, 0));
        t.setSelectionBackground(new Color(0xDBEAFE));
        t.setSelectionForeground(TEXT_PRIMARY);
        t.setFillsViewportHeight(true);
        t.setBackground(BG_CARD);

        t.getTableHeader().setReorderingAllowed(false);
        t.getTableHeader().setFont(FONT_LABEL);
        t.getTableHeader().setBackground(PRIMARY);
        t.getTableHeader().setForeground(Color.WHITE);
        t.getTableHeader().setPreferredSize(new Dimension(0, 38));
        t.getTableHeader().setBorder(BorderFactory.createEmptyBorder());

        // Renderer con filas alternas
        t.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            @Override public Component getTableCellRendererComponent(
                    JTable table, Object value, boolean isSelected,
                    boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? BG_CARD : ROW_ALT);
                    c.setForeground(TEXT_PRIMARY);
                }
                setBorder(new EmptyBorder(0, 12, 0, 12));
                return c;
            }
        });
    }

    /** Borde suave reutilizable. */
    public static Border softBorder() {
        return new CompoundBorder(
                new LineBorder(BORDER_SOFT, 1, true),
                new EmptyBorder(4, 8, 4, 8));
    }
}