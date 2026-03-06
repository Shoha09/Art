package Gallery;
import MainClasses.*;

import java.awt.*;
import java.awt.geom.Line2D;
import java.awt.geom.Point2D;
import java.util.ArrayList;

public class FractalTree extends Art {

    int initLength, constInitLength;
    int iterations;
    double upLeftAngDeg, upRightAngDeg;
    double lowLeftAngDeg, lowRightAngDeg;
    double uladrStep, uradrStep;
    double lladrStep, lradrStep;

    ArrayList<Line2D.Double> upperFractalTree;
    ArrayList<Line2D.Double> lowerFractalTree;
    ArrayList<Line2D.Double> upperLastBranches;
    ArrayList<Line2D.Double> lowerLastBranches;
    ArrayList<Color> fractalTreeColor;

    public void init() {
        constInitLength = 300;
        initLength = constInitLength;
        iterations = 14;

        upLeftAngDeg = 0;
        upRightAngDeg = 0;
        lowLeftAngDeg = 0;
        lowRightAngDeg = 0;
        uladrStep = 70;
        uradrStep = 70;
        lladrStep = mc.rand.nextDouble(1);
        lradrStep = mc.rand.nextDouble(1);

        upperFractalTree = new ArrayList<>();
        lowerFractalTree = new ArrayList<>();
        fractalTreeColor = new ArrayList<>();

        mc.timer.setDelay(1);
    }

    public void create() {
        upperFractalTree.add(new Line2D.Double(mc.scp.x, mc.screenHeight, mc.scp.x, mc.screenHeight - initLength));
//        lowerFractalTree.add(new Line2D.Double(mc.scp.x, mc.scp.y, mc.scp.x + initLength, mc.scp.y));
//        upperFractalTree.add(new Line2D.Double(mc.scp.x, mc.scp.y, mc.scp.x - initLength, mc.scp.y));
//        lowerFractalTree.add(new Line2D.Double(mc.scp.x, mc.scp.y, mc.scp.x + initLength, mc.scp.y));

        mc.cc.hsbHoeStep = 0.1f;
        mc.cc.addNewColors();
        fractalTreeColor.add(mc.cc.hsbColors.getLast());

        upperLastBranches = new ArrayList<>(upperFractalTree);
        lowerLastBranches = new ArrayList<>(lowerFractalTree);
        int colorIterator = 2;

        for (int i = 0; i < iterations; i++) {
            mc.cc.addNewColors();
            for (int j = 0; j < colorIterator; j++) {
                fractalTreeColor.add(mc.cc.hsbColors.getLast());
            }
            colorIterator *= 2;
        }

//        iterate();
    }

    private void iterate() {
        while (upperFractalTree.size() > 1) {
            upperFractalTree.remove(1);
//            lowerFractalTree.remove(1);
        }
        upperLastBranches = new ArrayList<>(upperFractalTree);
//        lowerLastBranches = new ArrayList<>(lowerFractalTree);

        initLength = constInitLength;

        upLeftAngDeg = 0;
        upRightAngDeg = 0;
        upLeftAngDeg += uladrStep;
        upRightAngDeg += uradrStep;

        for (int j = 0; j < iterations; j++) {
            initLength = initLength - initLength / 3;

            ArrayList<Line2D.Double> newUpLastBranches = new ArrayList<>();
            ArrayList<Line2D.Double> newLowLastBranches = new ArrayList<>();

            for (int i = 0; i < upperLastBranches.size(); i++) {

                double dx = upperLastBranches.get(i).x2 - upperLastBranches.get(i).x1;
                double dy = upperLastBranches.get(i).y2 - upperLastBranches.get(i).y1;
                double dxy = Math.sqrt(Math.pow(dx, 2) + Math.pow(dy, 2));
                double degrees = Math.toDegrees(Math.atan2(dy, dx));
                int angleDegrees1 = (int) (degrees + upLeftAngDeg);
                double angleRadians1 = Math.toRadians(angleDegrees1);
                Point2D.Double p1 = new Point2D.Double(Math.cos(angleRadians1) * initLength + upperLastBranches.get(i).x2, Math.sin(angleRadians1) * initLength + upperLastBranches.get(i).y2);
                int angleDegrees2 = (int) (degrees - upRightAngDeg);
                double angleRadians2 = Math.toRadians(angleDegrees2);
                Point2D.Double p2 = new Point2D.Double(Math.cos(angleRadians2) * initLength + upperLastBranches.get(i).x2, Math.sin(angleRadians2) * initLength + upperLastBranches.get(i).y2);
                newUpLastBranches.add(new Line2D.Double(upperLastBranches.get(i).x2, upperLastBranches.get(i).y2, p1.getX(), p1.getY()));
                newUpLastBranches.add(new Line2D.Double(upperLastBranches.get(i).x2, upperLastBranches.get(i).y2, p2.getX(), p2.getY()));

                upLeftAngDeg += uladrStep;
                upRightAngDeg += uradrStep;

//                dx = lowerLastBranches.get(i).x2 - lowerLastBranches.get(i).x1;
//                dy = lowerLastBranches.get(i).y2 - lowerLastBranches.get(i).y1;
//                dxy = Math.sqrt(Math.pow(dx, 2) + Math.pow(dy, 2));
//                degrees = Math.toDegrees(Math.atan2(dy, dx));
//                angleDegrees1 = (int) (degrees + lowLeftAngDeg);
//                angleRadians1 = Math.toRadians(angleDegrees1);
//                p1 = new Point2D.Double(
//                        Math.cos(angleRadians1) * initLength + lowerLastBranches.get(i).x2,
//                        Math.sin(angleRadians1) * initLength + lowerLastBranches.get(i).y2
//                );
//                angleDegrees2 = (int) (degrees - lowRightAngDeg);
//                angleRadians2 = Math.toRadians(angleDegrees2);
//                p2 = new Point2D.Double(
//                        Math.cos(angleRadians2) * initLength + lowerLastBranches.get(i).x2,
//                        Math.sin(angleRadians2) * initLength + lowerLastBranches.get(i).y2
//                );
//                newLowLastBranches.add(new Line2D.Double(lowerLastBranches.get(i).x2, lowerLastBranches.get(i).y2, p1.getX(), p1.getY()));
//                newLowLastBranches.add(new Line2D.Double(lowerLastBranches.get(i).x2, lowerLastBranches.get(i).y2, p2.getX(), p2.getY()));

                fractalTreeColor.add(mc.cc.hsbColors.getLast());
                fractalTreeColor.add(mc.cc.hsbColors.getLast());
            }

            uladrStep += 0.001;
            uradrStep += 0.001;

            upperLastBranches.clear();
            upperLastBranches.addAll(newUpLastBranches);
            upperFractalTree.addAll(newUpLastBranches);

//            lowerLastBranches.clear();
//            lowerLastBranches.addAll(newLowLastBranches);
//            lowerFractalTree.addAll(newLowLastBranches);
        }

//        ladrStep = mc.rand.nextDouble(3) - 1.5;
//        radrStep = mc.rand.nextDouble(3) - 1.5;
//        lowLeftAngDeg += lladrStep;
//        lowRightAngDeg += lradrStep;
    }

    public void draw(Graphics2D g2) {
        g2.setStroke(new BasicStroke(1));
        g2.setColor(Color.YELLOW);
        for (int i = 0; i < upperFractalTree.size(); i++) {
            g2.setColor(fractalTreeColor.get(i));
            g2.drawLine((int) upperFractalTree.get(i).x1, (int) upperFractalTree.get(i).y1, (int) upperFractalTree.get(i).x2, (int) upperFractalTree.get(i).y2);
//            g2.drawLine((int) lowerFractalTree.get(i).x1, (int) lowerFractalTree.get(i).y1, (int) lowerFractalTree.get(i).x2, (int) lowerFractalTree.get(i).y2);
        }


        g2.drawString("up left angle degree: " + upLeftAngDeg, 20, 10);
        g2.drawString("up right angle degree: " + upRightAngDeg, 20, 30);
        g2.drawString("low left angle degree: " + lowLeftAngDeg, 20, 50);
        g2.drawString("low right angle degree: " + lowRightAngDeg, 20, 70);
    }

    int counter = 1;
    @Override
    public void update() {
        if(counter == 1) iterate();
//        counter--;
    }

    public FractalTree(MainClass mc) {
        super(mc);
    }
}