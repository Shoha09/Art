package Gallery;

import MainClasses.Art;
import MainClasses.MainClass;

import java.awt.*;
import java.awt.geom.Line2D;
import java.awt.geom.Point2D;
import java.util.ArrayList;

public class KochSnowflake extends Art {

    int iterations;
    int initSize;
    int polygonSides;
    int counter;
    double comDegTurn;
    double comDegTurnStep;
    double magnitudeDivider;
    double deltaDivider;

    ArrayList<Line2D.Double> outerKochsfList;
    ArrayList<Line2D.Double> innerKochsfList;
    ArrayList<Color> kochsfColor;

    public KochSnowflake(MainClass lc) { super(lc); }

    @Override
    public void create() {
        // EQUILATERAL TRIANGLE
//        outerKochsfList.add(new Line2D.Double(
//                Math.cos(Math.toRadians(-90)) * initSize + mc.scp.x,
//                Math.sin(Math.toRadians(-90)) * initSize + mc.scp.y,
//        ));
//        outerKochsfList.add(new Line2D.Double(Math.cos(Math.toRadians(30)) * initSize + mc.scp.x, Math.sin(Math.toRadians(30)) * initSize + mc.scp.y));
//        outerKochsfList.add(new Line2D.Double(Math.cos(Math.toRadians(150)) * initSize + mc.scp.x, Math.sin(Math.toRadians(150)) * initSize + mc.scp.y));
//        innerKochsfList.addAll(outerKochsfList);

        // SQUARE
//        initSize = 350;
//        outerKochsfList.add(new Point2D.Double(Math.cos(Math.toRadians(-45)) * initSize + mc.scp.x, Math.sin(Math.toRadians(-45)) * initSize + mc.scp.y));
//        outerKochsfList.add(new Point2D.Double(Math.cos(Math.toRadians(45)) * initSize + mc.scp.x, Math.sin(Math.toRadians(45)) * initSize + mc.scp.y));
//        outerKochsfList.add(new Point2D.Double(Math.cos(Math.toRadians(135)) * initSize + mc.scp.x, Math.sin(Math.toRadians(135)) * initSize + mc.scp.y));
//        outerKochsfList.add(new Point2D.Double(Math.cos(Math.toRadians(225)) * initSize + mc.scp.x, Math.sin(Math.toRadians(225)) * initSize + mc.scp.y));
//        innerKochsfList.addAll(outerKochsfList);

        // DAVID'S STAR
//        outerKochsfList.add(new Point2D.Double(Math.cos(Math.toRadians(-90)) * initSize + mc.scp.x, Math.sin(Math.toRadians(-90)) * initSize + mc.scp.y));
//        outerKochsfList.add(new Point2D.Double(Math.cos(Math.toRadians(30)) * initSize + mc.scp.x, Math.sin(Math.toRadians(30)) * initSize + mc.scp.y));
//        outerKochsfList.add(new Point2D.Double(Math.cos(Math.toRadians(150)) * initSize + mc.scp.x, Math.sin(Math.toRadians(150)) * initSize + mc.scp.y));
//        innerKochsfList.add(new Point2D.Double(Math.cos(Math.toRadians(90)) * initSize + mc.scp.x, Math.sin(Math.toRadians(-90)) * initSize + mc.scp.y));
//        innerKochsfList.add(new Point2D.Double(Math.cos(Math.toRadians(210)) * initSize + mc.scp.x, Math.sin(Math.toRadians(30)) * initSize + mc.scp.y));
//        innerKochsfList.add(new Point2D.Double(Math.cos(Math.toRadians(330)) * initSize + mc.scp.x, Math.sin(Math.toRadians(150)) * initSize + mc.scp.y));
    }

    private void createPolygon() {
        int degAngTurnStep = 360 / polygonSides;
        int degAngTurn = 30;
        for (int i = 0; i < polygonSides; i++) {
            outerKochsfList.add(new Line2D.Double(
                    Math.cos(Math.toRadians(degAngTurn)) * initSize + mc.scp.x,
                    Math.sin(Math.toRadians(degAngTurn)) * initSize + mc.scp.y,
                    Math.cos(Math.toRadians(degAngTurn + degAngTurnStep)) * initSize + mc.scp.x,
                    Math.sin(Math.toRadians(degAngTurn + degAngTurnStep)) * initSize + mc.scp.y
            ));
            degAngTurn += degAngTurnStep;
        }
        innerKochsfList.addAll(outerKochsfList);
    }

    @Override
    public void draw(Graphics2D g2) {
        mc.cc.changeColor();
        for (int i = 0; i < outerKochsfList.size(); i++) {
            g2.setColor(mc.cc.hsbColor);
            g2.drawLine((int) innerKochsfList.get(i).x1, (int) innerKochsfList.get(i).y1, (int) innerKochsfList.get(i).x2, (int) innerKochsfList.get(i).y2);
//            g2.fillOval((int) (outerKochsfList.get(i).x1), (int) (outerKochsfList.get(i).y1), 1, 1);
            g2.setColor(mc.cc.hsbColor2);
            g2.drawLine((int) outerKochsfList.get(i).x1, (int) outerKochsfList.get(i).y1, (int) outerKochsfList.get(i).x2, (int) outerKochsfList.get(i).y2);
//            g2.fillOval((int) (innerKochsfList.get(i).x1), (int) (innerKochsfList.get(i).y1), 1, 1);
        }
        g2.setColor(Color.getHSBColor(1 - mc.cc.hsbHoeValue, 1, 1));
        g2.drawString("deltaDivider: " + deltaDivider, 20, 20);
        g2.drawString("magnitudeDivider: " + magnitudeDivider, 20, 40);
        g2.drawString("commonDegreeAngleTurn: " + comDegTurn, 20, 60);
        g2.drawString("iterations: " + iterations, 20, 80);
        g2.drawString("hsb hoe value: " + mc.cc.hsbHoeValue, 20, 100);
        g2.drawString("liens amount: " + outerKochsfList.size(), 20, 120);
    }

    @Override
    public void init() {
        iterations = 6;
        initSize = 350;
        polygonSides = 3;
        comDegTurn = 90;
        comDegTurnStep = 0.5;
        magnitudeDivider = 3;
        deltaDivider = 3;
        mc.cc.hsbHoeStep = 0.001f;
        counter = 0;

        outerKochsfList = new ArrayList<>();
        innerKochsfList = new ArrayList<>();
        kochsfColor = new ArrayList<>();

        createPolygon();
    }

    private void iterate() {
        outerKochsfList.clear();
        innerKochsfList.clear();
        createPolygon();
//        nSideShape++;


        if(comDegTurn >= 0) { comDegTurn += comDegTurnStep; }
        else if(comDegTurn < 0) { comDegTurn -= comDegTurnStep; }
//        deltaDivider += 0.01;
//        magnitudeDivider += 0.01;

        for (int i = 0; i < iterations; i++) {
            comDegTurn = Math.abs(comDegTurn);
            if(++counter == 2) {
                comDegTurn *= -1;
                counter = 0;
            }
            ArrayList<Line2D.Double> outerUpdatedKochsfList = new ArrayList<>();
            ArrayList<Line2D.Double> innerUpdatedKochsfList = new ArrayList<>();
            for (int j = 0; j < outerKochsfList.size(); j++) {
                // OUTER
                Point2D.Double delta = new Point2D.Double(outerKochsfList.get(j).x1 - outerKochsfList.get(j).x2, outerKochsfList.get(j).y1 - outerKochsfList.get(j).y2);
                Point2D.Double midP = new Point2D.Double(outerKochsfList.get(j).x1 - delta.x / 2, outerKochsfList.get(j).y1 - delta.y / 2);
                double magnitude = Math.sqrt(Math.pow(delta.x, 2) + Math.pow(delta.y, 2)) / magnitudeDivider;
                double radiansAng = Math.toRadians(Math.toDegrees(Math.atan2(delta.y, delta.x)) + comDegTurn);
                delta = new Point2D.Double(delta.x / deltaDivider, delta.y / deltaDivider);
                Point2D.Double offsetP = new Point2D.Double(
                        Math.cos(radiansAng) * (Math.sqrt(3) / 2 * delta.x) + midP.x,
                        Math.sin(radiansAng) * (Math.sqrt(3) / 2 * delta.y) + midP.y
                );

                outerUpdatedKochsfList.add(new Line2D.Double(
                        outerKochsfList.get(j).x1,
                        outerKochsfList.get(j).y1,
                        outerKochsfList.get(j).x1 - delta.x,
                        outerKochsfList.get(j).y1 - delta.y
                ));
                outerUpdatedKochsfList.add(new Line2D.Double(
                        outerKochsfList.get(j).x1 - delta.x,
                        outerKochsfList.get(j).y1 - delta.y,
                        offsetP.x, offsetP.y
                ));
                outerUpdatedKochsfList.add(new Line2D.Double(
                        offsetP.x, offsetP.y,
                        outerKochsfList.get(j).x1 - delta.x * 2,
                        outerKochsfList.get(j).y1 - delta.y * 2
                ));
                outerUpdatedKochsfList.add(new Line2D.Double(
                        outerKochsfList.get(j).x1 - delta.x * 2,
                        outerKochsfList.get(j).y1 - delta.y * 2,
                        outerKochsfList.get(j).x2,
                        outerKochsfList.get(j).y2
                ));

                // INNER
                delta = new Point2D.Double(innerKochsfList.get(j).x1 - innerKochsfList.get(j).x2, innerKochsfList.get(j).y1 - innerKochsfList.get(j).y2);
                midP = new Point2D.Double(innerKochsfList.get(j).x1 - delta.x / 2, innerKochsfList.get(j).y1 - delta.y / 2);
                magnitude = Math.sqrt(Math.pow(delta.x, 2) + Math.pow(delta.y, 2)) / magnitudeDivider;
                radiansAng = Math.toRadians(Math.toDegrees(Math.atan2(delta.y, delta.x)) - comDegTurn);
                delta = new Point2D.Double(delta.x / deltaDivider, delta.y / deltaDivider);
                offsetP = new Point2D.Double(
                        Math.cos(radiansAng) * (Math.sqrt(3) / 2 * delta.y) + midP.x,
                        Math.sin(radiansAng) * (Math.sqrt(3) / 2 * delta.x) + midP.y
                );

                innerUpdatedKochsfList.add(new Line2D.Double(
                        innerKochsfList.get(j).x1,
                        innerKochsfList.get(j).y1,
                        innerKochsfList.get(j).x1 - delta.x,
                        innerKochsfList.get(j).y1 - delta.y
                ));
                innerUpdatedKochsfList.add(new Line2D.Double(
                        innerKochsfList.get(j).x1 - delta.x,
                        innerKochsfList.get(j).y1 - delta.y,
                        offsetP.x, offsetP.y
                ));
                innerUpdatedKochsfList.add(new Line2D.Double(
                        offsetP.x, offsetP.y,
                        innerKochsfList.get(j).x1 - delta.x * 2,
                        innerKochsfList.get(j).y1 - delta.y * 2
                ));
                innerUpdatedKochsfList.add(new Line2D.Double(
                        innerKochsfList.get(j).x1 - delta.x * 2,
                        innerKochsfList.get(j).y1 - delta.y * 2,
                        innerKochsfList.get(j).x2,
                        innerKochsfList.get(j).y2
                ));
            }

            outerKochsfList = outerUpdatedKochsfList;
            innerKochsfList = innerUpdatedKochsfList;
        }
    }

    @Override
    public void update() {
        iterate();
//        if(--iterations >= 0) {iterate();}
    }
}
