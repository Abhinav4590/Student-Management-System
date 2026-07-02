package SchoolManagementSystem;

import java.awt.Color;
import java.awt.Font;

/**
 * Central place for every color and font used across the app.
 * Keeping this in one file means the palette stays consistent
 * no matter which screen is being drawn.
 */
public class UITheme {

    // ---------- Pink palette ----------
    public static final Color PINK_BG        = new Color(255, 240, 246);
    public static final Color PINK_BG_2       = new Color(255, 225, 236);
    public static final Color PINK_PRIMARY    = new Color(233, 30, 99);
    public static final Color PINK_PRIMARY_DARK = new Color(194, 24, 91);
    public static final Color PINK_SOFT       = new Color(255, 214, 229);
    public static final Color CARD_BG         = Color.WHITE;
    public static final Color CARD_BORDER     = new Color(255, 200, 219);
    public static final Color FIELD_BG        = Color.WHITE;
    public static final Color TEXT_DARK       = new Color(55, 40, 48);
    public static final Color TEXT_MUTED      = new Color(150, 110, 130);

    // ---------- Brand-colored buttons ----------
    public static final Color GREEN   = new Color(102, 187, 106);
    public static final Color LAVENDER = new Color(154, 133, 216);
    public static final Color ROSE    = new Color(240, 98, 146);
    public static final Color AMBER   = new Color(255, 183, 51);
    public static final Color RED     = new Color(239, 83, 80);
    public static final Color PURPLE  = new Color(142, 108, 199);
    public static final Color BLUE    = new Color(66, 165, 245);

    // ---------- Fonts ----------
    public static final Font FONT_APP_TITLE = new Font("Segoe UI", Font.BOLD, 21);
    public static final Font FONT_TITLE     = new Font("Segoe UI", Font.BOLD, 22);
    public static final Font FONT_SUBTITLE  = new Font("Segoe UI", Font.BOLD, 13);
    public static final Font FONT_LABEL     = new Font("Segoe UI", Font.BOLD, 11);
    public static final Font FONT_FIELD     = new Font("Segoe UI", Font.PLAIN, 12);
    public static final Font FONT_BUTTON    = new Font("Segoe UI", Font.BOLD, 12);

    private UITheme() {
    }

    public static Color contrastColor(Color c) {
        double lum = (0.299 * c.getRed() + 0.587 * c.getGreen() + 0.114 * c.getBlue());
        return lum > 150 ? Color.BLACK : Color.WHITE;
    }
}
