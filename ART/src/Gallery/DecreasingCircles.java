package Gallery;

import MainClasses.Art;
import MainClasses.MainClass;

import java.awt.*;
import java.awt.geom.Point2D;
import java.util.ArrayList;

public class DecreasingCircles extends Art {

    int circlesDivisions;
    int circlesAmount;
    int maxCircleStroke, circleStroke;
    double initCircleSize;
    double circlesSize;
    double circlesResizingSpeed;

    ArrayList<Point2D.Double> circlesCoords, circlesInitCoords;
    ArrayList<Double> circlesSizes, circlesInitSizes;
    ArrayList<Double> circlesResizingSpeeds;
    ArrayList<Color> circlesColors;

    @Override
    public void init() {
        mc.timer.setDelay(10);

        circlesDivisions = 6;
        circlesAmount = 1;
        maxCircleStroke = circlesDivisions;
        circleStroke = circlesDivisions;
        initCircleSize = mc.screenHeight - mc.screenHeight / 7;
        circlesSize = initCircleSize;
        circlesResizingSpeed = 200;

        circlesCoords = new ArrayList<>();
        circlesInitCoords = new ArrayList<>();
        circlesSizes = new ArrayList<>();
        circlesInitSizes = new ArrayList<>();
        circlesResizingSpeeds = new ArrayList<>();
        circlesColors = new ArrayList<>();
    }

    @Override
    public void create() {

    }

    private void createCircles() {
        Color randColor = new Color(mc.rand.nextInt(256), mc.rand.nextInt(256), mc.rand.nextInt(256), 255);
        Point2D.Double circleP = new Point2D.Double(mc.scp.x - initCircleSize / 2, mc.scp.y - initCircleSize / 2);
        for (int i = 0; i < circlesAmount; i++) {

            circlesCoords.add(new Point2D.Double(circleP.x, circleP.y));
            circlesInitCoords.add(new Point2D.Double(circleP.x, circleP.y));
            circlesSizes.add(circlesSize);
            circlesInitSizes.add(circlesSize);
            circlesResizingSpeeds.add(circlesSizes.getLast() / circlesResizingSpeed);
            circlesColors.add(randColor);

            circleP = new Point2D.Double(circleP.x + circlesSize, circleP.y);
            if(circleP.x + circlesSize > mc.scp.x + initCircleSize / 2) {
                circleP = new Point2D.Double(mc.scp.x - initCircleSize / 2, circleP.y + circlesSize);
            }
        }

        circlesSize/=2;
        circlesAmount*=4;

        if(--circlesDivisions >= 0) { createCircles(); }

    }

    private void resizeCircles() {
        for (int i = 0; i < circlesCoords.size(); i++) {
            circlesCoords.set(i, new Point2D.Double(
                    circlesCoords.get(i).x + circlesResizingSpeeds.get(i),
                    circlesCoords.get(i).y + circlesResizingSpeeds.get(i)
            ));
            circlesSizes.set(i, circlesSizes.get(i) - circlesResizingSpeeds.get(i) * 2);

            if(circlesSizes.get(i) <= 0) {
                circlesCoords.set(i, circlesInitCoords.get(i));
                circlesSizes.set(i, circlesInitSizes.get(i));
            }
        }

        circleStroke = maxCircleStroke;
    }

    @Override
    public void draw(Graphics2D g2) {
        resizeCircles();

        for (int i = 0; i < circlesCoords.size(); i++) {
            g2.setStroke(new BasicStroke(circleStroke));
            g2.setColor(circlesColors.get(i));
            g2.drawOval(
                    (int) circlesCoords.get(i).x,
                    (int) circlesCoords.get(i).y,
                    circlesSizes.get(i).intValue(),
                    circlesSizes.get(i).intValue()
            );

            if(i + 1 < circlesCoords.size() && circlesSizes.get(i) > circlesSizes.get(i + 1) && circleStroke > 1) {
                circleStroke--;
            }
        }
    }

    @Override
    public void update() {

    }

    public DecreasingCircles(MainClass lc) {
        super(lc);
        createCircles();
    }

}
