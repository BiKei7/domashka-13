import javax.swing.*;
import java.awt.*;

public class LibraryUseCaseDiagram_DZ13 extends JPanel {

    public static void main(String[] args) {
        JFrame frame = new JFrame("UML Use Case Diagram — Library Network (DZ 13)");
        frame.setSize(1500, 900);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new LibraryUseCaseDiagram_DZ13());
        frame.setVisible(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setFont(new Font("Arial", Font.PLAIN, 16));
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // === ACTORS ===
        drawActor(g2, "Читатель", 80, 100);
        drawActor(g2, "Библиотекарь", 80, 350);
        drawActor(g2, "Администратор", 80, 600);

        // === USE CASE GROUPS ===

        // Reader UC
        drawUseCase(g2, "Регистрация", 350, 90);
        drawUseCase(g2, "Просмотр книг", 350, 150);
        drawUseCase(g2, "Поиск книг", 350, 210);
        drawUseCase(g2, "Бронирование книги", 350, 270);
        drawUseCase(g2, "Отмена бронирования", 350, 330);
        drawUseCase(g2, "История бронирований", 350, 390);

        // Librarian UC
        drawUseCase(g2, "Добавить книгу", 700, 140);
        drawUseCase(g2, "Удалить книгу", 700, 200);
        drawUseCase(g2, "Учёт выдачи", 700, 260);
        drawUseCase(g2, "Учёт возврата", 700, 320);
        drawUseCase(g2, "Активные бронирования", 700, 380);
        drawUseCase(g2, "Управление каталогом", 700, 440);

        // Admin UC
        drawUseCase(g2, "Управление филиалами", 1050, 200);
        drawUseCase(g2, "Управление пользователями", 1050, 260);
        drawUseCase(g2, "Просмотр аналитики", 1050, 320);

        // === LINES ===
        // Reader → use cases
        drawLine(g2, 120, 120, 350, 120);
        drawLine(g2, 120, 120, 350, 170);
        drawLine(g2, 120, 120, 350, 230);
        drawLine(g2, 120, 120, 350, 290);
        drawLine(g2, 120, 120, 350, 350);
        drawLine(g2, 120, 120, 350, 410);

        // Librarian inherits Reader
        drawInheritance(g2, 120, 360, 120, 160);

        // Librarian → use cases
        drawLine(g2, 120, 380, 700, 170);
        drawLine(g2, 120, 380, 700, 230);
        drawLine(g2, 120, 380, 700, 290);
        drawLine(g2, 120, 380, 700, 350);
        drawLine(g2, 120, 380, 700, 410);
        drawLine(g2, 120, 380, 700, 470);

        // Admin inherits Librarian
        drawInheritance(g2, 120, 610, 120, 380);

        // Admin → use cases
        drawLine(g2, 120, 630, 1050, 220);
        drawLine(g2, 120, 630, 1050, 280);
        drawLine(g2, 120, 630, 1050, 340);
    }

    // === DRAW ACTOR ===
    void drawActor(Graphics2D g, String name, int x, int y) {
        g.drawOval(x, y, 30, 30); // head
        g.drawLine(x + 15, y + 30, x + 15, y + 80); // body
        g.drawLine(x + 15, y + 40, x - 10, y + 60); // left arm
        g.drawLine(x + 15, y + 40, x + 40, y + 60); // right arm
        g.drawLine(x + 15, y + 80, x - 5, y + 110); // left leg
        g.drawLine(x + 15, y + 80, x + 35, y + 110); // right leg
        g.drawString(name, x - 10, y - 10);
    }

    // === DRAW USE CASE ===
    void drawUseCase(Graphics2D g, String text, int x, int y) {
        int w = 230, h = 50;
        g.drawOval(x, y, w, h);
        g.drawString(text, x + 20, y + 30);
    }

    // === SIMPLE LINE ===
    void drawLine(Graphics2D g, int x1, int y1, int x2, int y2) {
        g.drawLine(x1, y1, x2, y2);
    }

    // === INHERITANCE ARROW ===
    void drawInheritance(Graphics2D g, int x1, int y1, int x2, int y2) {
        g.drawLine(x1, y1, x2, y2);
        Polygon arrow = new Polygon();
        arrow.addPoint(x2, y2);
        arrow.addPoint(x2 - 10, y2 - 10);
        arrow.addPoint(x2 + 10, y2 - 10);
        g.drawPolygon(arrow);
    }
}
