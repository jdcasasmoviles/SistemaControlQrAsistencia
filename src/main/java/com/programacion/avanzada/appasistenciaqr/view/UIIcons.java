package com.programacion.avanzada.appasistenciaqr.view;

import java.awt.Color;
import javax.swing.Icon;
import org.kordamp.ikonli.Ikon;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.swing.FontIcon;

/** Catálogo centralizado de iconos vectoriales para la capa de presentación. */
public final class UIIcons {
    private UIIcons() { }
    public static Icon of(Ikon icon, int size, Color color) {
        return FontIcon.of(icon, size, color);
    }
    public static Icon home(int size, Color color) { return of(FontAwesomeSolid.HOME, size, color); }
    public static Icon userPlus(int size, Color color) { return of(FontAwesomeSolid.USER_PLUS, size, color); }
    public static Icon users(int size, Color color) { return of(FontAwesomeSolid.USERS, size, color); }
    public static Icon qr(int size, Color color) { return of(FontAwesomeSolid.QRCODE, size, color); }
    public static Icon calendar(int size, Color color) { return of(FontAwesomeSolid.CALENDAR_ALT, size, color); }
    public static Icon university(int size, Color color) { return of(FontAwesomeSolid.UNIVERSITY, size, color); }
    public static Icon userCircle(int size, Color color) { return of(FontAwesomeSolid.USER_CIRCLE, size, color); }
    public static Icon sync(int size, Color color) { return of(FontAwesomeSolid.SYNC_ALT, size, color); }
    public static Icon envelope(int size, Color color) { return of(FontAwesomeSolid.ENVELOPE, size, color); }
    public static Icon idCard(int size, Color color) { return of(FontAwesomeSolid.ID_CARD, size, color); }
    public static Icon check(int size, Color color) { return of(FontAwesomeSolid.CHECK_CIRCLE, size, color); }
    public static Icon times(int size, Color color) { return of(FontAwesomeSolid.TIMES_CIRCLE, size, color); }
    public static Icon info(int size, Color color) { return of(FontAwesomeSolid.INFO_CIRCLE, size, color); }
    public static Icon graduation(int size, Color color) { return of(FontAwesomeSolid.GRADUATION_CAP, size, color); }
    public static Icon clipboard(int size, Color color) { return of(FontAwesomeSolid.CLIPBOARD_LIST, size, color); }
    public static Icon download(int size, Color color) { return of(FontAwesomeSolid.DOWNLOAD, size, color); }
    public static Icon pdf(int size, Color color) { return of(FontAwesomeSolid.FILE_PDF, size, color);}
    public static Icon excel(int size, Color color) { return of(FontAwesomeSolid.FILE_EXCEL, size, color);}
}
