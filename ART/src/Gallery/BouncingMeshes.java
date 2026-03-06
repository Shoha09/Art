package Gallery;
import MainClasses.*;

import java.awt.*;
import java.awt.geom.Point2D;
import java.util.ArrayList;

public class BouncingMeshes extends Art {

    int pointsAmount;
    double meshDiameter, meshStep;

    ArrayList<Point2D.Double> meshesP;
    ArrayList<Integer> xVelocities;
    ArrayList<Integer> yVelocities;
    ArrayList<Integer> meshesWidth;
    ArrayList<Integer> meshesHeight;
    ArrayList<ArrayList<Point2D.Double>> meshesPMatrix;

    public void init() {
        pointsAmount = 2;
        meshDiameter = 3; meshStep = 0.3;
//        meshStep = meshDiameter > 1 ? meshStep * -1 : meshStep;

        meshesP = new ArrayList<>();
        xVelocities = new ArrayList<>();
        yVelocities = new ArrayList<>();
        meshesWidth = new ArrayList<>();
        meshesHeight = new ArrayList<>();
        meshesPMatrix = new ArrayList<>();

        mc.timer.setDelay(10);
    }

    public void create() {
        // adding points to the lists
        for (int i = 0; i < pointsAmount; i++) {
            meshesWidth.add((int) meshDiameter);
            meshesHeight.add((int) meshDiameter);

            meshesP.add(new Point2D.Double(mc.scp.x - meshDiameter / 2, mc.scp.y - meshDiameter / 2)); // initial point is in center

//            meshesX.add(mp.rand.nextInt(mp.screenWidth - meshesWidth.get(i))); // initial point is in random location
//            meshesY.add(mp.rand.nextInt(mp.screenHeight - meshesHeight.get(i)));

            xVelocities.add(mc.rand.nextInt(4) * (mc.rand.nextBoolean() ? 1 : -1));
            yVelocities.add(mc.rand.nextInt(4) * (mc.rand.nextBoolean() ? 1 : -1));

            meshesPMatrix.add(new ArrayList<>());
        }
    }

    public BouncingMeshes(MainClass lc) {
        super(lc);
    }

    public void draw(Graphics2D g2) {
        // LOGIC
        for (int i = 0; i < 1; i++) { move(); } // loop to control speed

        //------------------------------------------------------------------

        // DRAW
        g2.setStroke(new BasicStroke(1));
        for (int i = 0; i < meshesPMatrix.getFirst().size(); i++) { // this loop draws every point
            g2.setColor(mc.cc.hsbColors.get(i));

            for (int j = 1; j < meshesP.size(); j++) { // this loop draws all points that we created
                 g2.drawLine((int) meshesPMatrix.get(j - 1).get(i).x, (int) meshesPMatrix.get(j - 1).get(i).y, (int) meshesPMatrix.get(j).get(i).x, (int) meshesPMatrix.get(j).get(i).y);

//                for (int k = 0; k < meshesX.size(); k++) { // this loop connects one point to every other, you can comment it if you want
//                    g2.drawLine(meshesPMatrix.get(j).get(i).x, meshesPMatrix.get(j).get(i).y, meshesPMatrix.get(k).get(i).x, meshesPMatrix.get(k).get(i).y);
//                }

//                g2.drawRect(meshesPMatrix.get(j - 1).get(i).x, meshesPMatrix.get(j - 1).get(i).y, meshesWidth.get(i), meshesHeight.get(i));
//                g2.drawOval(meshesPMatrix.get(j - 1).get(i).x, meshesPMatrix.get(j - 1).get(i).y, meshesWidth.get(i), meshesHeight.get(i));
            }
        }

        g2.drawString(String.valueOf(mc.cc.hsbHoeValue), 20, 10);

//        g2.setColor(Color.white);
//        g2.fillOval((int) (meshesPMatrix.get(0).getLast().x - 15), (int) (meshesPMatrix.get(0).getLast().y - 15), 30, 30);
//        g2.fillOval((int) (meshesPMatrix.get(1).getLast().x - 15), (int) (meshesPMatrix.get(1).getLast().y - 15), 30, 30);
    }

    @Override
    public void update() {

    }

    private void move() {
        // adding new color
        mc.cc.addNewColors();

        // adding new updated points
        for(int i = 0; i < pointsAmount; i++) {
            meshesPMatrix.get(i).add(meshesP.get(i));
            if(meshesP.get(i).x + meshesWidth.get(i) >= mc.screenWidth || meshesP.get(i).x < 0) { xVelocities.set(i, xVelocities.get(i) * -1); }
            if(meshesP.get(i).y + meshesHeight.get(i) >= mc.screenHeight || meshesP.get(i).y < 0) { yVelocities.set(i, yVelocities.get(i) * -1); }

            meshesP.set(i, new Point2D.Double(meshesP.get(i).x + xVelocities.get(i), meshesP.get(i).y + yVelocities.get(i)));
        }

        // adding new size for new points
        meshDiameter += meshStep;
        meshesWidth.add((int) meshDiameter);
        meshesHeight.add((int) meshDiameter);
    }
}
