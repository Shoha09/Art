package Gallery;
import MainClasses.*;

import java.awt.*;
import java.awt.geom.Line2D;
import java.awt.geom.Point2D;
import java.util.ArrayList;

public class DragonCurve extends Art {

    int iterations;
    ArrayList<Line2D.Double> dragonCurveLines;

    public void init() {
        iterations = 21;
        dragonCurveLines = new ArrayList<>();
    }

    public void create() {
//        Point initP = new Point(mc.scp.x + 390, mc.scp.y + 250); // for length 2
        Point initP = new Point(mc.scp.x - 400, mc.scp.y - 250); // for length 1
//        Point initP = new Point(mc.scp.x, mc.screenHeight); // for length 1 && radAng2 + 180
        dragonCurveLines.add(new Line2D.Double(
                initP.x, initP.y, initP.x, initP.y + 1
        ));
    }

    private void iterate(ArrayList<Line2D.Double> lines) {
        Point2D.Double initPoint = new Point2D.Double(lines.getLast().x1, lines.getLast().y1);

        for (int i = lines.size() - 1; i >= 0; i--) {
            double dx1 = lines.get(i).x1 - initPoint.x;
            double dy1 = lines.get(i).y1 - initPoint.y;
            double magnitude1 = Math.sqrt(Math.pow(dx1, 2) + Math.pow(dy1, 2));
            double radiansAngle1 = Math.toRadians(Math.toDegrees(Math.atan2(dy1, dx1)) + 90);
            Point2D.Double p1 = new Point2D.Double(
                    Math.cos(radiansAngle1) * magnitude1 + initPoint.x,
                    Math.sin(radiansAngle1) * magnitude1 + initPoint.y
            );

            double dx2 = lines.get(i).x2 - initPoint.x;
            double dy2 = lines.get(i).y2 - initPoint.y;
            double magnitude2 = Math.sqrt(Math.pow(dx2, 2) + Math.pow(dy2, 2));
            double radiansAngle2 = Math.toRadians(Math.toDegrees(Math.atan2(dy2, dx2)) + 135);
            Point2D.Double p2 = new Point2D.Double(
                    Math.cos(radiansAngle2) * magnitude2 + initPoint.x,
                    Math.sin(radiansAngle2) * magnitude2 + initPoint.y
            );

            dragonCurveLines.add(new Line2D.Double(p2, p1));
            mc.cc.addNewColors();
        }
    }

    public void draw(Graphics2D g2) {
        // draw
        g2.setStroke(new BasicStroke(1));
//        g2.setColor(Color.yellow);
//        g2.setColor(mc.cc.violet);
        int colorValue = 0;
        for (int i = 0; i < dragonCurveLines.size(); i++) {
            g2.setColor(mc.cc.getRainbowColor(colorValue));
            g2.draw(dragonCurveLines.get(i));
            if(colorValue == 255) { colorValue = 0; }
            else { colorValue++; }
        }
    }

    @Override
    public void update() {
        if (iterations-- > 0) {
            iterate(new ArrayList<>(dragonCurveLines));
        }
    }

    public DragonCurve(MainClass lc) {
        super(lc);
    }
}
