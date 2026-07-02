package SchoolManagementSystem;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GradientPaint;
import java.awt.LayoutManager;
import java.awt.RenderingHints;

/** Simple top-to-bottom gradient panel, used for the header bar and login backdrop. */
public class GradientPanel extends JPanel {

    private Color top;
    private Color bottom;

    public GradientPanel(LayoutManager layout, Color top, Color bottom) {
        super(layout);
        this.top = top;
        this.bottom = bottom;
        setOpaque(false);
    }

    public void setColors(Color top, Color bottom) {
        this.top = top;
        this.bottom = bottom;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setPaint(new GradientPaint(0, 0, top, 0, getHeight(), bottom));
        g2.fillRect(0, 0, getWidth(), getHeight());
        g2.dispose();
        super.paintComponent(g);
    }
}
