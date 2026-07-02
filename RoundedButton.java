package SchoolManagementSystem;

import javax.swing.JButton;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

/**
 * A pill-shaped JButton with its own paint routine. It always keeps its
 * brand color (green / pink / red / etc.) and an automatically computed
 * contrasting text/icon color, so it stays legible on any background.
 */
public class RoundedButton extends JButton {

    private Color baseColor;
    private Color hoverColor;
    private int arc = 22;

    public RoundedButton(String text, Color baseColor) {
        super(text);
        this.baseColor = baseColor;
        this.hoverColor = baseColor.darker();
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setOpaque(false);
        setForeground(UITheme.contrastColor(baseColor));
        setFont(UITheme.FONT_BUTTON);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    public void setArc(int arc) {
        this.arc = arc;
    }

    public void setBaseColor(Color c) {
        this.baseColor = c;
        this.hoverColor = c.darker();
        setForeground(UITheme.contrastColor(c));
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        Color c = baseColor;
        if (getModel().isPressed()) {
            c = hoverColor.darker();
        } else if (getModel().isRollover()) {
            c = hoverColor;
        }

        g2.setColor(isEnabled() ? c : new Color(190, 190, 190));
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);
        g2.dispose();

        super.paintComponent(g);
    }

    @Override
    public Dimension getPreferredSize() {
        Dimension d = super.getPreferredSize();
        return new Dimension(Math.max(d.width + 10, 82), Math.max(d.height, 30));
    }
}
