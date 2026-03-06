package Gallery;

import MainClasses.Art;
import MainClasses.MainClass;

import java.awt.*;
import java.awt.geom.Line2D;
import java.awt.geom.Point2D;
import java.util.ArrayList;

public class CircularLines extends Art {
    double angleDeg;
    double degreeGap;
    double linesLength;
    double linesGap;

    boolean invokeOnce;

    Point centralRandP;
    ArrayList<Line2D> lines;
    ArrayList<Double> linesStroke;

    @Override
    public void init() {
        angleDeg = 0;
        degreeGap = 2.4;
        linesLength = 40;
        linesGap = linesLength / 2;

        int randX = mc.rand.nextInt(mc.screenWidth);
        int randY = mc.rand.nextInt(mc.screenHeight);
        centralRandP = new Point(randX, randY);
//        centralRandP = mp.screenCenterP;

        invokeOnce = true;

        lines = new ArrayList<>();
        linesStroke = new ArrayList<>();
    }

    @Override
    public void create() {
        lines.add(new Line2D.Double(centralRandP.x, centralRandP.y, centralRandP.x + 1, centralRandP.y + 1));
        linesStroke.add(1.0);

        for (int j = 0; j < 30; j++) {

            double X2 = j == 0 ? lines.getFirst().getX2() : lines.getLast().getX2();
            double Y2 = j == 0 ? lines.getFirst().getY2() : lines.getLast().getY2();

            double sideA = (centralRandP.x > X2) ? centralRandP.x - X2 : X2 - centralRandP.x;
            double sideB = (centralRandP.y > Y2) ? centralRandP.y - Y2 : Y2 - centralRandP.y;
            double radiusGap = Math.sqrt(sideA * sideA + sideB * sideB);

            for (int i = 0; i < 360 / degreeGap; i++) {

                double radians = Math.toRadians(angleDeg);

                Point2D.Double point1 = new Point2D.Double(Math.cos(radians) * (linesGap + radiusGap) + centralRandP.x, Math.sin(radians) * (linesGap + radiusGap) + centralRandP.y);
                Point2D.Double point2 = new Point2D.Double(Math.cos(radians) * (linesGap + radiusGap + linesLength) + centralRandP.x, Math.sin(radians) * (linesGap + radiusGap + linesLength) + centralRandP.y);

                lines.add(new Line2D.Double(point1, point2));
                linesStroke.add((double) (j / 2));
                angleDeg += degreeGap;
                mc.cc.addNewColors();
            }
        }
    }

    @Override
    public void draw(Graphics2D g2) {
        if(invokeOnce) { create(); invokeOnce = !invokeOnce; }
        for (int i = 0; i < 0; i++) {
            update();
        }

        g2.setColor(Color.white);
        for (int i = 0; i < lines.size(); i++) {
            g2.setColor(mc.cc.greyColors.get(mc.cc.greyColors.size() - i - 1));
            g2.setStroke(new BasicStroke(linesStroke.get(i).intValue()));
            g2.draw(lines.get(i));
        }

        g2.setFont(new Font("Arial Black", Font.PLAIN, 10));
        g2.setColor(Color.white);
    }

    @Override
    public void update() {
        mc.cc.addNewColors();
    }

    public CircularLines(MainClass lc) {
        super(lc);
    }
}
