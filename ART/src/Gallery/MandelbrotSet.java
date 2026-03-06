package Gallery;

import MainClasses.Art;
import MainClasses.MainClass;

import java.awt.*;
import java.awt.geom.Point2D;
import java.util.ArrayList;

public class MandelbrotSet extends Art {

    Point2D.Double z, c;
    int scaling;
    double step;
    double pd, pr;

    Color clr;

    ArrayList<Point> stablePoints;
    ArrayList<Point> unstablePoints;

    @Override
    public void init() {
        z = new Point2D.Double(0, 0);
        c = new Point2D.Double(-2.2, -1.2);

        scaling = 350;
        step = 0.005;
        pd = 1;
        pr = pd / 2;

        mc.cc.addNewColors();
        clr = mc.cc.randBrightColors.getLast();

        stablePoints = new ArrayList<>();
        unstablePoints = new ArrayList<>();
    }

    private void pointIsStable() {
        z = new Point2D.Double(0, 0);
        for (int i = 0; i <= 20; i++) {
            double zx = Math.pow(z.x, 2) - Math.pow(z.y, 2) + c.x;
            double zy = z.x * z.y * 2 + c.y;

            z = new Point2D.Double(zx, zy);

            if (Math.sqrt(Math.pow(z.x, 2) + Math.pow(z.y, 2)) > 1000) {

            }

            if (Math.sqrt(Math.pow(z.x, 2) + Math.pow(z.y, 2)) > 1000) {
                unstablePoints.add(new Point((int) (c.x * scaling + mc.scp.x + 300), (int) (c.y * scaling + mc.scp.y)));
            } else {
                stablePoints.add(new Point((int) (c.x * scaling + mc.scp.x + 300), (int) (c.y * scaling + mc.scp.y)));
            }
            mc.cc.addNewColors();

            c = new Point2D.Double(c.x += step, c.y);
            if (c.x > 0.8) {
                c = new Point2D.Double(c.x = -2.2, c.y += step);
            }
        }
    }


    @Override
    public void create() {

    }

    @Override
    public void draw(Graphics2D g2) {
        while (c.y <= 1.2) {
            pointIsStable();
        }
//        while(mc.cc.brightColors.size() < unstablePoints.size()) { mc.cc.addNewColor(); }

        g2.setColor(clr);
        for (int i = 0; i < unstablePoints.size(); i++) {
//            g2.setColor(mc.cc.brightColors.get(i));
            g2.fillOval(
                    unstablePoints.get(i).x,
                    unstablePoints.get(i).y,
                    (int) pd, (int) pd * 2
            );
        }

        g2.setColor(Color.black);
        for (int i = 0; i < stablePoints.size(); i++) {
//            g2.setColor(lc.cc.randGreyColors.get(i));
            g2.fillOval(
                    stablePoints.get(i).x,
                    stablePoints.get(i).y,
                    (int) pd, (int) pd * 2
            );
        }
    }

    @Override
    public void update() {

    }

    public MandelbrotSet(MainClass lc) {
        super(lc);
    }
}