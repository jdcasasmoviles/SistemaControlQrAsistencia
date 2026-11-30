package com.programacion.avanzada.appasistenciaqr.view;

import com.formdev.flatlaf.FlatLightLaf;
import com.programacion.avanzada.appasistenciaqr.model.Sesion;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/** Ventana contenedora: navegación y composición visual; sin reglas de negocio. */
public class VentanaPrincipal extends JFrame {
    
    private final PanelRegistroUsuario panelRegistro;
    private final PanelListaUsuarios panelLista;
    private final PanelValidacionQR panelValidacion;
    private final PanelAsistencia panelAsistencia;
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel contentCards = new JPanel(cardLayout);
    private final List<JButton> navButtons = new ArrayList<>();
    private JLabel pageTitle;
    private JLabel pageSubtitle;

    public VentanaPrincipal() {
        aplicarTema();
        setTitle("AulaPass | Control de acceso y asistencia");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1360, 860);
        setMinimumSize(new Dimension(1080, 700));
        setLocationRelativeTo(null);

        panelRegistro = new PanelRegistroUsuario();
        panelLista = new PanelListaUsuarios();
        panelValidacion = new PanelValidacionQR();
        panelAsistencia = new PanelAsistencia();

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UITheme.BG_APP);
        root.add(crearSidebar(), BorderLayout.WEST);
        root.add(crearWorkspace(), BorderLayout.CENTER);
        setContentPane(root);
        mostrarSeccion(0);
    }

    private void aplicarTema() {
        try { FlatLightLaf.setup(); } catch (Exception ignored) { }
        UIManager.put("defaultFont", UITheme.FONT_BODY);
        UIManager.put("Component.arc", 12);
        UIManager.put("Button.arc", 12);
        UIManager.put("TextComponent.arc", 10);
        UIManager.put("ScrollBar.thumbArc", 999);
        UIManager.put("ScrollBar.width", 10);
        UIManager.put("Table.rowHeight", 42);
        UIManager.put("TabbedPane.showTabSeparators", false);
        UIManager.put("Component.focusColor", UITheme.PRIMARY_LIGHT);
        UIManager.put("TextField.borderColor", UITheme.BORDER_SOFT);
    }

    private JPanel crearSidebar() {
        JPanel side = new JPanel(new BorderLayout());
        side.setPreferredSize(new Dimension(238, 0));
        side.setBackground(UITheme.SIDEBAR);
        side.setBorder(new EmptyBorder(22, 15, 18, 15));

        JPanel brand = new JPanel(new BorderLayout(11, 0));
        brand.setOpaque(false);
        JLabel logo = new JLabel(UIIcons.graduation(25, Color.WHITE), SwingConstants.CENTER);
        logo.setOpaque(true); logo.setBackground(new Color(28, 112, 244));
        logo.setForeground(Color.WHITE); logo.setFont(new Font("Segoe UI", Font.BOLD, 25));
        logo.setPreferredSize(new Dimension(43, 43));
        logo.setBorder(new EmptyBorder(4, 4, 4, 4));
        JPanel brandText = new JPanel(); brandText.setOpaque(false);
        brandText.setLayout(new BoxLayout(brandText, BoxLayout.Y_AXIS));
        JLabel name = new JLabel("AulaPass"); name.setForeground(Color.WHITE);
        name.setFont(new Font("Segoe UI", Font.BOLD, 21));
        JLabel desc = new JLabel("CONTROL ACADÉMICO"); desc.setForeground(new Color(167, 198, 238));
        desc.setFont(new Font("Segoe UI", Font.BOLD, 9));
        brandText.add(name); brandText.add(Box.createVerticalStrut(3)); brandText.add(desc);
        brand.add(logo, BorderLayout.WEST); brand.add(brandText, BorderLayout.CENTER);

        JPanel nav = new JPanel(); nav.setOpaque(false);
        nav.setLayout(new BoxLayout(nav, BoxLayout.Y_AXIS));
        nav.setBorder(new EmptyBorder(38, 0, 0, 0));
        addNav(nav, UIIcons.home(18, new Color(218, 231, 249)), "Resumen", 0);
        addNav(nav, UIIcons.userPlus(18, new Color(218, 231, 249)), "Registrar usuario", 1);
        addNav(nav, UIIcons.users(18, new Color(218, 231, 249)), "Usuarios", 2);
        addNav(nav, UIIcons.qr(18, new Color(218, 231, 249)), "Validar QR", 3);
        addNav(nav, UIIcons.calendar(18, new Color(218, 231, 249)), "Asistencia", 4);

        JPanel footer = new JPanel(); footer.setOpaque(false);
        footer.setLayout(new BoxLayout(footer, BoxLayout.Y_AXIS));
        JLabel uni = new JLabel("UNIVERSIDAD  •  2026", UIIcons.university(15, new Color(164, 194, 230)), SwingConstants.CENTER);
        uni.setIconTextGap(7);
        uni.setAlignmentX(Component.CENTER_ALIGNMENT); uni.setForeground(new Color(164, 194, 230));
        uni.setFont(new Font("Segoe UI", Font.BOLD, 10));
        JLabel version = new JLabel("Sistema de acceso QR", SwingConstants.CENTER);
        version.setAlignmentX(Component.CENTER_ALIGNMENT); version.setForeground(new Color(130, 165, 207));
        version.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        footer.add(new JSeparator()); footer.add(Box.createVerticalStrut(14)); footer.add(uni); footer.add(Box.createVerticalStrut(5)); footer.add(version);
        side.add(brand, BorderLayout.NORTH); side.add(nav, BorderLayout.CENTER); side.add(footer, BorderLayout.SOUTH);
        return side;
    }

    private void addNav(JPanel nav, Icon icon, String text, int index) {
        JButton b = new JButton(text, icon);
        b.setIconTextGap(15);
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setForeground(new Color(218, 231, 249));
        b.setBackground(UITheme.SIDEBAR);
        b.setBorder(new EmptyBorder(13, 13, 13, 10));
        b.setFocusPainted(false); b.setContentAreaFilled(false); b.setOpaque(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        b.addActionListener(e -> mostrarSeccion(index));
        navButtons.add(b); nav.add(b); nav.add(Box.createVerticalStrut(7));
    }

    private JPanel crearWorkspace() {
        JPanel work = new JPanel(new BorderLayout(0, 0));
        work.setBackground(UITheme.BG_APP);
        work.add(crearTopbar(), BorderLayout.NORTH);
        contentCards.setBackground(UITheme.BG_APP);
        contentCards.setBorder(new EmptyBorder(10, 24, 24, 24));
        contentCards.add(panelRegistro, "1");
        contentCards.add(panelLista, "2");
        contentCards.add(panelValidacion, "3");
        contentCards.add(panelAsistencia, "4");
        JPanel resumen = crearResumen();
        contentCards.add(resumen, "0");
        work.add(contentCards, BorderLayout.CENTER);
        return work;
    }

    private JPanel crearTopbar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(Color.WHITE);
        bar.setBorder(new EmptyBorder(17, 26, 16, 26));
        JPanel titles = new JPanel(); titles.setOpaque(false);
        titles.setLayout(new BoxLayout(titles, BoxLayout.Y_AXIS));
        pageTitle = new JLabel("Resumen"); pageTitle.setFont(new Font("Segoe UI", Font.BOLD, 22)); pageTitle.setForeground(UITheme.TEXT_PRIMARY);
        pageSubtitle = new JLabel("Vista general del sistema de acceso y asistencia"); pageSubtitle.setFont(UITheme.FONT_BODY); pageSubtitle.setForeground(UITheme.TEXT_MUTED);
        titles.add(pageTitle); titles.add(Box.createVerticalStrut(4)); titles.add(pageSubtitle);
        JLabel admin = new JLabel("Administrador  ▾", UIIcons.userCircle(17, UITheme.PRIMARY), SwingConstants.LEFT);
        admin.setIconTextGap(9); admin.setFont(UITheme.FONT_LABEL); admin.setForeground(UITheme.PRIMARY);
        admin.setOpaque(true); admin.setBackground(new Color(239, 245, 255)); admin.setBorder(new EmptyBorder(10, 14, 10, 14));
        bar.add(titles, BorderLayout.WEST); bar.add(admin, BorderLayout.EAST);
        return bar;
    }

    private JPanel crearResumen() {
        JPanel p = new JPanel(new GridBagLayout()); p.setOpaque(false);
        JPanel card = UITheme.card(new BorderLayout(12, 12));
        JLabel title = UITheme.sectionTitle("Bienvenido a AulaPass");
        JLabel hint = new JLabel("Selecciona una sección en el menú para gestionar usuarios, validar códigos QR y consultar asistencias.");
        hint.setForeground(UITheme.TEXT_MUTED); hint.setFont(UITheme.FONT_BODY);
        JPanel copy = new JPanel(); copy.setOpaque(false); copy.setLayout(new BoxLayout(copy, BoxLayout.Y_AXIS));
        copy.add(title); copy.add(Box.createVerticalStrut(8)); copy.add(hint);
        card.add(copy, BorderLayout.NORTH);
        JPanel tiles = new JPanel(new GridLayout(1, 3, 14, 0)); tiles.setOpaque(false);
        tiles.add(resumenTile(UIIcons.userPlus(24, UITheme.PRIMARY_LIGHT), "Registrar usuarios", "Crear nuevos accesos", new Color(232, 242, 255)));
        tiles.add(resumenTile(UIIcons.qr(24, UITheme.PRIMARY_LIGHT), "Validar código QR", "Verificar identidad", new Color(232, 250, 245)));
        tiles.add(resumenTile(UIIcons.calendar(24, UITheme.PRIMARY_LIGHT), "Control de asistencia", "Consultar registros", new Color(245, 239, 255)));
        card.add(tiles, BorderLayout.CENTER);
        p.add(card, new GridBagConstraints()); return p;
    }

    private JPanel resumenTile(Icon icon, String title, String subtitle, Color tint) {
        JPanel tile = new JPanel(); tile.setBackground(Color.WHITE); tile.setBorder(BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(UITheme.BORDER_SOFT, 1, true), new EmptyBorder(18, 16, 18, 16)));
        tile.setLayout(new BoxLayout(tile, BoxLayout.Y_AXIS));
        JLabel i = new JLabel(icon); i.setOpaque(true); i.setBackground(tint); i.setBorder(new EmptyBorder(12, 13, 12, 13));
        JLabel t = new JLabel(title); t.setFont(UITheme.FONT_SUBTITLE); t.setForeground(UITheme.TEXT_PRIMARY);
        JLabel s = new JLabel(subtitle); s.setFont(UITheme.FONT_BODY); s.setForeground(UITheme.TEXT_MUTED);
        tile.add(i); tile.add(Box.createVerticalStrut(14)); tile.add(t); tile.add(Box.createVerticalStrut(5)); tile.add(s); return tile;
    }

    private void mostrarSeccion(int index) {
        String[] titles = {"Resumen", "Registrar usuario", "Usuarios registrados", "Validar acceso QR", "Registro de asistencia"};
        String[] subtitles = {"Vista general del sistema de acceso y asistencia", "Completa los datos para crear un nuevo acceso", "Administra los usuarios registrados en el sistema", "Verifica la identidad mediante un código QR", "Consulta los accesos registrados en el sistema"};
        pageTitle.setText(titles[index]); pageSubtitle.setText(subtitles[index]);
        cardLayout.show(contentCards, String.valueOf(index));
        for (int i = 0; i < navButtons.size(); i++) {
            boolean active = i == index;
            navButtons.get(i).setOpaque(active);
            navButtons.get(i).setBackground(active ? new Color(17, 96, 210) : UITheme.SIDEBAR);
            navButtons.get(i).setForeground(active ? Color.WHITE : new Color(218, 231, 249));
        }
    }

    
    public PanelRegistroUsuario getPanelRegistro() { return panelRegistro; }
    public PanelListaUsuarios getPanelLista() { return panelLista; }
    public PanelValidacionQR getPanelValidacion() { return panelValidacion; }
    public PanelAsistencia getPanelAsistencia() { return panelAsistencia; }
}
