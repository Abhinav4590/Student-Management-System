package SchoolManagementSystem;

import javax.swing.JPanel;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.LayoutManager;
import java.awt.RenderingHints;

/**
 * A JPanel with rounded corners and an optional rounded border.
 */
public class RoundedPanel extends JPanel {

    private final int arc;
    private Color bgColor;
    private Color borderColor;
    private int borderThickness;

    public RoundedPanel(LayoutManager layout, int arc, Color bgColor) {
        super(layout);
        this.arc = arc;
        this.bgColor = bgColor;
        setOpaque(false);
    }

    public void setPanelBackground(Color c) {
        this.bgColor = c;
        repaint();
    }

    /** Adds a thin rounded border matching the card's corner radius. */
    public void setRoundedBorder(Color color, int thickness) {
        this.borderColor = color;
        this.borderThickness = thickness;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(bgColor);
        g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, arc, arc);
        if (borderColor != null && borderThickness > 0) {
            g2.setColor(borderColor);
            g2.setStroke(new BasicStroke(borderThickness));
            g2.drawRoundRect(
                    borderThickness / 2,
                    borderThickness / 2,
                    getWidth() - borderThickness - 1,
                    getHeight() - borderThickness - 1,
                    arc, arc);
        }
        g2.dispose();
        super.paintComponent(g);
    }
}
