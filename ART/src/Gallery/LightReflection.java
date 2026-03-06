package Gallery;

import MainClasses.Art;
import MainClasses.MainClass;

import java.awt.*;
import java.awt.geom.Line2D;
import java.awt.geom.Point2D;
import java.util.ArrayList;

public class LightReflection extends Art {

    int circleRadius;
    int circleDiameter;

    int pointsAmount;
    int degreeAngOffset;

    int pSize;
    int pHalfSize;

    double lightSpeed;
    double radians;

    ArrayList<Point2D.Double> lightVectorsP;
    ArrayList<ArrayList<Point2D.Double>> lightVectorsPs;
    ArrayList<Integer> lightVectorsDir;

    ArrayList<Integer> randPInt1, randPInt2;
    ArrayList<Line2D.Double> lines;

    @Override
    public void init() {
        circleRadius = 400;
        circleDiameter = circleRadius * 2;

        pointsAmount = 2;
        degreeAngOffset = 360 / pointsAmount;

        pSize = 20;
        pHalfSize = pSize / 2;

        lightSpeed = 5;

        lightVectorsP = new ArrayList<>();
        lightVectorsPs = new ArrayList<>();
        lightVectorsDir = new ArrayList<>();

        randPInt1 = new ArrayList<>();
        randPInt2 = new ArrayList<>();

        lines = new ArrayList<>();
    }

    @Override
    public void create() {
        for (int i = 0; i <= 360; i += degreeAngOffset) {
            lightVectorsDir.add(i);
            lightVectorsP.add(new Point2D.Double(mc.scp.x, mc.scp.y));
            lightVectorsPs.add(new ArrayList<>());
            lightVectorsPs.getLast().add(new Point2D.Double(mc.scp.x, mc.scp.y));
            mc.cc.addNewColors();
        }

        randPInt1.add(mc.rand.nextInt(pointsAmount));
        randPInt2.add(mc.rand.nextInt(pointsAmount));
        while (randPInt1 == randPInt2) { randPInt2.add(mc.rand.nextInt(pointsAmount)); }
    }

    private void checkCollision() {
        for (int i = 0; i < pointsAmount; i++) {
            double dx = Math.abs(lightVectorsP.get(i).x - mc.scp.x) + pHalfSize / 2;
            double dy = Math.abs(lightVectorsP.get(i).y - mc.scp.y) + pHalfSize / 2;

            double dxy = Math.sqrt(dx * dx + dy * dy + pHalfSize);

            if(dxy >= circleRadius + lightSpeed * 2) {
                lightVectorsP.set(i, new Point2D.Double(mc.scp.x, mc.scp.y));
            } else if(dxy >= circleRadius) {
                 lightVectorsDir.set(i,
                         reflectDirection(lightVectorsDir.get(i), (int) Math.toDegrees(Math.atan2(lightVectorsP.get(i).y, lightVectorsP.get(i).x)))
                 );
            }
        }
    }

    private int reflectDirection(int movingDirDegree, int centerPDegree) {
        int outputDegreeAng = movingDirDegree + mc.rand.nextInt(90) + 135;
        return outputDegreeAng;
    }

    @Override
    public void update() {
        for (int i = 0; i < pointsAmount; i++) {
            radians = Math.toRadians(lightVectorsDir.get(i));
            Point2D.Double newP = new Point2D.Double(
                    Math.cos(radians) * lightSpeed + lightVectorsP.get(i).x,
                    Math.sin(radians) * lightSpeed + lightVectorsP.get(i).y
            );
            lightVectorsP.set(i, newP);
//            lightVectorsPs.get(i).add(newP);
        }
        lines.add(new Line2D.Double(lightVectorsP.get(randPInt1.getLast()), lightVectorsP.get(randPInt2.getLast())));

        mc.cc.addNewColors();
        checkCollision();
        freeUpLists();
    }

    @Override
    public void draw(Graphics2D g2) {
        g2.setColor(Color.cyan);
        g2.setStroke(new BasicStroke(1));
//        g2.drawOval(lc.scp.x - circleRadius, lc.scp.y - circleRadius, circleDiameter, circleDiameter);

//        for (int i = 0; i < randPInt1.size(); i++) {
//            g2.drawLine(
//                    (int) lightVectorsP.get(randPInt1.get(i)).x,
//                    (int) lightVectorsP.get(randPInt1.get(i)).y,
//                    (int) lightVectorsP.get(randPInt2.get(i)).x,
//                    (int) lightVectorsP.get(randPInt2.get(i)).y
//            );
//        }

        g2.setColor(Color.blue);
//        for (int i = 0; i < lightVectorsPs.size(); i++) {
//            for (int j = 1; j < lightVectorsPs.get(i).size(); j++) {
//                updateColors();
//                g2.setColor(lc.cc.colors.get((j - 1) * (i + 1)));
//                g2.drawLine(
//                        (int) lightVectorsPs.get(i).get(j - 1).x,
//                        (int) lightVectorsPs.get(i).get(j - 1).y,
//                        (int) lightVectorsPs.get(i).get(j).x,
//                        (int) lightVectorsPs.get(i).get(j).y
//                );
//            }
//        }

//        for (int i = 0; i < lines.size(); i++) {
//            g2.setColor(lc.cc.colors.get(lc.cc.colors.size() - i - 1));
//            g2.draw(lines.get(i));
//        }

        g2.setColor(Color.white);
        g2.setFont(new Font("Arial Black", Font.PLAIN, 15));
        g2.drawString(String.valueOf(pointsAmount), 5, 15);
        g2.drawString(String.valueOf(lightVectorsPs.getFirst().size()), 5, 35);
        
        for (int i = 0; i < 1; i++) {
            g2.setColor(mc.cc.colors.get(mc.cc.colors.size() - i - 1));
            g2.drawLine(
                    (int) (lightVectorsP.get(i).x),
                    (int) (lightVectorsP.get(i).y),
                    mc.scp.x,
                    mc.scp.y
            );
            g2.fillOval((int) lightVectorsP.get(i).x - pHalfSize, (int) lightVectorsP.get(i).y - pHalfSize, pSize, pSize);
        }


    }

    private void freeUpLists() {
        if(lightVectorsPs.getFirst().size() > 50) {
            for (int i = 0; i < pointsAmount; i++) {
                lightVectorsPs.get(i).removeFirst();
            }
        }
    }

    public LightReflection(MainClass lc) {
        super(lc);
    }
}
