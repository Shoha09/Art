package Gallery;
import MainClasses.*;

import java.awt.*;
import java.util.ArrayList;

public class CircleCollision extends Art {

    int ocDiameter;
    int ocRadius;
    Point ocPoint;
    Color ocColor;

    int icDiameter;
    int icRadius;
    int icRotationRad;
    double icDegAngle, icRadians;
    double icDegAngleStep;
    Point icPoint;
    Point icCenterP;
    Color icColor;

    int ic2Diameter;
    int ic2Radius;
    int ic2RotationRad;
    double ic2DegAngle, ic2Radians;
    double ic2DegAngleStep;
    Point ic2Point;
    Point ic2CenterP;
    Color ic2Color;

    int ic3Diameter;
    int ic3Radius;
    int ic3RotationRad;
    double ic3DegAngle, ic3Radians;
    double ic3DegAngleStep;
    Point ic3Point;
    Point ic3CenterP;
    Color ic3Color;

    int mcd, mcr;

    ArrayList<Point> icPoints;
    ArrayList<Point> ic2Points;
    ArrayList<Point> ic3Points;
    ArrayList<Point> numbers;
    int theX, theY;

    public void init() {
        // outer circle
        ocRadius = 824 / 2; // 412
        ocDiameter = ocRadius * 2;
        ocPoint = new Point(mc.scp.x - ocDiameter / 2, mc.scp.y - ocDiameter / 2);
        ocColor = Color.red;

        int divider = 12;

        // inner circle
        icRadius = 206;
        icDiameter = icRadius * 2;
        icRotationRad = ocRadius - icRadius;
        icDegAngle = mc.rand.nextInt(360);
//        icDegAngleStep = Math.random();
        icDegAngleStep = 0.99999 / divider;
        icCenterP = new Point(mc.scp.x, mc.scp.y);
        icColor = Color.blue;

        // inner circle 2
        ic2Radius = 103;
        ic2Diameter = ic2Radius * 2;
        ic2RotationRad = icRadius - ic2Radius;
        ic2DegAngle = mc.rand.nextInt(360);
//        ic2DegAngleStep = Math.random();
        ic2DegAngleStep = 4.18888 / divider;
        ic2CenterP = new Point();
        ic2Color = Color.orange;

        // inner circle 3
        ic3Radius = 10;
        ic3Diameter = ic3Radius * 2;
        ic3RotationRad = ic2Radius - ic3Radius;
        ic3DegAngle = mc.rand.nextInt(360);
//        ic3DegAngleStep = Math.random();
        ic3DegAngleStep = 2.27777 / divider;
        ic3CenterP = new Point();
        ic3Color = Color.red;

        mcd = 10; // mini circles diameter
        mcr = mcd / 2; // mini circles radius

        icPoints = new ArrayList<>();
        ic2Points = new ArrayList<>();
        ic3Points = new ArrayList<>();
    }

    public void create() {}

    public void update() {
        rotateInnerC();
        optimize();
//        recycle();
        mc.cc.addNewColors();
    }

    boolean startClearing = false;
    int n = 1;
    int counter = 0;
    private void recycle() {
        if(counter >= 360 * n) {
            n++;
            startClearing = true;
            icRadius += 2;
            icDiameter = icRadius * 2;
            icRotationRad = ocRadius - icRadius;
        }
        counter++;
        if(startClearing) { mc.cc.colors.removeFirst(); icPoints.removeFirst(); }
    }

    private void optimize() {
        if(icPoints.size() > 400) {  }
    }

    private void rotateInnerC() {
        icRadians = Math.toRadians(icDegAngle);
        icPoint = new Point((int) (Math.cos(icRadians) * icRotationRad + icCenterP.x),
                (int) (Math.sin(icRadians) * icRotationRad + icCenterP.y));
        icPoints.add(icPoint);
        icDegAngle += icDegAngleStep;
//        icDegAngle += mp.rand.nextDouble(5);

        ic2CenterP = icPoint;
        ic2Radians = Math.toRadians(ic2DegAngle);
        ic2Point = new Point((int) (Math.cos(ic2Radians) * ic2RotationRad + ic2CenterP.x),
                (int) (Math.sin(ic2Radians) * ic2RotationRad + ic2CenterP.y));
        ic2Points.add(ic2Point);
        ic2DegAngle += ic2DegAngleStep;
//        ic2DegAngle += mp.rand.nextDouble(5);

        ic3CenterP = ic2Point;
        ic3Radians = Math.toRadians(ic3DegAngle);
        ic3Point = new Point((int) (Math.cos(ic3Radians) * ic3RotationRad + ic3CenterP.x),
                (int) (Math.sin(ic3Radians) * ic3RotationRad + ic3CenterP.y));
        ic3Points.add(ic3Point);
        ic3DegAngle += ic3DegAngleStep;
//        ic3DegAngle += mp.rand.nextDouble(5);
    }

    public void draw(Graphics2D g2) {
        for (int i = 0; i < 10; i++) {
            update();
        }

        // inner circle 3
        g2.setStroke(new BasicStroke(5));
        g2.setColor(ic3Color);
        for (int i = 0; i < ic3Points.size(); i++) {
            g2.setColor(mc.cc.colors.get(mc.cc.colors.size() - i - 1));
            g2.drawOval(ic3Points.get(i).x - ic3Radius, ic3Points.get(i).y - ic3Radius, ic3Diameter, ic3Diameter);
        }

        // inner circle
        g2.setColor(icColor);
//        for (int i = 0; i < icPoints.size(); i++) {
//            g2.setColor(mp.colors.get(mp.colors.size() - i - 1));
//
//        }
        g2.drawOval(icPoints.getLast().x - icRadius, icPoints.getLast().y - icRadius, icDiameter, icDiameter);

        // inner circle 2
        g2.setColor(ic2Color);
//        for (int i = 0; i < ic2Points.size(); i++) {
//            g2.setColor(mp.colors.get(mp.colors.size() - i - 1));
//            g2.drawOval(ic2Points.get(i).x - ic2Radius, ic2Points.get(i).y - ic2Radius, ic2Diameter, ic2Diameter);
//        }
        g2.drawOval(ic2Points.getLast().x - ic2Radius, ic2Points.getLast().y - ic2Radius, ic2Diameter, ic2Diameter);

        // outer circle
        g2.setColor(ocColor);
        g2.setStroke(new BasicStroke(2));
        g2.drawOval(ocPoint.x, ocPoint.y, ocDiameter, ocDiameter);

        // MINI CIRCLES
//        g2.setColor(ocColor);
//        g2.fillOval(ocPoint.x - mcr, ocPoint.y - mcr, mcd, mcd);
//        g2.setColor(icColor);
//        g2.fillOval(icPoint.x - mcr, icPoint.y - mcr, mcd, mcd);
//        g2.setColor(Color.red);
//        g2.fillOval(mp.screenCenterP.x - mcr, mp.screenCenterP.y - mcr, mcd, mcd);
//        g2.setColor(Color.black);
//        g2.fillOval(icCenterP.x - mcr, icCenterP.y - mcr, mcd, mcd);
//        g2.fillOval(icCenterP.x - mcr, icCenterP.y - mcr, mcd, mcd);
//        g2.fillOval(mp.screenCenterP.x - ocRadius - mcr, mp.screenCenterP.y - mcr, mcd, mcd);

        // DATA INFORMATION
//        g2.setFont(new Font("Arial Black", Font.PLAIN, 20));
//        g2.setColor(Color.white);
//        g2.drawString("oc radius: " + ocRadius, 20, 20);
//        g2.drawString("ic radius: " + icRadius, 20, 50);
//        g2.drawString("ic rotation radius: " + icRotationRad, 20, 110);
//        g2.drawString("icPointsSize: " + icPoints.size(), 20, 230);
//        g2.drawString("counter: " + counter, 20, 260);
    }

    public CircleCollision(MainClass lc) {
        super(lc);
    }
}
