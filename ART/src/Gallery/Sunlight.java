package Gallery;
import MainClasses.*;

import java.awt.*;
import java.awt.geom.Point2D;
import java.util.ArrayList;

public class Sunlight extends Art {

    int callTimes;

    double degree;
    double radiusStep;
    Point2D.Double startP;

    ArrayList<Point2D.Double> endPoints;
    ArrayList<Double> degrees;
    ArrayList<Double> radiuses;

    public void init() {
        callTimes = 12;

        degree = 0;
        radiusStep = 5;
        startP = new Point2D.Double(mc.scp.x, mc.scp.y);

        endPoints = new ArrayList<>();
        degrees = new ArrayList<>();
        radiuses = new ArrayList<>();
    }

    public void create() {


    }

    private void addLine() {
        // radius
        degrees.add(degree);
        radiuses.add(1000.0);
//        radiuses.add(mp.rand.nextDouble(500));

        // end point
        double radian = Math.toRadians(degree);
        endPoints.add(new Point2D.Double(Math.cos(radian) * radiuses.getLast() + mc.scp.x, Math.sin(radian) * radiuses.getLast() + mc.scp.y));
        degree += 0.025;
    }
    private void logic() {
        // adding new line
        for(int i = 0; i < callTimes; i++) { if(degree < 360) { addLine(); } }

        // adding random number between -1, 0 and 1 to each radius
//        for (int i = 0; i < radiuses.size(); i++) {
//            int randStep = (int) (mp.rand.nextInt((int) (radiusStep * 2)) - radiusStep);
//            radiuses.set(i, radiuses.get(i) + randStep);
//            endPoints.set(i, new Point2D.Double(Math.cos(Math.toRadians(degrees.get(i))) * radiuses.get(i) + startP.x, Math.sin(Math.toRadians(degrees.get(i))) * radiuses.get(i) + startP.y));
//        }

        // add new color
        for (int i = 0; i < callTimes; i++) {
            mc.cc.addNewColors();

            if(degree >= 360) { mc.cc.colors.removeFirst(); }
        }
    }

    public void draw(Graphics2D g2) {
        logic();

        for (int i = 0; i < endPoints.size(); i++) {
            g2.setColor(mc.cc.colors.get(mc.cc.colors.size() - i - 1));
            g2.drawLine(mc.scp.x, mc.scp.y, (int) endPoints.get(i).x, (int) endPoints.get(i).y);
        }
    }

    @Override
    public void update() {

    }

    public Sunlight(MainClass lc) {
        super(lc);
    }
}
