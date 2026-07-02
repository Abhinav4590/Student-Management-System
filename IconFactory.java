package SchoolManagementSystem;

import javax.swing.Icon;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Arc2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.GeneralPath;
import java.awt.geom.Line2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RoundRectangle2D;

/**
 * Generates small, crisp vector icons drawn directly with Java2D.
 *
 * The previous UI used emoji characters (e.g. "\uD83D\uDC64") for icons.
 * Emoji glyphs depend on fonts that are not guaranteed to be installed on
 * every Windows machine, which is why they were showing up as empty
 * "tofu" boxes. Hand-drawn vector icons render identically everywhere.
 */
public final class IconFactory {

    private IconFactory() {
    }

    private interface Drawer {
        void draw(Graphics2D g2, int size);
    }

    private static Icon build(int size, Drawer drawer) {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.translate(x, y);
                drawer.draw(g2, size);
                g2.dispose();
            }

            @Override
            public int getIconWidth() {
                return size;
            }

            @Override
            public int getIconHeight() {
                return size;
            }
        };
    }

    // ---------- Book (app title, login page, Subjects) ----------
    public static Icon book(int size, Color color) {
        return build(size, (g2, s) -> {
            float w = s;
            float h = s;
            float midX = w / 2f;
            float top = h * 0.16f;
            float bottom = h * 0.86f;

            g2.setColor(color);

            GeneralPath left = new GeneralPath();
            left.moveTo(midX, top + h * 0.06f);
            left.curveTo(midX * 0.55f, top, w * 0.08f, top + h * 0.02f, w * 0.06f, top + h * 0.08f);
            left.lineTo(w * 0.06f, bottom - h * 0.06f);
            left.curveTo(w * 0.08f, bottom - h * 0.12f, midX * 0.55f, bottom - h * 0.10f, midX, bottom);
            left.closePath();
            g2.fill(left);

            GeneralPath right = new GeneralPath();
            right.moveTo(midX, top + h * 0.06f);
            right.curveTo(midX * 1.45f, top, w * 0.92f, top + h * 0.02f, w * 0.94f, top + h * 0.08f);
            right.lineTo(w * 0.94f, bottom - h * 0.06f);
            right.curveTo(w * 0.92f, bottom - h * 0.12f, midX * 1.45f, bottom - h * 0.10f, midX, bottom);
            right.closePath();
            g2.fill(right);

            g2.setColor(color.darker());
            g2.setStroke(new BasicStroke(Math.max(1f, s * 0.045f)));
            g2.draw(new Line2D.Float(midX, top + h * 0.10f, midX, bottom - h * 0.02f));
        });
    }

    // ---------- Person (Student Information) ----------
    public static Icon person(int size, Color color) {
        return build(size, (g2, s) -> {
            g2.setColor(color);
            float headD = s * 0.36f;
            float headX = (s - headD) / 2f;
            float headY = s * 0.10f;
            g2.fill(new Ellipse2D.Float(headX, headY, headD, headD));

            float bodyTop = headY + headD - s * 0.02f;
            GeneralPath body = new GeneralPath();
            body.moveTo(s * 0.18f, s * 0.92f);
            body.curveTo(s * 0.18f, s * 0.62f, s * 0.30f, bodyTop, s * 0.5f, bodyTop);
            body.curveTo(s * 0.70f, bodyTop, s * 0.82f, s * 0.62f, s * 0.82f, s * 0.92f);
            body.closePath();
            g2.fill(body);
        });
    }

    // ---------- Group of people (Total Students) ----------
    public static Icon people(int size, Color color) {
        return build(size, (g2, s) -> {
            g2.setColor(color);
            float d1 = s * 0.30f;
            g2.fill(new Ellipse2D.Float(s * 0.08f, s * 0.14f, d1, d1));
            GeneralPath b1 = new GeneralPath();
            b1.moveTo(s * 0.02f, s * 0.86f);
            b1.curveTo(s * 0.02f, s * 0.62f, s * 0.10f, s * 0.48f, s * 0.23f, s * 0.48f);
            b1.curveTo(s * 0.36f, s * 0.48f, s * 0.44f, s * 0.62f, s * 0.44f, s * 0.86f);
            b1.closePath();
            g2.fill(b1);

            float d2 = s * 0.34f;
            g2.fill(new Ellipse2D.Float(s * 0.50f, s * 0.08f, d2, d2));
            GeneralPath b2 = new GeneralPath();
            b2.moveTo(s * 0.40f, s * 0.92f);
            b2.curveTo(s * 0.40f, s * 0.64f, s * 0.50f, s * 0.48f, s * 0.67f, s * 0.48f);
            b2.curveTo(s * 0.84f, s * 0.48f, s * 0.96f, s * 0.64f, s * 0.96f, s * 0.92f);
            b2.closePath();
            g2.fill(b2);
        });
    }

    // ---------- Search magnifying glass ----------
    public static Icon search(int size, Color color) {
        return build(size, (g2, s) -> {
            g2.setColor(color);
            float stroke = Math.max(1.6f, s * 0.11f);
            g2.setStroke(new BasicStroke(stroke, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            float d = s * 0.58f;
            g2.draw(new Ellipse2D.Float(s * 0.06f, s * 0.06f, d, d));
            float cx = s * 0.06f + d;
            float cy = s * 0.06f + d;
            g2.draw(new Line2D.Float(cx - d * 0.12f, cy - d * 0.12f, s * 0.94f, s * 0.94f));
        });
    }

    // ---------- Plus (Add New) ----------
    public static Icon plus(int size, Color color) {
        return build(size, (g2, s) -> {
            g2.setColor(color);
            float stroke = Math.max(2f, s * 0.16f);
            g2.setStroke(new BasicStroke(stroke, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.draw(new Line2D.Float(s * 0.5f, s * 0.14f, s * 0.5f, s * 0.86f));
            g2.draw(new Line2D.Float(s * 0.14f, s * 0.5f, s * 0.86f, s * 0.5f));
        });
    }

    // ---------- Printer (Print) ----------
    public static Icon printer(int size, Color color) {
        return build(size, (g2, s) -> {
            g2.setColor(color);
            g2.fill(new RoundRectangle2D.Float(s * 0.30f, s * 0.06f, s * 0.40f, s * 0.24f, s * 0.04f, s * 0.04f));
            g2.fill(new RoundRectangle2D.Float(s * 0.08f, s * 0.30f, s * 0.84f, s * 0.36f, s * 0.10f, s * 0.10f));
            g2.setColor(Color.WHITE);
            g2.fill(new Rectangle2D.Float(s * 0.30f, s * 0.40f, s * 0.40f, s * 0.14f));
            g2.setColor(color);
            g2.fill(new RoundRectangle2D.Float(s * 0.26f, s * 0.62f, s * 0.48f, s * 0.32f, s * 0.04f, s * 0.04f));
        });
    }

    // ---------- Pencil (Update / Edit) ----------
    public static Icon pencil(int size, Color color) {
        return build(size, (g2, s) -> {
            g2.setColor(color);
            g2.setStroke(new BasicStroke(Math.max(2f, s * 0.14f), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.draw(new Line2D.Float(s * 0.18f, s * 0.86f, s * 0.68f, s * 0.20f));

            GeneralPath tip = new GeneralPath();
            tip.moveTo(s * 0.68f, s * 0.20f);
            tip.lineTo(s * 0.82f, s * 0.06f);
            tip.lineTo(s * 0.94f, s * 0.18f);
            tip.lineTo(s * 0.80f, s * 0.32f);
            tip.closePath();
            g2.fill(tip);

            GeneralPath tail = new GeneralPath();
            tail.moveTo(s * 0.14f, s * 0.90f);
            tail.lineTo(s * 0.18f, s * 0.72f);
            tail.lineTo(s * 0.28f, s * 0.82f);
            tail.closePath();
            g2.fill(tail);
        });
    }

    // ---------- Refresh (Reset) ----------
    public static Icon refresh(int size, Color color) {
        return build(size, (g2, s) -> {
            g2.setColor(color);
            g2.setStroke(new BasicStroke(Math.max(2f, s * 0.13f), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            Arc2D.Float arc = new Arc2D.Float(s * 0.12f, s * 0.12f, s * 0.76f, s * 0.76f, 40, 260, Arc2D.OPEN);
            g2.draw(arc);

            GeneralPath head = new GeneralPath();
            head.moveTo(s * 0.72f, s * 0.06f);
            head.lineTo(s * 0.92f, s * 0.16f);
            head.lineTo(s * 0.76f, s * 0.30f);
            head.closePath();
            g2.fill(head);
        });
    }

    // ---------- Trash (Delete) ----------
    public static Icon trash(int size, Color color) {
        return build(size, (g2, s) -> {
            g2.setColor(color);
            g2.fill(new RoundRectangle2D.Float(s * 0.36f, s * 0.02f, s * 0.28f, s * 0.10f, s * 0.03f, s * 0.03f));
            g2.fill(new RoundRectangle2D.Float(s * 0.14f, s * 0.14f, s * 0.72f, s * 0.10f, s * 0.03f, s * 0.03f));

            GeneralPath bodyShape = new GeneralPath();
            bodyShape.moveTo(s * 0.20f, s * 0.26f);
            bodyShape.lineTo(s * 0.80f, s * 0.26f);
            bodyShape.lineTo(s * 0.72f, s * 0.94f);
            bodyShape.lineTo(s * 0.28f, s * 0.94f);
            bodyShape.closePath();
            g2.fill(bodyShape);

            g2.setColor(Color.WHITE);
            g2.setStroke(new BasicStroke(Math.max(1.4f, s * 0.05f)));
            g2.draw(new Line2D.Float(s * 0.38f, s * 0.36f, s * 0.40f, s * 0.84f));
            g2.draw(new Line2D.Float(s * 0.50f, s * 0.36f, s * 0.50f, s * 0.84f));
            g2.draw(new Line2D.Float(s * 0.62f, s * 0.36f, s * 0.60f, s * 0.84f));
        });
    }

    // ---------- Power (Exit) ----------
    public static Icon power(int size, Color color) {
        return build(size, (g2, s) -> {
            g2.setColor(color);
            g2.setStroke(new BasicStroke(Math.max(2f, s * 0.13f), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            Arc2D.Float arc = new Arc2D.Float(s * 0.10f, s * 0.14f, s * 0.80f, s * 0.80f, 55, 250, Arc2D.OPEN);
            g2.draw(arc);
            g2.draw(new Line2D.Float(s * 0.5f, s * 0.04f, s * 0.5f, s * 0.48f));
        });
    }

    // ---------- Calendar (Attendance) ----------
    public static Icon calendar(int size, Color color) {
        return build(size, (g2, s) -> {
            g2.setColor(color);
            g2.fill(new RoundRectangle2D.Float(s * 0.08f, s * 0.16f, s * 0.84f, s * 0.76f, s * 0.10f, s * 0.10f));

            g2.setColor(Color.WHITE);
            g2.fill(new Rectangle2D.Float(s * 0.08f, s * 0.16f, s * 0.84f, s * 0.18f));

            g2.setColor(color);
            g2.setStroke(new BasicStroke(Math.max(1.6f, s * 0.08f), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.draw(new Line2D.Float(s * 0.26f, s * 0.06f, s * 0.26f, s * 0.26f));
            g2.draw(new Line2D.Float(s * 0.74f, s * 0.06f, s * 0.74f, s * 0.26f));

            g2.setColor(Color.WHITE);
            for (int row = 0; row < 2; row++) {
                for (int col = 0; col < 3; col++) {
                    float cx = s * (0.22f + col * 0.28f);
                    float cy = s * (0.50f + row * 0.20f);
                    g2.fill(new Ellipse2D.Float(cx, cy, s * 0.08f, s * 0.08f));
                }
            }
        });
    }

    // ---------- Heart (status / ready) ----------
    public static Icon heart(int size, Color color) {
        return build(size, (g2, s) -> {
            g2.setColor(color);
            GeneralPath heartShape = new GeneralPath();
            heartShape.moveTo(s * 0.5f, s * 0.86f);
            heartShape.curveTo(s * 0.1f, s * 0.58f, s * 0.06f, s * 0.30f, s * 0.28f, s * 0.16f);
            heartShape.curveTo(s * 0.42f, s * 0.07f, s * 0.5f, s * 0.20f, s * 0.5f, s * 0.28f);
            heartShape.curveTo(s * 0.5f, s * 0.20f, s * 0.58f, s * 0.07f, s * 0.72f, s * 0.16f);
            heartShape.curveTo(s * 0.94f, s * 0.30f, s * 0.9f, s * 0.58f, s * 0.5f, s * 0.86f);
            heartShape.closePath();
            g2.fill(heartShape);
        });
    }

    // ---------- Right arrow (Submit) ----------
    public static Icon arrowRight(int size, Color color) {
        return build(size, (g2, s) -> {
            g2.setColor(color);
            g2.setStroke(new BasicStroke(Math.max(2f, s * 0.16f), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.draw(new Line2D.Float(s * 0.12f, s * 0.5f, s * 0.72f, s * 0.5f));

            GeneralPath head = new GeneralPath();
            head.moveTo(s * 0.56f, s * 0.24f);
            head.lineTo(s * 0.92f, s * 0.5f);
            head.lineTo(s * 0.56f, s * 0.76f);
            g2.draw(head);
        });
    }

    // ---------- Close X (Close / Cancel) ----------
    public static Icon close(int size, Color color) {
        return build(size, (g2, s) -> {
            g2.setColor(color);
            g2.setStroke(new BasicStroke(Math.max(2f, s * 0.15f), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.draw(new Line2D.Float(s * 0.2f, s * 0.2f, s * 0.8f, s * 0.8f));
            g2.draw(new Line2D.Float(s * 0.8f, s * 0.2f, s * 0.2f, s * 0.8f));
        });
    }
}
