package Gallery;

import MainClasses.Art;
import MainClasses.MainClass;

import java.awt.*;
import java.awt.geom.Line2D;
import java.awt.geom.Point2D;
import java.util.ArrayList;

public class LineTransformer extends Art {

    int iterations;
    int iterationsCounter;
    int initLength;
    int sides;
    double degAngTurn;
    double magnitudeDivider;
    double deltaDivider;

    ArrayList<Line2D.Double> linesList;
    ArrayList<Color> linesColor;

    public LineTransformer(MainClass lc) {
        super(lc);
    }

    @Override
    public void create() {

    }

    private void createPolygon(int sides) {
        linesList.clear();
        int yOffset = sides == 3 ? 15 : 0;
        int degAngTurn = 360 / sides;
        for (int i = 1; i <=    sides; i++) {
            linesList.add(new Line2D.Double(
                    Math.cos(Math.toRadians(degAngTurn * i)) * initLength + mc.scp.x,
                    Math.sin(Math.toRadians(degAngTurn * i)) * initLength + mc.scp.y + yOffset,
                    Math.cos(Math.toRadians(degAngTurn * (i + 1))) * initLength + mc.scp.x,
                    Math.sin(Math.toRadians(degAngTurn * (i + 1))) * initLength + mc.scp.y + yOffset
            ));
        }
    }

    @Override
    public void draw(Graphics2D g2) {
        mc.cc.changeColor();
        for (int i = 0; i < linesList.size(); i++) {
            g2.setColor(mc.cc.hsbColor);
            g2.drawLine((int) linesList.get(i).x1,
                    (int) linesList.get(i).y1,
                    (int) linesList.get(i).x2,
                    (int) linesList.get(i).y2);
            g2.setColor(mc.cc.hsbColor2);
            g2.drawOval((int) linesList.get(i).x1 - 2, (int) linesList.get(i).y1 - 2, 3, 3);
        }
        g2.setColor(Color.getHSBColor(1 - mc.cc.hsbHoeValue, 1, 1));
        g2.drawString("deltaDivider: " + deltaDivider, 20, 20);
        g2.drawString("magnitudeDivider: " + magnitudeDivider, 20, 40);
        g2.drawString("degreeAngleTurn: " + degAngTurn, 20, 60);
        g2.drawString("hsbValue1: " + mc.cc.hsbHoeValue, 20, 80);
        g2.drawString("hsbValue2: " + mc.cc.hsbHoeValue2, 20, 100);
        g2.drawString("shapeSides: " + sides, 20, 120);
        g2.drawString("linesAmount: " + linesList.size(), 20, 140);
        g2.drawString("iterations: " + iterations + " - " + iterationsCounter, 20, 160);
    }

    @Override
    public void init() {
        iterations = 7;
        iterationsCounter = iterations;
        initLength = 200;
        sides = 5;
        degAngTurn = 0;
        magnitudeDivider = 2;
        deltaDivider = 0;
        mc.cc.hsbHoeStep = 0.01f;

        linesList = new ArrayList<>();
        linesColor = new ArrayList<>();

//        createLine();
//        createPolygon(3);

//        mc.timer.setDelay(1);
    }

    private void iterate() {
        degAngTurn += 0.25;
//        magnitudeDivider += 2;

//        shapeSides++;
//        initLength += 10;

//        createLine();
        createPolygon(3);
//        for (int j = 0; j < 1; j++) {
        for (int j = 0; j < iterations; j++) {
            ArrayList<Line2D.Double> updatedLinesList = new ArrayList<>();
            for (int i = 0; i < linesList.size(); i++) {
                Point2D.Double delta = new Point2D.Double(linesList.get(i).x1 - linesList.get(i).x2, linesList.get(i).y1 - linesList.get(i).y2);
                Point2D.Double midP = new Point2D.Double(linesList.get(i).x1 - delta.x / 2, linesList.get(i).y1 - delta.y / 2);
                double magnitude = Math.sqrt(Math.pow(delta.x, 2) + Math.pow(delta.y, 2)) / magnitudeDivider;
                double radiansAng = Math.toRadians(Math.toDegrees(Math.atan2(delta.y, delta.x)) + degAngTurn);
                Point2D.Double offsetP = new Point2D.Double(
                        Math.cos(radiansAng) * (magnitude) + midP.x,
                        Math.sin(radiansAng) * (magnitude) + midP.y
                );
                radiansAng = Math.toRadians(Math.toDegrees(Math.atan2(delta.y, delta.x)) - degAngTurn);
                Point2D.Double offsetP2 = new Point2D.Double(
                        Math.cos(radiansAng) * (magnitude) + midP.x,
                        Math.sin(radiansAng) * (magnitude) + midP.y
                );


//                updatedLinesList.add(new Point2D.Double(linesList.get(i).x, linesList.get(i).y));


                updatedLinesList.add(new Line2D.Double(
                        offsetP.x, offsetP.y,
                        linesList.get(i).x1, linesList.get(i).y1));
//                updatedLinesList.add(new Line2D.Double(
//                        offsetP2.x, offsetP2.y, linesList.get(i).x2, linesList.get(i).y2));
                updatedLinesList.add(new Line2D.Double(
                        offsetP.x, offsetP.y,
                        offsetP2.x, offsetP2.y));

//                updatedLinesList.add(new Point2D.Double(linesList.get(i).x - delta.x, linesList.get(i).y - delta.y));
//                updatedLinesList.add(new Point2D.Double(offsetP.x, offsetP.y));
//                updatedLinesList.add(new Point2D.Double(linesList.get(i).x - delta.x * 2, linesList.get(i).y - delta.y * 2));
            }
            linesList = updatedLinesList;
        }
    }

    @Override
    public void update() {
        iterate();
//        if(--iterationsCounter >= 0) { iterate(); }
    }

    private void createLine() {
        linesList.clear();
        linesList.add(new Line2D.Double(mc.scp.x - initLength / 2, mc.scp.y, mc.scp.x + initLength / 2, mc.scp.y));
    }
}