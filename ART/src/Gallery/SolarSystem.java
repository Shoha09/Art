package Gallery;
import MainClasses.*;

import java.awt.*;
import java.awt.geom.Point2D;
import java.util.ArrayList;

public class SolarSystem extends Art {

    int radius1, radius2;
    double degree1, degree2;
    double degree1Step, degree2Step;

    int point1Size, point2Size;

    Point2D.Double point1, point2;

    ArrayList<Point2D.Double> point1Pattern, point2Pattern;

    @Override
    public void init() {
        mc.timer.setDelay(1);
        mc.cc.hsbHoeStep = 0.005f;

        radius1 = 200; radius2 = radius1 * 2;
        degree1 = 180; degree2 = 180;
        degree1Step = 3.3;
        degree2Step = degree1Step * 3;

        point1Size = radius1 / 10; point2Size = radius2 / 10;

        point1 = new Point2D.Double(Math.cos(Math.toRadians(degree1)) * radius1 + mc.scp.x,
                Math.sin(Math.toRadians(degree1)) * radius1 + mc.scp.y);
        point2 = new Point2D.Double(Math.cos(Math.toRadians(degree2)) * radius2 + mc.scp.x,
                Math.sin(Math.toRadians(degree2)) * radius2 + mc.scp.y);

        point1Pattern = new ArrayList<>(); point2Pattern = new ArrayList<>();
    }

    @Override
    public void create() {}

    private void move() {
        double offset = 2;
        double offsetX = mc.rand.nextBoolean() ? offset : -offset;
        double offsetY = mc.rand.nextBoolean() ? offset : -offset;
        mc.scp = new Point((int) (mc.scp.x + offsetX), (int) (mc.scp.y + offsetY));

        degree1 += degree1Step;
        degree2 += degree2Step;

        point1 = new Point2D.Double(Math.cos(Math.toRadians(degree1)) * radius1 + mc.scp.x,
                Math.sin(Math.toRadians(degree1)) * radius1 + mc.scp.y);
        point2 = new Point2D.Double(Math.cos(Math.toRadians(degree2)) * radius2 + mc.scp.x,
                Math.sin(Math.toRadians(degree2)) * radius2 + mc.scp.y);

        point1Pattern.add(new Point2D.Double(point1.x, point1.y));
        point2Pattern.add(new Point2D.Double(point2.x, point2.y));
    }

    @Override
    public void draw(Graphics2D g2) {
        for (int i = 0; i < point1Pattern.size(); i++) {
            g2.setColor(mc.cc.hsbColors.get(mc.cc.hsbColors.size() - i - 1));
            g2.drawLine((int) point1Pattern.get(i).x, (int) point1Pattern.get(i).y, (int) point2Pattern.get(i).x, (int) point2Pattern.get(i).y);
        }

        g2.setColor(mc.cc.hsbColors.getLast());
        g2.setStroke(new BasicStroke(4));
//        g2.setColor(Color.cyan);
//        g2.drawOval(mc.scp.x - radius1, mc.scp.y - radius1, radius1 * 2, radius1 * 2);

//        g2.setColor(Color.green);
//        g2.drawOval(mc.scp.x - radius2, mc.scp.y - radius2, radius2 * 2, radius2 * 2);

//        g2.setColor(Color.yellow);
//        g2.fillOval((int) (point1.x - (double) point1Size / 2), (int) (point1.y - (double) point1Size / 2), point1Size, point1Size);
//        g2.fillOval((int) (point2.x - (double) point2Size / 2), (int) (point2.y - (double) point2Size / 2), point2Size, point2Size);
    }

    @Override
    public void update() {
        move();
        mc.cc.addNewColors();
    }

    public SolarSystem(MainClass lc) { super(lc); }
}
