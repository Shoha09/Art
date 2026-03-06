package Gallery;
import MainClasses.*;

import java.awt.*;
import java.awt.geom.Point2D;
import java.util.ArrayList;

public class Crankshaft extends Art {

    int circle1Radius, circle2Radius;

    double circle1Degree, circle2Degree;
    Point2D.Double outerCircle1P, outerCircle2P;
    Point2D.Double circle1P, circle2P;

    int linesStroke;

    int pointSize;
    ArrayList<Point2D.Double> points;
    ArrayList<Integer> linesStrokes;

    public void init() {
        circle1Radius = 400; circle2Radius = 400;

        circle1Degree = mc.rand.nextInt(361); circle2Degree = mc.rand.nextInt(361);

        outerCircle1P = new Point2D.Double(mc.scp.getX() / 2, mc.scp.getY() + circle1Radius);
        outerCircle2P = new Point2D.Double(mc.scp.getX(), mc.scp.getY() / 2);

        linesStroke = 2;

        pointSize = 30;
        points = new ArrayList<>();
        linesStrokes = new ArrayList<>();

        rotate();
    }

    public void create() {

    }

    private void rotate() {
        circle1Radius += mc.rand.nextInt(3) - 1;
        if(circle1Radius == 1) { circle1Radius++; }
        if(circle1Radius == 600) { circle1Radius--; }

        circle2Radius += mc.rand.nextInt(3) - 1;
        if(circle2Radius == 1) { circle2Radius++; }
        if(circle2Radius == 600) { circle2Radius--; }

        circle1P = new Point2D.Double(Math.cos(Math.toRadians(circle1Degree)) * circle1Radius +  outerCircle1P.x + circle1Radius,
                Math.sin(Math.toRadians(circle1Degree)) * circle1Radius +  outerCircle1P.y + circle1Radius);
        circle2P = new Point2D.Double(Math.cos(Math.toRadians(circle2Degree)) * circle2Radius +  outerCircle2P.x + circle2Radius,
                Math.sin(Math.toRadians(circle2Degree)) * circle2Radius +  outerCircle2P.y + circle2Radius);
        points.add(new Point2D.Double(circle1P.x, circle2P.y));

        double degreeStep = 20;
        circle1Degree += mc.rand.nextDouble(degreeStep) - degreeStep / 2;
        circle2Degree += mc.rand.nextDouble(degreeStep) - degreeStep / 2;

        int lineStrokeStep = 3;
//        linesStroke = mp.rand.nextInt(6);
        linesStroke += mc.rand.nextInt(lineStrokeStep) - 1;
        if(linesStroke == 1) { linesStroke++; }
        if(linesStroke == 25) { linesStroke--; }

        linesStrokes.add(linesStroke);
    }
    public void draw(Graphics2D g2) {
        for (int i = 0; i < 1; i++) {
            rotate();
            mc.cc.addNewColors();
        }

        for (int i = 0; i < points.size() - 1; i++) {
            g2.setStroke(new BasicStroke(linesStrokes.get(i)));
//            g2.setColor(mp.cc.colors.get(mp.cc.colors.size() - i - 1));
//            g2.setColor(mp.colors.get(i));
            g2.setColor(mc.cc.specificColors.get(i));
            g2.drawLine((int) points.get(i).x, (int) points.get(i).y, (int) points.get(i + 1).x, (int) points.get(i + 1).y);
        }

        g2.setColor(Color.white);
        g2.drawOval((int) (outerCircle1P.x), (int) (outerCircle1P.y), circle1Radius * 2, circle1Radius * 2);
        g2.drawOval((int) (outerCircle2P.x), (int) (outerCircle2P.y), circle2Radius * 2, circle2Radius * 2);

        g2.setColor(Color.cyan);
        g2.fillOval((int) (circle1P.x - pointSize / 2), (int) (circle1P.y - pointSize / 2), pointSize, pointSize);
        g2.fillOval((int) (circle2P.x - pointSize / 2), (int) (circle2P.y - pointSize / 2), pointSize, pointSize);

        g2.setStroke(new BasicStroke(5));
        g2.setColor(Color.white);
        g2.drawLine((int) circle1P.x, (int) circle1P.y, (int) points.getLast().x, (int) points.getLast().y);
        g2.drawLine((int) circle2P.x, (int) circle2P.y, (int) points.getLast().x, (int) points.getLast().y);

        g2.setColor(Color.yellow);
        g2.fillOval((int) (points.getLast().x - pointSize / 2), (int) (points.getLast().y - pointSize / 2), pointSize, pointSize);

        // DATA
        g2.setFont(new Font("Arial Black", Font.PLAIN, 10));
        g2.setColor(Color.white);
        g2.drawString("Circle1Degree: " + circle1Degree, 20, 30);
        g2.drawString("Circle2Degree: " + circle2Degree, 20, 70);

        g2.setColor(Color.cyan);
        g2.drawString("Line Stroke: " + linesStrokes.getLast(), 20, 110);
    }

    @Override
    public void update() {

    }

    public Crankshaft(MainClass lc) {
        super(lc);
    }
}
