package Gallery;
import MainClasses.*;

import java.awt.*;
import java.awt.geom.Line2D;
import java.awt.geom.Point2D;
import java.util.ArrayList;

public class Pendulums extends Art  {

    double x1, x2, x3;
    double y1, y2, y3;
    double degree1, degree2, degree3;
    double radians;
    double radius1, radius2, radius3;
    double degreeStep1, degreeStep2, degreeStep3;

    int updateSpeed;
    int ovalSize;

    ArrayList<Point2D.Double> points1 = new ArrayList<>();
    ArrayList<Point2D.Double> points2 = new ArrayList<>();
    ArrayList<Point2D.Double> points3 = new ArrayList<>();

    public void init() {
        updateSpeed = 16;
        mc.timer.setDelay(1);

        ovalSize = 16;
    }

    @Override
    public void create() {
        newShape();
    }

    public Pendulums(MainClass lc) {
        super(lc);
    }

    private void rotateP1() {
        double offset = 1;
        double xOffset = mc.rand.nextBoolean() ? offset : -offset;
        double yOffset = mc.rand.nextBoolean() ? offset : -offset;
        mc.scp = new Point((int) (mc.scp.x + xOffset), (int) (mc.scp.y + yOffset));

        radians = Math.toRadians(degree1);
        x1 = radius1 * Math.cos(radians) + mc.scp.x;
        y1 = radius1 * Math.sin(radians) + mc.scp.y;
        points1.add(new Point2D.Double(x1, y1));
        degree1 -= degreeStep1;
    }
    private void rotateP2() {
        radians = Math.toRadians(degree2);
        x2 = radius2 * Math.cos(radians) + x1;
        y2 = radius2 * Math.sin(radians) + y1;
        points2.add(new Point2D.Double(x2, y2));
        degree2 += degreeStep2;
    }
    private void rotateP3() {
        radians = Math.toRadians(degree3);
        x3 = radius3 * Math.cos(radians) + x2;
        y3 = radius3 * Math.sin(radians) + y2;
        points3.add(new Point2D.Double(x3, y3));
        degree3 += degreeStep3;
    }

    private void newShape() {
        // setting default
        points1 = new ArrayList<>();
        points2 = new ArrayList<>();
        points3 = new ArrayList<>();
        mc.cc.colors = new ArrayList<>();

        degree1 = 270; degree2 = 270; degree3 = 0;
        // stepping
//           switch (mp.rand.nextInt(3) + 1) {
//               case 1: degreeStep1 += mp.rand.nextDouble(10); break;
//               case 2: degreeStep2 += mp.rand.nextDouble(10); break;
//               case 3: degreeStep3 += mp.rand.nextDouble(10); break;
//          }
        degreeStep1 = 1;
        degreeStep2 = degreeStep1 * Math.PI;
//        degreeStep3 = mc.rand.nextDouble(3);

            // random radius
        radius1 = 220;
        radius2 = 220;
        radius3 = 0;

//            // but not negative
//            if(radius1 < 0) { radius1 = mp.rand.nextDouble(100); }
//            if(radius2 < 0) { radius2 = mp.rand.nextDouble(100); }
//            if(radius3 < 0) { radius3 = mp.rand.nextDouble(100); }

//             and not out of screen
        while(radius1 + radius2 + radius3 >= mc.screenHeight / 2) {
            radius1 -= 1; radius2 -= 1;
            radius3 -= 1;
        }
    }

    @Override
    public void update() {
//        if(points1.size() > 1400) { newShape(); }

        for (int i = 0; i < updateSpeed; i++) { // loop to control speed
            rotateP1();
            rotateP2();
//            rotateP3();
            mc.cc.addNewColors();
        }
    }

    public void draw(Graphics2D g2) {
        // update colors if needed
        if(mc.cc.hsbColors.size() < points2.size()) { mc.cc.addNewColors(); }

//        for (int i = 1; i < points1.size(); i++) {
//            g2.setColor(mp.colors.get(mp.colors.size() - i));
//            g2.drawLine(points1.get(i - 1).x, points1.get(i - 1).y, points1.get(i).x, points1.get(i).y);
//        }
        for (int i = 1; i < points2.size(); i++) {
//            g2.setColor(lc.cc.colors.get(lc.cc.colors.size() - i));
            g2.setColor(mc.cc.hsbColors.get(i));
            g2.draw(new Line2D.Double(points2.get(i - 1).x, points2.get(i - 1).y, points2.get(i).x, points2.get(i).y));
//            g2.fillOval((int) points2.get(i).x, (int) points2.get(i).y, 1, 1);
        }
//        for (int i = 1; i < points3.size(); i++) {
//            g2.setColor(lc.cc.colors.get(lc.cc.colors.size() - i));
//            g2.drawLine(points3.get(i - 1).x, points3.get(i - 1).y, points3.get(i).x, points3.get(i).y);
//        }

        g2.setStroke(new BasicStroke(1));
        g2.setColor(mc.cc.hsbColors.getLast());
        g2.drawLine(mc.scp.x, mc.scp.y, (int) x1, (int) y1);
        g2.drawLine((int) x1, (int) y1, (int) x2, (int) y2);
//        g2.drawLine((int) x2, (int) y2, (int) x3, (int) y3);

//        g2.fillOval(lc.screenCenterP.x - 1 - ovalSize / 2, lc.screenCenterP.y - 1 - ovalSize / 2, ovalSize, ovalSize);
//        g2.fillOval((int) x1 - ovalSize / 2, (int) y1 - ovalSize / 2, ovalSize, ovalSize);
//        g2.fillOval((int) x2 - ovalSize / 2, (int) y2 - ovalSize / 2, ovalSize, ovalSize);
//        g2.fillOval((int) x3 - ovalSize / 2, (int) y3 - ovalSize / 2, ovalSize, ovalSize);

        // data
//        g2.setColor(Color.white);
//        g2.setFont(new Font("stencil", Font.PLAIN, 15));
//        g2.drawString("degreeStep1: " + degreeStep1, 10, 25);
//        g2.drawString("degreeStep2: " + degreeStep2, 10, 65);
//        g2.drawString("degreeStep3: " + degreeStep3, 10, 105);
//
//        g2.drawString("radius1: " + radius1, 10, 165);
//        g2.drawString("radius2: " + radius2, 10, 205);
//        g2.drawString("radius3: " + radius3, 10, 245);
//
//        g2.setColor(Color.cyan);
//        g2.drawString("points1.size: " + points1.size(), 10, 305);
    }

}

///* Settings for unique and special shapes! :
//*
//* degreeStep1 degreeStep2 degreeStep3
//* radius1 radius2 radius3
//*
//* -----------------------------------
//*
//* 1) 18.8559235541762 39.69584400527308 62.83122469559582
//*    82.86583011758955 39.57241615634943 218.72031194891855
//*
// */
