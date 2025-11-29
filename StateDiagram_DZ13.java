import javax.swing.*;
import java.awt.*;

public class StateDiagram_DZ13 extends JPanel {

    public static void main(String[] args) {
        JFrame frame = new JFrame("UML State Machine — Ticket System (DZ 13)");
        frame.setSize(1400, 900);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new StateDiagram_DZ13());
        frame.setVisible(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setFont(new Font("Arial", Font.PLAIN, 16));
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // --- STATES ---
        drawState(g2, "Idle", 150, 150);
        drawState(g2, "Selecting Movie", 450, 150);
        drawState(g2, "Selecting Seats", 750, 150);
        drawState(g2, "Processing Payment", 1050, 150);
        drawState(g2, "Printing Ticket", 750, 350);
        drawState(g2, "Completed", 450, 350);
        drawState(g2, "Cancelled", 150, 350);

        // --- START & END ---
        drawStart(g2, 50, 170);
        drawArrow(g2, 70, 190, 150, 190);

        drawFinal(g2, 450, 500);

        // --- TRANSITIONS ---
        drawArrow(g2, 240, 180, 450, 180, "Start selection");
        drawArrow(g2, 640, 180, 750, 180, "Select seats");
        drawArrow(g2, 940, 180, 1050, 180, "Proceed to payment");

        drawArrow(g2, 1150, 220, 850, 370, "Payment OK");
        drawArrow(g2, 1150, 180, 200, 380, "Payment Failed");

        drawArrow(g2, 840, 380, 450, 380, "Ticket Printed");

        // Cancel from anywhere
        drawDashedArrow(g2, 750, 150, 200, 380, "Cancel");
        drawDashedArrow(g2, 1050, 150, 200, 380, "Cancel");
        drawDashedArrow(g2, 750, 350, 200, 380, "Cancel");
    }

    // === STATE SHAPE ===
    void drawState(Graphics2D g, String name, int x, int y) {
        g.drawRoundRect(x, y, 180, 60, 20, 20);
        g.drawString(name, x + 20, y + 35);
    }

    // === START STATE ===
    void drawStart(Graphics2D g, int x, int y) {
        g.fillOval(x, y, 30, 30);
    }

    // === FINAL STATE ===
    void drawFinal(Graphics2D g, int x, int y) {
        g.drawOval(x, y, 40, 40);
        g.fillOval(x + 10, y + 10, 20, 20);
    }

    // === NORMAL ARROW ===
    void drawArrow(Graphics2D g, int x1, int y1, int x2, int y2) {
        drawArrow(g, x1, y1, x2, y2, null);
    }

    void drawArrow(Graphics2D g, int x1, int y1, int x2, int y2, String label) {
        g.drawLine(x1, y1, x2, y2);

        int size = 10;
        double angle = Math.atan2(y2 - y1, x2 - x1);

        int xA = (int)(x2 - size * Math.cos(angle - Math.PI/6));
        int yA = (int)(y2 - size * Math.sin(angle - Math.PI/6));
        int xB = (int)(x2 - size * Math.cos(angle + Math.PI/6));
        int yB = (int)(y2 - size * Math.sin(angle + Math.PI/6));

        g.fillPolygon(new int[]{x2, xA, xB}, new int[]{y2, yA, yB}, 3);

        if (label != null) {
            g.drawString(label, (x1 + x2) / 2 - 20, y1 - 10);
        }
    }

    // === DASHED CANCEL ARROW ===
    void drawDashedArrow(Graphics2D g, int x1, int y1, int x2, int y2, String label) {
        Stroke old = g.getStroke();
        float[] dash = {10f};
        g.setStroke(new BasicStroke(2, BasicStroke.CAP_BUTT,
                BasicStroke.JOIN_BEVEL, 1f, dash, 0f));

        drawArrow(g, x1, y1, x2, y2, label);
        g.setStroke(old);
    }
}
