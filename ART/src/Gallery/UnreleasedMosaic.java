package Gallery;
import MainClasses.*;

import java.awt.*;
import java.awt.geom.Point2D;
import java.util.ArrayList;

public class UnreleasedMosaic extends Art {

    int renderTime;
    boolean createMosaicBoolean;

    int offset;
    int cols, rows;
    int pointsAmount;
    int pointsDiameter, pointsRadius;
    double offsetStep;
    ArrayList<Point> points;
    ArrayList<Point> availablePoints;

    double linesStroke;
    ArrayList<Point> linesP1, linesP2;
    ArrayList<Integer> linesLength;

//    double xOffsetStep, yOffsetStep;
    ArrayList<String> linesDirection;
    ArrayList<Point2D.Double> linesOffsetDirection;
    ArrayList<Point2D.Double> linesStepDirection;


    public void init() {
        renderTime = 0;
        createMosaicBoolean = true;

        offset = 8;
        cols = mc.screenWidth / offset + 1; rows = mc.screenHeight / offset + offset * 10;
        pointsDiameter = 30; pointsRadius = pointsDiameter / 2;
        points = new ArrayList<>();
        availablePoints = new ArrayList<>();

        linesStroke = 4;
        linesP1 = new ArrayList<>(); linesP2 = new ArrayList<>();
        linesLength = new ArrayList<>();
        linesDirection = new ArrayList<>();
        linesOffsetDirection = new ArrayList<>();
        linesStepDirection = new ArrayList<>();
    }

    public void create() {
        int x = 0, y = 0;
        while (y / offset < rows) {
            points.add(new Point(x, y));
            availablePoints.add(new Point(x, y));
            x += offset;
            if(x / offset > cols) { x = 0; y += offset; }
        }
        pointsAmount = points.size();
    }

    private void createMosaic() {
        while(!availablePoints.isEmpty()) {
            ArrayList<String> availableDirections = new ArrayList<>();
            Point randomP = availablePoints.get(mc.rand.nextInt(availablePoints.size()));

            if(availablePoints.contains(new Point(randomP.x - offset, randomP.y))) { availableDirections.add("l"); }
            if(availablePoints.contains(new Point(randomP.x + offset, randomP.y))) { availableDirections.add("r"); }
            if(availablePoints.contains(new Point(randomP.x, randomP.y - offset))) { availableDirections.add("u"); }
            if(availablePoints.contains(new Point(randomP.x, randomP.y + offset))) { availableDirections.add("d"); }

            if(availablePoints.contains(new Point(randomP.x - offset, randomP.y - offset))) { availableDirections.add("lu"); }
            if(availablePoints.contains(new Point(randomP.x + offset, randomP.y - offset))) { availableDirections.add("ru"); }
            if(availablePoints.contains(new Point(randomP.x - offset, randomP.y + offset))) { availableDirections.add("ld"); }
            if(availablePoints.contains(new Point(randomP.x + offset, randomP.y + offset))) { availableDirections.add("rd"); }

            String randDirection = !availableDirections.isEmpty() ? availableDirections.get(mc.rand.nextInt(availableDirections.size())) : "r";
            double randLength = mc.rand.nextInt(1, cols);
            double actualLength = 0;
            double speed = 100;
            int theX = randomP.x, theY = randomP.y;
            int xOffset = 0, yOffset = 0;

            switch(randDirection) {
                case "r": xOffset = offset; yOffset = 0; break;
                case "l": xOffset = -offset; yOffset = 0; break;
                case "d": xOffset = 0; yOffset = offset; break;
                case "u": xOffset = 0; yOffset = -offset; break;
                case "lu": xOffset = -offset; yOffset = -offset; break;
                case "ru": xOffset = offset; yOffset = -offset; break;
                case "ld": xOffset = -offset; yOffset = offset; break;
                case "rd": xOffset = offset; yOffset = offset; break;
            }

            for (int i = 0; i < randLength; i++) {
                availablePoints.remove(new Point(theX, theY));
                if (!availablePoints.contains(new Point(theX + xOffset, theY + yOffset))) { break; }
                theX += xOffset; theY += yOffset;
                actualLength = i;
            }

            offsetStep = actualLength / speed;
            renderTime += mc.timer.getDelay();

            double xOffsetStep = 0, yOffsetStep = 0;
            switch(randDirection) {
                case "r": xOffsetStep = offsetStep; yOffsetStep = 0; break;
                case "l": xOffsetStep = -offsetStep; yOffsetStep = 0; break;
                case "d": xOffsetStep = 0; yOffsetStep = offsetStep; break;
                case "u": xOffsetStep = 0; yOffsetStep = -offsetStep; break;

                case "lu": xOffsetStep = -offsetStep; yOffsetStep = -offsetStep; break;
                case "ru": xOffsetStep = offsetStep; yOffsetStep = -offsetStep; break;
                case "ld": xOffsetStep = -offsetStep; yOffsetStep = offsetStep; break;
                case "rd": xOffsetStep = offsetStep; yOffsetStep = offsetStep; break;
            }

            linesStepDirection.add(new Point2D.Double(xOffsetStep, yOffsetStep));
            linesOffsetDirection.add(new Point2D.Double(0, 0));
            linesLength.add((int) actualLength);
            linesDirection.add(randDirection);
            linesP1.add(new Point(randomP.x, randomP.y));
            linesP2.add(new Point(theX, theY));
            mc.cc.addNewColors();

            System.out.println("Available Points Left: " + availablePoints.size());
        }
        System.out.println("ART is finished");
        System.out.println("Render Time: " + renderTime + "seconds");
    }

    public void update() {
//        if(!availablePoints.isEmpty()) {
//            addLine();
//            mp.addNewColor();
//        }

//        mp.colors.removeFirst();
        mc.cc.addNewColors();
    }

    public void draw(Graphics2D g2) {
        if(createMosaicBoolean) { createMosaic(); createMosaicBoolean = false; }

        for (int i = 0; i < 1; i++) { update(); }
        g2.setStroke(new BasicStroke((float) linesStroke));
        for (int i = 0; i < linesP1.size(); i++) {
//            g2.setColor(mp.cc.specificColors.get(i));
            g2.setColor(mc.cc.colors.get(i));

//            g2.drawLine(linesP1.get(i).x, linesP1.get(i).y, linesP2.get(i).x, linesP2.get(i).y);
            g2.drawLine(linesP1.get(i).x, linesP1.get(i).y, (int) (linesP1.get(i).x + linesOffsetDirection.get(i).x), (int) (linesP1.get(i).y + linesOffsetDirection.get(i).y));

            riseLine(i);
        }
    }

    public void riseLine(int ind) {
        int horLength = 0, verLength = 0;
        switch (linesDirection.get(ind)) {
            // VERTICAL AND HORIZONTAL DIRECTION CASES
            case "r":
                horLength = linesP2.get(ind).x - linesP1.get(ind).x;
                if (linesOffsetDirection.get(ind).x < horLength) {
                    linesOffsetDirection.set(ind, new Point2D.Double(linesOffsetDirection.get(ind).x + linesStepDirection.get(ind).x, linesOffsetDirection.get(ind).y));
                }
                break;
            case "l":
                horLength = linesP1.get(ind).x - linesP2.get(ind).x;
                if (linesOffsetDirection.get(ind).x > -horLength) {
                    linesOffsetDirection.set(ind, new Point2D.Double(linesOffsetDirection.get(ind).x + linesStepDirection.get(ind).x, linesOffsetDirection.get(ind).y));
                }
                break;
            case "d":
                verLength = linesP2.get(ind).y - linesP1.get(ind).y;
                if (linesOffsetDirection.get(ind).y < verLength) {
                    linesOffsetDirection.set(ind, new Point2D.Double(linesOffsetDirection.get(ind).x, linesOffsetDirection.get(ind).y + linesStepDirection.get(ind).y));
                }
                break;
            case "u":
                verLength = linesP1.get(ind).y - linesP2.get(ind).y;
                if (linesOffsetDirection.get(ind).y > -verLength) {
                    linesOffsetDirection.set(ind, new Point2D.Double(linesOffsetDirection.get(ind).x, linesOffsetDirection.get(ind).y + linesStepDirection.get(ind).y));
                }
                break;

            // DIAGONAL DIRECTION CASES
            case "lu":
                horLength = linesP1.get(ind).x - linesP2.get(ind).x;
                verLength = linesP1.get(ind).y - linesP2.get(ind).y;
                if (linesOffsetDirection.get(ind).x > -horLength && linesOffsetDirection.get(ind).y > -verLength) {
                    linesOffsetDirection.set(ind, new Point2D.Double(linesOffsetDirection.get(ind).x + linesStepDirection.get(ind).x, linesOffsetDirection.get(ind).y + linesStepDirection.get(ind).y));
                }
                break;
            case "ru":
                horLength = linesP2.get(ind).x - linesP1.get(ind).x;
                verLength = linesP1.get(ind).y - linesP2.get(ind).y;
                if (linesOffsetDirection.get(ind).x < horLength && linesOffsetDirection.get(ind).y > -verLength) {
                    linesOffsetDirection.set(ind, new Point2D.Double(linesOffsetDirection.get(ind).x + linesStepDirection.get(ind).x, linesOffsetDirection.get(ind).y + linesStepDirection.get(ind).y));
                }
                break;
            case "ld":
                horLength = linesP1.get(ind).x - linesP2.get(ind).x;
                verLength = linesP2.get(ind).y - linesP1.get(ind).y;
                if (linesOffsetDirection.get(ind).x > -horLength && linesOffsetDirection.get(ind).y < verLength) {
                    linesOffsetDirection.set(ind, new Point2D.Double(linesOffsetDirection.get(ind).x + linesStepDirection.get(ind).x, linesOffsetDirection.get(ind).y + linesStepDirection.get(ind).y));
                }
                break;
            case "rd":
                horLength = linesP2.get(ind).x - linesP1.get(ind).x;
                verLength = linesP2.get(ind).y - linesP1.get(ind).y;
                if (linesOffsetDirection.get(ind).x < horLength && linesOffsetDirection.get(ind).y < verLength) {
                    linesOffsetDirection.set(ind, new Point2D.Double(linesOffsetDirection.get(ind).x + linesStepDirection.get(ind).x, linesOffsetDirection.get(ind).y + linesStepDirection.get(ind).y));
                }
                break;
        }
    }

    public UnreleasedMosaic(MainClass lc) {
        super(lc);
    }
}
