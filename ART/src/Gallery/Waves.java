package Gallery;
import MainClasses.*;

import java.awt.*;
import java.awt.geom.Point2D;
import java.util.ArrayList;


public class Waves extends Art {

    double x, xStep, constXStep;
    double y, yStep, constYStep;
    double radius, radiusStep;
    double angleDeg, angleDegStep;

    Point2D.Double p;
    ArrayList<Point2D.Double> points;

    int shapesSize;

    public void init() {
        x = mc.scp.getX(); xStep = 15.25; constXStep = xStep;
        y = mc.scp.getY(); yStep = 15.25; constYStep = yStep;
        radius = 1; radiusStep = 5;
        angleDeg = 0; angleDegStep = 0.25;

        p = new Point2D.Double(x, y);
        points = new ArrayList<>();

        shapesSize = 50;
    }

    public void create() {
        update();
    }
    public void update() {
        int randNumX = mc.rand.nextInt(3);
        if(randNumX == 0) { xStep = constXStep; }
        else if(randNumX == 1) { xStep = -constXStep; }
        else { xStep = 0; }

        int randNumY = mc.rand.nextInt(3);
        if(randNumY == 0) { yStep = constYStep; }
        else if(randNumY == 1) { yStep = -constYStep; }
        else { yStep = 0; }

        angleDegStep *= mc.rand.nextInt(11) == 0 ? -1 : 1;
        angleDeg += angleDegStep;
        radius += mc.rand.nextBoolean() ? radiusStep : -radiusStep;

//        x -= xStep;
//        y -= yStep;
//        points.add(new Point2D.Double(x, y));
//        mp.addNewColor();
//
//        if(mp.rand.nextBoolean()) { x = Math.sin(angleDeg) * radius + mp.screenCenterP.x; }
//        else { y = Math.cos(angleDeg) * radius + mp.screenCenterP.y; }
//        points.add(new Point2D.Double(x, y));
//        mp.addNewColor();

        x = Math.sin(angleDeg) * radius + mc.scp.x;
        y = Math.cos(angleDeg) * radius + mc.scp.y;
        points.add(new Point2D.Double(x, y));
        for (int i = 0; i < 1; i++) { mc.cc.addNewColors(); }
//        mp.setBackground(mp.greyColors.getLast());
//        mp.setBackground(mp.colors.getLast());
    }

    public void draw(Graphics2D g2) {
        for (int i = 0; i < 1; i++) { update(); }

        g2.setStroke(new BasicStroke(1));
        for (int i = 0; i < points.size() - 1; i++) {
//            g2.setColor(mp.cc.randGreyColors.get(i));
            g2.setColor(mc.cc.greyColors.get(mc.cc.greyColors.size() - i - 1));
//            g2.setColor(mp.colors.get(mp.colors.size() - i - 1));

//            g2.drawLine((int) points.get(i).x, (int) points.get(i).y, (int) points.get(i + 1).x, (int) points.get(i + 1).y);
//            g2.drawLine((int) points.get(i).x + shapesSize, (int) points.get(i).y + shapesSize, (int) points.get(i + 1).x + shapesSize, (int) points.get(i + 1).y + shapesSize);
//            g2.drawLine((int) points.get(i).x + shapesSize, (int) points.get(i).y, (int) points.get(i + 1).x + shapesSize, (int) points.get(i + 1).y);
//            g2.drawLine((int) points.get(i).x, (int) points.get(i).y + shapesSize, (int) points.get(i + 1).x, (int) points.get(i + 1).y + shapesSize);

//            g2.drawLine((int) points.get(i).x + shapesSize, (int) points.get(i).y + shapesSize, (int) points.get(i + 1).x + shapesSize, (int) points.get(i + 1).y + shapesSize);

//            g2.drawLine((int) points.get(i).x, (int) points.get(i).y, (int) points.get(i + 1).x + shapesSize, (int) points.get(i + 1).y + shapesSize);
//            g2.drawLine((int) points.get(i).x, (int) points.get(i).y + shapesSize, (int) points.get(i + 1).x + shapesSize, (int) points.get(i + 1).y);

//            g2.drawOval((int) points.get(i).x, (int) points.get(i).y, shapesSize, shapesSize);
            g2.fillRect((int) points.get(i).x, (int) points.get(i).y, shapesSize, shapesSize);

            g2.drawLine(mc.scp.x, mc.scp.y, (int) points.get(i).x, (int) points.get(i).y);
            g2.drawLine(mc.scp.x, mc.scp.y, (int) points.get(i).x + shapesSize, (int) points.get(i).y);
            g2.drawLine(mc.scp.x, mc.scp.y, (int) points.get(i).x, (int) points.get(i).y + shapesSize);
            g2.drawLine(mc.scp.x, mc.scp.y, (int) points.get(i).x + shapesSize, (int) points.get(i).y + shapesSize);
        }
    }

    public Waves(MainClass lc) {
        super(lc);
    }
}
