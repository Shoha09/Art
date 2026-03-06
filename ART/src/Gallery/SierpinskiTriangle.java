package Gallery;

import MainClasses.Art;
import MainClasses.MainClass;

import java.awt.*;
import java.awt.geom.Line2D;
import java.util.ArrayList;

public class SierpinskiTriangle extends Art {

    int radius;
    int diameter;
    int degreeGap;
    int miniCirclesAmount;
    int drawingsAmount;

    int degree;
    double radians;

    int mcr;
    int mcd;
    int dotSize;

    double generationSpeed;

    int midX;
    int midY;

    int offset;

    Point centerP;
    Point randCircleP;
    Point movingP;
    Point circleP;

    ArrayList<Point> centerPs;
    ArrayList<Integer> initDegAngles;
    ArrayList<Point> movingPs;
    ArrayList<Point> midPs;
    ArrayList<ArrayList<Point>> miniCirclesPLists;
    ArrayList<ArrayList<Point>> dotsLists;
    ArrayList<Point> miniCirclesP;
    ArrayList<Line2D> lines;

    @Override
    public void init() {
        offset = 200;

        radius = mc.screenHeight / 2 - offset;
        diameter = radius * 2;

        miniCirclesAmount = 8;
        drawingsAmount = 1;

        degreeGap = 360 / 4;
        degree = 450;

        mcr = 5;
        mcd = mcr * 2;
        dotSize = 1;

        mc.timer.setDelay(1);
        generationSpeed = 40;

        movingP = mc.scp;
        circleP = new Point(
                mc.scp.x - radius,
                mc.scp.y - radius
        );

        centerPs = new ArrayList<>();
        initDegAngles = new ArrayList<>();
        movingPs = new ArrayList<>();
        midPs = new ArrayList<>();
        miniCirclesPLists = new ArrayList<>();
        dotsLists = new ArrayList<>();
        miniCirclesP = new ArrayList<>();
        lines = new ArrayList<>();
    }

    @Override
    public void create() {
        int gap = offset;
        centerPs.add(new Point(mc.scp.x, mc.scp.y));

        centerPs.add(new Point(mc.scp.x, mc.scp.y));
        centerPs.add(new Point(mc.scp.x, mc.scp.y));
        centerPs.add(new Point(mc.scp.x, mc.scp.y));
        centerPs.add(new Point(mc.scp.x - 187, mc.scp.y + 107));
        centerPs.add(new Point(mc.scp.x + 187, mc.scp.y + 107));

        centerPs.add(new Point(mc.scp.x - gap, mc.scp.y + gap));
        centerPs.add(new Point(mc.scp.x + gap, mc.scp.y + gap));

        initDegAngles.add(0);
        initDegAngles.add(30);

        initDegAngles.add(0);
        initDegAngles.add(180);
        initDegAngles.add(30);
        initDegAngles.add(30);

        initDegAngles.add(75);
        initDegAngles.add(345);

        for (int i = 0; i < drawingsAmount; i++) {
            movingPs.add(movingP);
            midPs.add(new Point(0, 0));
        }

        for (int j = 0; j < drawingsAmount; j++) {
            miniCirclesPLists.add(new ArrayList<>());
            dotsLists.add(new ArrayList<>());

            for (int i = 0; i < 4; i++) {
                radians = Math.toRadians(initDegAngles.get(j));

                int x = (int) (Math.cos(radians) * (radius) + centerPs.get(j).x - mcr);
                int y = (int) (Math.sin(radians) * (radius) + centerPs.get(j).y - mcr);

                initDegAngles.set(j, initDegAngles.get(j) + degreeGap);
                miniCirclesPLists.get(j).add(new Point(x, y));
            }

            int commonRadius = radius / 2 + radius;
            miniCirclesPLists.get(j).add(new Point(centerPs.get(j).x - commonRadius - mcr, centerPs.get(j).y - commonRadius - mcr));
            miniCirclesPLists.get(j).add(new Point(centerPs.get(j).x + commonRadius - mcr, centerPs.get(j).y - commonRadius - mcr));
            miniCirclesPLists.get(j).add(new Point(centerPs.get(j).x - commonRadius - mcr, centerPs.get(j).y + commonRadius - mcr));
            miniCirclesPLists.get(j).add(new Point(centerPs.get(j).x + commonRadius - mcr, centerPs.get(j).y + commonRadius - mcr));

            //            miniCirclesPLists.get(j).add(new Point(centerPs.get(j).x - radius / 1 - mcr, centerPs.get(j).y - radius / 1 - mcr));
//            miniCirclesPLists.get(j).add(new Point(centerPs.get(j).x + radius / 1 - mcr, centerPs.get(j).y - radius / 1 - mcr));
//            miniCirclesPLists.get(j).add(new Point(centerPs.get(j).x - radius / 1 - mcr, centerPs.get(j).y + radius / 1 - mcr));
//            miniCirclesPLists.get(j).add(new Point(centerPs.get(j).x + radius / 1 - mcr, centerPs.get(j).y + radius / 1 - mcr));
        }
    }

    private void createNewDotV1() {
        for (int i = 0; i < drawingsAmount; i++) {
            randCircleP = miniCirclesPLists.get(i).get(mc.rand.nextInt(miniCirclesAmount));

            int twoThirdXLength = (movingPs.get(i).x - randCircleP.x) / 3 * 2;
            int twoThirdYLength = (movingPs.get(i).y - randCircleP.y) / 3 * 2;

            midPs.set(i, new Point(
                    movingPs.get(i).x - twoThirdXLength + mcr,
                    movingPs.get(i).y - twoThirdYLength + mcr
            ));
//            midPs.set(i, new Point(
//                    centerPs.get(i).x - twoThirdXLength - 170 + mcr,
//                    centerPs.get(i).y - twoThirdYLength + 170 + mcr
//            ));

            dotsLists.get(i).add(midPs.get(i));
            movingPs.set(i, midPs.get(i));
        }
    }

    private void createNewDotV2() {
        for (int i = 0; i < drawingsAmount; i++) {
            randCircleP = miniCirclesPLists.get(i).get(mc.rand.nextInt(miniCirclesAmount));

            int twoThirdXLength = (movingP.x - randCircleP.x) / 3 * 2;
            int twoThirdYLength = (movingP.y - randCircleP.y) / 3 * 2;

            midPs.set(i, new Point(
                    movingP.x - twoThirdXLength + mcr,
                    movingP.y - twoThirdYLength + mcr
            ));
//            midPs.set(i, new Point(
//                    centerPs.get(i).x - twoThirdXLength + mcr,
//                    centerPs.get(i).y - twoThirdYLength + mcr
//            ));

            dotsLists.get(i).add(midPs.get(i));
            movingP = midPs.get(i);
        }
    }

    @Override
    public void update() {
        mc.cc.addNewColors();
        createNewDotV1();
//        createNewDotV2();
    }

    public void draw(Graphics2D g2) {
        for (int i = 0; i < generationSpeed; i++) { update(); }

        g2.setStroke(new BasicStroke(1));
        for (int i = 0; i < dotsLists.size(); i++) {
            g2.setColor(mc.cc.mainColors.get(i));
            for (int j = 0; j < dotsLists.get(i).size(); j++) {
                if(j == 0 || j == 1) { continue; }
                g2.fillOval(
                        dotsLists.get(i).get(j).x,
                        dotsLists.get(i).get(j).y,
                        dotSize, dotSize
                );
            }
        }

        // outer circle
//        g2.setStroke(new BasicStroke(3));
//        g2.setColor(Color.white);
//        g2.drawOval(circleP.x, circleP.y, diameter, diameter);

        // mini circles around the outer circle
        for (int j = 0; j < miniCirclesPLists.size(); j++) {
            for(int i = 0; i < miniCirclesPLists.get(j).size(); i++) {
                g2.setColor(mc.cc.mainColors.getFirst());
                g2.drawOval(
                        miniCirclesPLists.get(j).get(i).x,
                        miniCirclesPLists.get(j).get(i).y,
                        mcd, mcd
                );
            }
        }


//        g2.drawLine(randCircleP.x + mcr, randCircleP.y + mcr, movingP.x, movingP.y);

//        g2.setColor(Color.cyan);
//        g2.drawOval(randCircleP.x, randCircleP.y, mcd, mcd);
//
//        g2.setColor(Color.pink);
//        g2.fillOval(movingP.x - mcr, movingP.y - mcr, mcd, mcd);


        g2.setColor(mc.cc.mainColors.getFirst());
        g2.setFont(new Font("Arial Black", Font.PLAIN, 15));
        g2.drawString(String.valueOf(miniCirclesAmount), 20, 20);
        g2.drawString(String.valueOf(dotsLists.getFirst().size() * drawingsAmount), 20, 40);
    }

    public SierpinskiTriangle(MainClass lc) { super(lc); }
}




































//private void addNewLine() {
//    if(listInd >= miniCirclesP.size()) { addPoint(); }
//
//    lines.add(new Line2D.Double(
//            miniCirclesP.get(listInd).x + mcr,
//            miniCirclesP.get(listInd).y + mcr,
//            miniCirclesP.get(elemInd).x + mcr,
//            miniCirclesP.get(elemInd).y + mcr
//    ));
//    linesColor.add(new ArrayList<>());
//    linesColor.get(0).add(mp.cc.colors.getLast());
//
//    if(elemInd + 1 >= miniCirclesP.size()) {
//        listInd++;
//        elemInd = 0;
//    } else {
//        elemInd++;
//    }
//}
//
//private void addPoint() {
//
//    miniCirclesAmount++;
//    degreeGap = 360 / miniCirclesAmount;
//    degree = 0;
//
//    listInd = 0;
//    elemInd = 0;
//
//    circleP = new Point(
//            mp.screenCenterP.x - radius, mp.screenCenterP.y - radius
//    );
//
//    if(1000 - miniCirclesAmount * 500 > 0) {
//        mp.timer.setDelay(1000 - miniCirclesAmount * 15);
//    } else { mp.timer.setDelay(1);
//        generationSpeed += 0.2;
//    }
//
//    miniCirclesP = new ArrayList<>();
//    lines = new ArrayList<>();
//    linesColor = new ArrayList<>();
//    mp.cc.colors.clear();
//    mp.cc.addNewColor();
//
//    create();
//}
