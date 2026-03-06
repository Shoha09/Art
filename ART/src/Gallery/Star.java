package Gallery;
import MainClasses.*;

import java.awt.*;
import java.awt.geom.Line2D;
import java.util.ArrayList;

public class Star extends Art {

    int pointsSum = 5;

    int pointSize = 25;

    ArrayList<Character> horDirections = new ArrayList<>(), verDirections = new ArrayList<>();
    ArrayList<Point> points = new ArrayList<>();

    Point point1, point2;
    ArrayList<Point> point1Cons = new ArrayList<>(), point2Cons = new ArrayList<>();

    public void init() {}

    public void create() {
        for(int i = 0; i < pointsSum; i++) {
            horDirections.add("rl".charAt(mc.rand.nextInt(2)));
            verDirections.add("ud".charAt(mc.rand.nextInt(2)));
        }

        for (int i = 0; i < pointsSum; i++) {
            points.add(new Point(mc.rand.nextInt(mc.screenWidth - pointSize), mc.rand.nextInt(mc.screenHeight - pointSize)));
        }

        point1 = new Point(mc.rand.nextInt(mc.screenWidth - pointSize), mc.rand.nextInt(mc.screenHeight - pointSize));
        point2 = new Point(mc.rand.nextInt(mc.screenWidth - pointSize), mc.rand.nextInt(mc.screenHeight - pointSize));

        for (int i = 0; i < 3; i++) {
            point1Cons.add(points.get(i));
            point2Cons.add(points.get(i));
        }
    }


    private void move() {
        for (int i = 0; i < pointsSum; i++) {
            if(horDirections.get(i) == 'r') { points.get(i).x += 1; }
            if(horDirections.get(i) == 'l') { points.get(i).x -= 1; }
            if(verDirections.get(i) == 'u') { points.get(i).y -= 1; }
            if(verDirections.get(i) == 'd') { points.get(i).y += 1; }
        }
    }

    private void checkCollision() {
        for (int i = 0; i < pointsSum; i++) {
            if(points.get(i).x + pointSize / 2 > mc.screenWidth) { horDirections.set(i, 'l'); }
            if(points.get(i).x - pointSize / 2 < 0) { horDirections.set(i, 'r'); }
            if(points.get(i).y + pointSize / 2 > mc.screenHeight) { verDirections.set(i, 'u'); }
            if(points.get(i).y - pointSize / 2 < 0) { verDirections.set(i, 'd'); }
        }
    }

    private void checkIntersection() {
        for (int i = 0; i < 3; i++) {


            Line2D line1 = new Line2D.Double(point1, point1Cons.get(i));
            Line2D line2 = new Line2D.Double(point2, point2Cons.get(i));

            if(line1.intersectsLine(line2)) {
                point1Cons.remove(i);
            }
        }
    }

    public void draw(Graphics2D g2) {
        checkCollision(); move();

        g2.setStroke(new BasicStroke(2));
        for (int i = 0; i < pointsSum; i++) {
            g2.setColor(mc.cc.colors.get(mc.cc.colors.size() - 1 - i));
            for (int j = 0; j < pointsSum; j++) {
                if(i == j) { continue; }
                g2.drawLine(points.get(i).x, points.get(i).y, points.get(j).x, points.get(j).y);
            }
        }

        g2.setStroke(new BasicStroke(1));
        for (int i = 0; i < pointsSum; i++) {
            g2.setColor(mc.cc.colors.get(mc.cc.colors.size() - 1 - i));
            g2.fillOval(points.get(i).x - pointSize / 2, points.get(i).y - pointSize / 2, pointSize, pointSize);
        }
    }

    @Override
    public void update() {

    }

    public Star(MainClass lc) {
        super(lc);
    }
}
