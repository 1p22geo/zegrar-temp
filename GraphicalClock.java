import javax.swing.*;
import java.awt.*;
import java.util.Calendar;

public class GraphicalClock extends JPanel {

    public GraphicalClock() {
        setBackground(Color.WHITE);
        Timer timer = new Timer(1000, e -> repaint());
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();
        int radius = Math.min(width, height) / 2 - 30;
        int centerX = width / 2;
        int centerY = height / 2;

        RadialGradientPaint gradient = new RadialGradientPaint(
            centerX, centerY, radius,
            new float[]{0.0f, 1.0f},
            new Color[]{new Color(255, 255, 240), new Color(200, 200, 180)}
        );
        g2d.setPaint(gradient);
        g2d.fillOval(centerX - radius, centerY - radius, 2 * radius, 2 * radius);

        g2d.setColor(Color.BLACK);
        g2d.setStroke(new BasicStroke(5));
        g2d.drawOval(centerX - radius, centerY - radius, 2 * radius, 2 * radius);

        for (int i = 0; i < 60; i++) {
            double angle = Math.toRadians(i * 6 - 90);
            int outerRadius = radius - 5;
            int innerRadius;
            if (i % 5 == 0) {
                innerRadius = radius - 20;
                g2d.setStroke(new BasicStroke(3));
            } else {
                innerRadius = radius - 12;
                g2d.setStroke(new BasicStroke(1));
            }
            int x1 = (int) (centerX + outerRadius * Math.cos(angle));
            int y1 = (int) (centerY + outerRadius * Math.sin(angle));
            int x2 = (int) (centerX + innerRadius * Math.cos(angle));
            int y2 = (int) (centerY + innerRadius * Math.sin(angle));
            g2d.setColor(Color.BLACK);
            g2d.drawLine(x1, y1, x2, y2);
        }

        g2d.setFont(new Font("SansSerif", Font.BOLD, 18));
        FontMetrics fm = g2d.getFontMetrics();
        for (int i = 1; i <= 12; i++) {
            double angle = Math.toRadians(i * 30 - 90);
            int x = (int) (centerX + (radius - 40) * Math.cos(angle));
            int y = (int) (centerY + (radius - 40) * Math.sin(angle));
            
            String digit = String.valueOf(i);
            int stringWidth = fm.stringWidth(digit);
            int stringHeight = fm.getAscent();
            g2d.drawString(digit, x - stringWidth / 2, y + stringHeight / 2 - 3);
        }

        Calendar now = Calendar.getInstance();
        double hours = now.get(Calendar.HOUR);
        double minutes = now.get(Calendar.MINUTE);
        double seconds = now.get(Calendar.SECOND);
        double millis = now.get(Calendar.MILLISECOND);

        double secondAngle = (seconds + millis / 1000.0) * 6 - 90;
        double minuteAngle = (minutes + seconds / 60.0) * 6 - 90;
        double hourAngle = (hours + minutes / 60.0) * 30 - 90;

        drawHand(g2d, centerX, centerY, hourAngle, radius * 0.5, new BasicStroke(8), Color.BLACK);   
        drawHand(g2d, centerX, centerY, minuteAngle, radius * 0.75, new BasicStroke(5), Color.GRAY); 
        drawHand(g2d, centerX, centerY, secondAngle, radius * 0.85, new BasicStroke(2), Color.RED);  

        g2d.setColor(Color.BLACK);
        g2d.fillOval(centerX - 6, centerY - 6, 12, 12);
    }

    private void drawHand(Graphics2D g2d, int x, int y, double angleDegrees, double length, Stroke stroke, Color color) {
        double angle = Math.toRadians(angleDegrees);
        int x2 = (int) (x + length * Math.cos(angle));
        int y2 = (int) (y + length * Math.sin(angle));
        g2d.setStroke(stroke);
        g2d.setColor(color);
        g2d.drawLine(x, y, x2, y2);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Simple Java2D Clock");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new GraphicalClock());
            frame.setSize(400, 440);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
