package Gallery;
import MainClasses.*;


import java.awt.*;
import java.awt.geom.Point2D;
import java.util.ArrayList;

public class RisingCircles extends Art {

    int rows, cols;
    int circlesSum;
    float circlesStroke;

    double circlesHorGap, circlesVerGap;
    double risingStep;
    double circlesRadius;

    boolean increase;

    ArrayList<Point2D.Double> circlesP;
    ArrayList<Double> circlesRadiuses;
    ArrayList<Integer> circlesStrokes;

    public void init() {
        rows = 8; cols = 12;
        circlesSum = (rows - 1) * (cols - 1);
        circlesStroke = 1;

        circlesHorGap = (double) mc.screenWidth / cols;
        circlesVerGap = (double) mc.screenHeight / rows;
        risingStep = 0.4;
        circlesRadius = 0;

        increase = true;

        circlesP = new ArrayList<>();
        circlesRadiuses = new ArrayList<Double>();
        circlesStrokes = new ArrayList<>();
    }

    public void create() {
        // 1.Point
        double x = 1, y = 1;
        for (int i = 1; i <= circlesSum; i++) {
            if(x == cols) { y++; x = 1; }
            circlesP.add(new Point2D.Double(circlesHorGap * x, circlesVerGap * y));
            mc.cc.addNewColors();
            x++;
        }

        // 2.Radius
//        for (int i = 0; i < circlesSum; i++) {
//            circlesRadiuses.add(mp.rand.nextDouble(circlesRadius * 2) - circlesRadius);
//        }

        // 3.Stroke
        for (int i = 0; i < circlesSum; i++) {
            circlesStrokes.add(mc.rand.nextInt(20));
        }
    }

    private void rise() {
        mc.cc.addNewColors();
        mc.cc.colors.removeFirst();

        if(increase) {

            for (int i = 0; i < circlesSum; i++) {
                circlesP.set(i, new Point2D.Double(circlesP.get(i).x - risingStep, circlesP.get(i).y - risingStep));
            }

            circlesRadius += risingStep;

            circlesStroke += 0.01f;
            risingStep += 0.0005;
        } else {

            for (int i = 0; i < circlesSum; i++) {
                circlesP.set(i, new Point2D.Double(circlesP.get(i).x + risingStep, circlesP.get(i).y + risingStep));
            }

            circlesRadius -= risingStep;

            circlesStroke -= 0.01f;
            risingStep -= 0.005;
        }
    }

    private void checkRadius() {
        if(circlesRadius > 1600) { increase = false; }
        if(circlesRadius < 0) { increase = true; }
    }

    public void draw(Graphics2D g2) {
        for (int i = 0; i < 1; i++) { // loop to control speed
            rise();
            checkRadius();
        }

        g2.setStroke(new BasicStroke(circlesStroke));
        g2.setColor(Color.white);

        for (int i = 0; i < circlesP.size(); i++) {
//            g2.setColor(mp.cc.colors.get(mp.cc.colors.size() - i - 1));
//            g2.setStroke(new BasicStroke(circlesStroke));
            g2.drawOval((int) circlesP.get(i).x, (int) circlesP.get(i).y, (int) (circlesRadius * 2), (int) (circlesRadius * 2));
        }


    }

    @Override
    public void update() {

    }

    public RisingCircles(MainClass lc) {
        super(lc);
    }
}
