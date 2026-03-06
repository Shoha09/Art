package Gallery;

import MainClasses.Art;
import MainClasses.MainClass;

import java.awt.*;
import java.awt.geom.Line2D;
import java.awt.geom.Point2D;
import java.util.ArrayList;

public class IncreasingRandShapes extends Art {

    double angleDeg1;
    double angleDeg2;
    double angleDegStep1;
    double angleDegStep2;
    double radius1, radius2;
    Point2D.Double p1;
    Point2D.Double p2;

    int pointsSize;

    ArrayList<Line2D> lines;
    ArrayList<Double> linesStroke;
    ArrayList<Boolean> radiansBoolean;
    ArrayList<Double> radians;

    @Override
    public void init() {
        mc.timer.setDelay(1);

        angleDeg1 = 0;
        angleDeg2 = 90;
        angleDegStep1 = 0.2;
        angleDegStep2 = angleDegStep1 * 2;
        radius1 = 200;
        radius2 = 400;

        pointsSize = 15;

        lines = new ArrayList<>();
        linesStroke = new ArrayList<>();
        radians = new ArrayList<>();
        radiansBoolean = new ArrayList<>();

        newShape();
    }

    @Override
    public void create() {}

    private void addNewLine() {
        double radians1 = Math.toRadians(angleDeg1);
        double radians2 = Math.toRadians(angleDeg2);

        for (int i = 0; i < radians.size(); i++) {
            radians.set(i, radiansBoolean.get(i) ? radians1 : radians2);
        }

        p1 = new Point2D.Double(
                Math.sin(radians.get(0)) * radians.get(1) + mc.scp.x,
                Math.cos(radians.get(2)) * radians.get(3) + mc.scp.y
        );
        p2 = new Point2D.Double(
                Math.sin(radians.get(4)) * radians.get(5) + mc.scp.x,
                Math.cos(radians.get(6)) * radians.get(7) + mc.scp.y
        );
        lines.add(new Line2D.Double(p1, p2));
    }

    private void newShape() {
        angleDeg1 = 0;
        angleDeg2 = 90;

        lines.clear();
        radiansBoolean.clear(); radians.clear();
        for (int i = 0; i < 8; i++) {
            radiansBoolean.add(mc.rand.nextBoolean());
            radians.add(0.0);
        }
    }

    @Override
    public void update() {
        angleDeg1 += angleDegStep1;
        angleDeg2 += angleDegStep2;

        mc.cc.addNewColors();
        addNewLine();

        if(lines.size() > 15000) { newShape(); }
    }

    @Override
    public void draw(Graphics2D g2) {
        for (int i = 0; i < 16; i++) { update(); }

//        g2.setColor(mp.cc.colors.getLast());
//        g2.setStroke(new BasicStroke(2));
//        g2.drawOval((int) (mp.screenCenterP.getX() - radius1), (int) (mp.screenCenterP.getY() - radius1), (int) (radius1 * 2), (int) (radius1 * 2));
//        g2.drawOval((int) (mp.screenCenterP.getX() - radius2), (int) (mp.screenCenterP.getY() - radius2), (int) (radius2 * 2), (int) (radius2 * 2));
//
//        g2.setColor(mp.cc.colors.get(mp.cc.colors.size() / 2));
//        g2.drawRect((int) p1.x, (int) p1.y, pointsSize, pointsSize);
//        g2.drawRect((int) p2.x, (int) p2.y, pointsSize, pointsSize);

        for (int i = 0; i < lines.size(); i++) {
            g2.setColor(mc.cc.greyColors.get(mc.cc.greyColors.size() - i - 1));
//            g2.setColor(mc.cc.greyColors.get(i));
            g2.setStroke(new BasicStroke(1));
            g2.draw(lines.get(i));
        }

        g2.setFont(new Font("Arial Black", Font.PLAIN, 15));
        g2.setColor(Color.white);
        g2.drawString("lines size: " + lines.size(), 20, 30);
    }

    public IncreasingRandShapes(MainClass lc) { super(lc); }
}
