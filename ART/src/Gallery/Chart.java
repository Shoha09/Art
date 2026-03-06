package Gallery;
import MainClasses.*;

import java.awt.*;
import java.awt.geom.Line2D;
import java.awt.geom.Point2D;
import java.util.ArrayList;

public class Chart extends Art {

    double x, y;
    double speed = 1;
    double step = 10;
    ArrayList<Point2D.Double> points = new ArrayList<>();

    int gridWidth, gridHeight;

    public void init() {
        x = 0; y = (double) mc.screenHeight / 2;
        gridWidth = mc.screenWidth / 14; gridHeight = mc.screenHeight / 14;
    }

    @Override
    public void create() {

    }

    private void addPoint() {
        x += 1;
        y += mc.rand.nextBoolean() ? step : step * -1;
        points.add(new Point2D.Double(x, y));
    }
    private void logic() {
        addPoint();
    }

    public void draw(Graphics2D g2) {
        logic();

        g2.setColor(Color.GRAY);
        g2.setFont(new Font("IMPACT", Font.PLAIN, (int) (step * 2)));
        g2.setStroke(new BasicStroke(1));
        for (int i = 0; i < mc.screenWidth * 2 / gridWidth; i++) {
            g2.drawLine(i * gridWidth, 0, i * gridWidth, mc.screenHeight);
            g2.drawString(String.valueOf(i * gridWidth), i * gridWidth - g2.getFont().getSize() * 2, mc.screenHeight - g2.getFont().getSize() / 2);
        }
        for (int i = 0; i < mc.screenHeight * 2 / gridHeight; i++) {
            g2.drawLine(0, i * gridHeight, mc.screenWidth, i * gridHeight);
            g2.drawString(String.valueOf(mc.screenHeight - i * gridHeight), 5, i * gridHeight + g2.getFont().getSize());
        }

        g2.setColor(Color.white);
        g2.setStroke(new BasicStroke(2));
        g2.drawLine(0, mc.screenHeight / 2, mc.screenWidth, mc.screenHeight / 2);

        g2.setStroke(new BasicStroke(3));

        for (int i = 1; i < points.size(); i++) {
            // defining animal
            Color animal;
            if(points.get(i - 1).y < points.get(i).y) { animal = Color.GREEN; } // BULL
            else if(points.get(i - 1).y > points.get(i).y) { animal = Color.RED; } // BEAR
            else { animal = Color.YELLOW; } // CHEETAH
            g2.setColor(animal);

            // drawing
            g2.draw(new Line2D.Double(points.get(i - 1), points.get(i)));
            g2.draw(new Line2D.Double(points.getLast().x - 5, points.getLast().y - 5, points.getLast().x + 5, points.getLast().y - 5));
        }

        g2.setFont(new Font("IMPACT", Font.PLAIN, (int) (step * 4)));
//        g2.drawString(String.valueOf(mp.screenHeight - y), (float) (points.getLast().x + 5), (float) (points.getLast().y - 10));

        g2.setColor(Color.white);
        g2.setFont(new Font("IMPACT", Font.PLAIN, 40));

        String text = "COST OF YOUR COMPANY: " + y + "00.000";
        FontMetrics metrics = mc.getFontMetrics(g2.getFont());
        int strWidth = metrics.stringWidth(text);
//        g2.drawString(text, mp.screenWidth / 2 - strWidth / 2, 5 + g2.getFont().getSize());
        g2.setColor(Color.GREEN);
//        g2.drawString("$", mp.screenWidth / 2 + strWidth / 2, 5 + g2.getFont().getSize());

    }

    @Override
    public void update() {

    }

    public Chart(MainClass lc) {
        super(lc);
    }
}
