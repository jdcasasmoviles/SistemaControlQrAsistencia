package com.programacion.avanzada.appasistenciaqr.view;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

public final class UITheme {
    public static final Color PRIMARY = new Color(10, 39, 83);
    public static final Color SIDEBAR = new Color(7, 35, 78);
    public static final Color PRIMARY_LIGHT = new Color(15, 102, 245);
    public static final Color ACCENT = new Color(16, 160, 116);
    public static final Color DANGER = new Color(211, 75, 75);
    public static final Color WARNING = new Color(230, 160, 48);
    public static final Color BG_APP = new Color(241, 246, 253);
    public static final Color BG_CARD = Color.WHITE;
    public static final Color BORDER_SOFT = new Color(218, 229, 245);
    public static final Color TEXT_PRIMARY = new Color(11, 31, 72);
    public static final Color TEXT_MUTED = new Color(111, 125, 145);
    public static final Color ROW_ALT = new Color(247, 249, 252);
    public static final String FONT_FAMILY = "Segoe UI";
    public static final Font FONT_TITLE = new Font(FONT_FAMILY, Font.BOLD, 23);
    public static final Font FONT_SUBTITLE = new Font(FONT_FAMILY, Font.BOLD, 16);
    public static final Font FONT_BODY = new Font(FONT_FAMILY, Font.PLAIN, 13);
    public static final Font FONT_LABEL = new Font(FONT_FAMILY, Font.BOLD, 12);
    public static final Font FONT_BUTTON = new Font(FONT_FAMILY, Font.BOLD, 13);
    public static final Font FONT_MONO = new Font("Consolas", Font.PLAIN, 12);

    private UITheme() { }

    public static JButton primaryButton(String text) {
        return button(text, PRIMARY_LIGHT, Color.WHITE, new Color(29, 83, 160));
    }
    public static JButton ghostButton(String text) {
        JButton b = button(text, Color.WHITE, PRIMARY, new Color(239, 245, 253));
        b.setBorder(new CompoundBorder(new LineBorder(BORDER_SOFT, 1, true),
                new EmptyBorder(9, 16, 9, 16)));
        return b;
    }
    private static JButton button(String text, Color base, Color foreground, Color hover) {
        JButton b = new JButton(text);
        b.setFont(FONT_BUTTON);
        b.setForeground(foreground);
        b.setBackground(base);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setContentAreaFilled(false);
        b.setOpaque(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setBorder(new EmptyBorder(10, 18, 10, 18));
        b.setUI(new javax.swing.plaf.basic.BasicButtonUI() {
            @Override public void paint(Graphics g, JComponent c) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                AbstractButton ab = (AbstractButton)c;
                ButtonModel m = ab.getModel();
                g2.setColor(m.isRollover() ? hover : base);
                g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), 12, 12);
                g2.dispose();
                super.paint(g, c);
            }
        });
        return b;
    }
    public static JTextField textField() {
        JTextField f = new JTextField();
        f.setFont(FONT_BODY);
        f.setForeground(TEXT_PRIMARY);
        f.setBackground(Color.WHITE);
        f.setCaretColor(PRIMARY_LIGHT);
        f.setPreferredSize(new Dimension(220, 42));
        f.setBorder(new CompoundBorder(new LineBorder(BORDER_SOFT, 1, true),
                new EmptyBorder(8, 11, 8, 11)));
        return f;
    }
    public static JPanel card(LayoutManager layout) {
        JPanel p = new JPanel(layout);
        p.setBackground(BG_CARD);
        p.setBorder(new CompoundBorder(new LineBorder(BORDER_SOFT, 1, true),
                new EmptyBorder(20, 20, 20, 20)));
        return p;
    }
    public static JLabel fieldLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(FONT_LABEL);
        l.setForeground(TEXT_MUTED);
        return l;
    }
    public static JLabel sectionTitle(String text) {
        JLabel l = new JLabel(text);
        l.setFont(FONT_SUBTITLE);
        l.setForeground(TEXT_PRIMARY);
        return l;
    }
    public static void styleTable(JTable t) {
        t.setFont(FONT_BODY);
        t.setRowHeight(43);
        t.setShowGrid(false);
        t.setIntercellSpacing(new Dimension(0, 0));
        t.setSelectionBackground(new Color(224, 238, 255));
        t.setSelectionForeground(TEXT_PRIMARY);
        t.setFillsViewportHeight(true);
        t.setBackground(Color.WHITE);
        t.setForeground(TEXT_PRIMARY);
        t.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        t.setAutoCreateRowSorter(true);
        t.getTableHeader().setReorderingAllowed(false);
        t.getTableHeader().setFont(FONT_LABEL);
        t.getTableHeader().setBackground(new Color(239, 245, 254));
        t.getTableHeader().setForeground(PRIMARY);
        t.getTableHeader().setPreferredSize(new Dimension(0, 44));
        t.getTableHeader().setBorder(BorderFactory.createEmptyBorder());
        t.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean selected, boolean focus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, selected, focus, row, column);
                if (!selected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : ROW_ALT);
                    c.setForeground(TEXT_PRIMARY);
                }
                setBorder(new EmptyBorder(0, 12, 0, 12));
                return c;
            }
        });
    }
    public static JScrollPane tableScroll(JTable table) {
        JScrollPane s = new JScrollPane(table);
        s.setBorder(new LineBorder(BORDER_SOFT, 1, true));
        s.getViewport().setBackground(Color.WHITE);
        return s;
    }
    public static JPanel pageHeading(String title, String subtitle) {
        JPanel p = new JPanel();
        p.setOpaque(false);
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        JLabel t = sectionTitle(title);
        JLabel st = new JLabel(subtitle);
        st.setFont(FONT_BODY);
        st.setForeground(TEXT_MUTED);
        p.add(t);
        p.add(Box.createVerticalStrut(5));
        p.add(st);
        return p;
    }
}
