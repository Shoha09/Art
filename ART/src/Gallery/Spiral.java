package Gallery;
import MainClasses.*;


import java.awt.*;
import java.util.ArrayList;

public class Spiral extends Art {

    // settings
    double radius, radiusStep;
    double degree, degreeStep;

    int x, y;

    ArrayList<Point> points;

    public void init() {
        radius = 1; radiusStep = 0.5;
        degree = 0; degreeStep = 0.5;
        x = mc.scp.x; y = mc.scp.y;

        points = new ArrayList<>();
    }

    public void create() {
        points.add(new Point(x, y));
    }

    public Spiral(MainClass lc) {
        super(lc);
    }

    public void draw(Graphics2D g2) {
        // LOGIC
        for (int i = 0; i < 8; i++) { // loop to control speed
//            reset();
            logic();
        }

        //------------------------------------------------------------------------------------------

        // DRAW
        g2.setStroke(new BasicStroke(3));
        for(int i = 1; i < points.size(); i++) {
//            g2.setColor(mp.colors.get(mp.colors.size() - i - 1));
            g2.setColor(mc.cc.colors.get(i));

            // spiral
//            g2.drawLine(points.get(i).x, points.get(i).y, points.get(i - 1).x, points.get(i - 1).y);
            // sun
//            g2.drawLine(points.get(i).x, points.get(i).y, mp.screenCenterP.x, mp.screenCenterP.y);
            // something else
//            g2.drawLine(points.get(i).x, points.get(i).y, points.getLast().x, points.getLast().y);

            if (i % 2 == 0) {
                g2.drawLine(points.get(i).x, points.get(i).y, points.getLast().x, points.getLast().y);
            } else {
                g2.drawLine(points.get(i).x, points.get(i).y, mc.scp.x, mc.scp.y);
            }
        }

        g2.drawString(String.valueOf(radiusStep), 30, 30);
        g2.drawString(String.valueOf(radius), 30, 50);
    }

    @Override
    public void update() {

    }

    private void reset() {
        if(radius > 800) {
            degree = 0; radius = 0;
            degreeStep += mc.rand.nextDouble(5);
            radiusStep += mc.rand.nextDouble(5);

            points.clear(); mc.cc.colors.clear();
        }
    }

    private void logic() {
        mc.cc.addNewColors();

        double radians = Math.toRadians(degree);
        x = (int) (radius * Math.cos(radians)) + mc.scp.x;
        y = (int) (radius * Math.sin(radians)) + mc.scp.y;
        points.add(new Point(x, y));

        degree += degreeStep;
        radius += radiusStep;

        radiusStep += mc.rand.nextBoolean() ? 1 : -1;
        radiusStep += radiusStep > 5 ? -1 : 0;
        radiusStep += radiusStep < -5 ? 1 : 0;

        if(radius > mc.screenHeight / 2) { radiusStep = -1; }
        if(radius < -(mc.screenHeight / 2)) { radiusStep = 1; }
    }
}
