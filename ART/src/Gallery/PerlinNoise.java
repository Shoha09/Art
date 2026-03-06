package Gallery;

import MainClasses.Art;
import MainClasses.MainClass;

import java.awt.*;
import java.util.ArrayList;

public class PerlinNoise extends Art {

    int boxSize;
    int pixelSize;
    int noiseWidth, noiseHeight;
    int vectorRows, vectorCols;
    int pixelsRows, pixelsCols;
    int x, y;
    double radians;

    Point startP;

    ArrayList<ArrayList<Point>> boxesPsMatrix; // 1 arraylist = 1 box
    ArrayList<ArrayList<Point>> pixelsPsMatrix; // 1 arraylist = box of pixels
    ArrayList<Point> vectorsStartPs, vectorsEndPs;

    ArrayList<ArrayList<Integer>> pixelsColorScale;
    ArrayList<ArrayList<ArrayList<Integer>>> boxVectorsAngle;
    ArrayList<ArrayList<ArrayList<Point>>> boxVectorsPs; // 1 arraylist = 4 points
    ArrayList<ArrayList<Integer>> boxesAnglesStep;
    ArrayList<Double> vectorsDegAngle;
    ArrayList<Double> vectorsDegAngleStep;
    ArrayList<Integer> vectorsRadius;
    ArrayList<Polygon> vectorsPointer;

    @Override
    public void init() {
        boxSize = 100;
        pixelSize = 5;
        vectorRows = 5;
        vectorCols = 5;
        noiseWidth = boxSize * vectorCols;
        noiseHeight = boxSize * vectorRows;
        pixelsRows = noiseHeight / pixelSize;
        pixelsCols = noiseWidth / pixelSize;

        startP = new Point((mc.screenWidth - noiseWidth) / 2, (mc.screenHeight - noiseHeight) / 2);

        mc.timer.setDelay(10);

        boxesPsMatrix = new ArrayList<>();
        pixelsPsMatrix = new ArrayList<>();
        boxVectorsPs = new ArrayList<>();
        vectorsStartPs = new ArrayList<>();
        vectorsEndPs = new ArrayList<>();

        pixelsColorScale = new ArrayList<>();
        boxVectorsAngle = new ArrayList<>();
        boxesAnglesStep = new ArrayList<>();
        vectorsDegAngle = new ArrayList<>();
        vectorsDegAngleStep = new ArrayList<>();
        vectorsRadius = new ArrayList<>();
        vectorsPointer = new ArrayList<>();
    }

    @Override
    public void draw(Graphics2D g2) {
        // noise
        for (int i = 0; i < pixelsPsMatrix.size(); i++) {
            for (int j = 0; j < pixelsPsMatrix.get(i).size() - 1; j++) {
                int greyScale = pixelsColorScale.get(i).get(j);
                while(greyScale > 255) { greyScale -= 10; }

                g2.setColor(Color.getHSBColor((float) 1 / 255 * greyScale, 1, 1));
//                g2.setColor(new Color(greyScale, greyScale, greyScale));
                g2.fillRect(pixelsPsMatrix.get(i).get(j).x, pixelsPsMatrix.get(i).get(j).y, pixelSize, pixelSize);
            }
        }

        g2.setColor(Color.blue);
        g2.setStroke(new BasicStroke(4));

        // grid
        for (int i = 0; i < vectorRows; i++) {g2.drawLine(boxesPsMatrix.get(i).getFirst().x, boxesPsMatrix.get(i).getFirst().y, boxesPsMatrix.get(i).getLast().x, boxesPsMatrix.get(i).getLast().y);}
        for (int i = 0; i < vectorCols; i++) {g2.drawLine(boxesPsMatrix.getFirst().get(i).x, boxesPsMatrix.getFirst().get(i).y, boxesPsMatrix.getLast().get(i).x, boxesPsMatrix.getLast().get(i).y);}

        g2.setColor(Color.yellow);

        // vectors
        for (int i = 0; i < vectorsStartPs.size(); i++) {
            g2.setStroke(new BasicStroke(4));
            g2.drawLine(
                    vectorsStartPs.get(i).x,
                    vectorsStartPs.get(i).y,
                    vectorsEndPs.get(i).x,
                    vectorsEndPs.get(i).y
            );
            g2.fillPolygon(vectorsPointer.get(i));
        }
    }

    @Override
    public void update() {
        rotateVectors();
        mc.cc.addNewColors();
        updatePixelsColor();
    }

    private void rotateVectors() {
        for (int i = 0; i < vectorsDegAngle.size(); i++) {
            // rotate vector
            vectorsDegAngle.set(i, vectorsDegAngle.get(i) + vectorsDegAngleStep.get(i));
            radians = Math.toRadians(vectorsDegAngle.get(i));

            // rotate vector's head
            x = (int) (Math.cos(radians) * vectorsRadius.get(i) + vectorsStartPs.get(i).x);
            y = (int) (Math.sin(radians) * vectorsRadius.get(i) + vectorsStartPs.get(i).y);
            vectorsEndPs.set(i, new Point(x, y));
            vectorsPointer.set(i, createPolygon(vectorsEndPs.get(i), vectorsRadius.get(i), vectorsDegAngle.get(i)));
        }
    }

    @Override
    public void create() {
        for (int iy = 0; iy < vectorRows; iy++) {
            boxesPsMatrix.add(new ArrayList<>());
            boxVectorsAngle.add(new ArrayList<>());
            boxVectorsPs.add(new ArrayList<>());

            for (int ix = 0; ix < vectorCols; ix++) {
                // boxes
                boxesPsMatrix.get(iy).add(new Point(startP.x + ix * boxSize, startP.y + iy * boxSize));

                // vectors
                vectorsStartPs.add(boxesPsMatrix.getLast().getLast());
                vectorsRadius.add(boxSize / 6);
                vectorsDegAngle.add((double) mc.rand.nextInt(361));
                vectorsDegAngleStep.add(mc.rand.nextBoolean() ? 1.0 : -1.0);
                radians = Math.toRadians(vectorsDegAngle.getLast());
                x = (int) (Math.cos(radians) * vectorsRadius.getLast() + vectorsStartPs.getLast().x);
                y = (int) (Math.sin(radians) * vectorsRadius.getLast() + vectorsStartPs.getLast().y);
                vectorsEndPs.add(new Point(x, y));
                vectorsPointer.add(createPolygon(vectorsEndPs.getLast(), vectorsRadius.getLast(), vectorsDegAngle.getLast()));

                if(iy == vectorRows - 1 || ix == vectorCols - 1) continue;

                boxVectorsPs.get(iy).add(new ArrayList<>());
                boxVectorsAngle.get(iy).add(new ArrayList<>());
                boxesAnglesStep.add(new ArrayList<>());
                pixelsPsMatrix.add(new ArrayList<>());
                pixelsColorScale.add(new ArrayList<>());

                // rectangles
                boxVectorsPs.getLast().getLast().add(new Point(startP.x + ix * boxSize, startP.y + iy * boxSize)); // top-left
                boxVectorsPs.getLast().getLast().add(new Point(startP.x + (ix + 1) * boxSize, startP.y + iy * boxSize)); // top-right
                boxVectorsPs.getLast().getLast().add(new Point(startP.x + ix * boxSize, startP.y + (iy + 1) * boxSize)); // bottom-left
                boxVectorsPs.getLast().getLast().add(new Point(startP.x + (ix + 1) * boxSize, startP.y + (iy + 1) * boxSize)); // bottom-right

                // boxes degree angles
                int degreeBound = 180;

                if(iy == 0 && ix == 0) { // first row : first col
                    boxVectorsAngle.getLast().getLast().add(mc.rand.nextInt(degreeBound));
                    boxVectorsAngle.getLast().getLast().add(mc.rand.nextInt(degreeBound));
                    boxVectorsAngle.getLast().getLast().add(mc.rand.nextInt(degreeBound));
                    boxVectorsAngle.getLast().getLast().add(mc.rand.nextInt(degreeBound));
                } else if (iy == 0 && ix > 0) { // first row
                    boxVectorsAngle.getLast().getLast().add(boxVectorsAngle.getLast().get(ix - 1).get(0));
                    boxVectorsAngle.getLast().getLast().add(mc.rand.nextInt(degreeBound));
                    boxVectorsAngle.getLast().getLast().add(boxVectorsAngle.getLast().get(ix - 1).get(2));
                    boxVectorsAngle.getLast().getLast().add(mc.rand.nextInt(degreeBound));
                } else if (ix == 0 && iy > 0) { // first col
                    boxVectorsAngle.getLast().getLast().add(boxVectorsAngle.getLast().getFirst().get(0));
                    boxVectorsAngle.getLast().getLast().add(boxVectorsAngle.getLast().getFirst().get(1));
                    boxVectorsAngle.getLast().getLast().add(mc.rand.nextInt(degreeBound));
                    boxVectorsAngle.getLast().getLast().add(mc.rand.nextInt(degreeBound));
                } else { // not first row : not first col
                    boxVectorsAngle.getLast().getLast().add(boxVectorsAngle.get(iy - 1).get(ix).get(2));
                    boxVectorsAngle.getLast().getLast().add(boxVectorsAngle.get(iy - 1).get(ix).get(3));
                    boxVectorsAngle.getLast().getLast().add(boxVectorsAngle.get(iy).get(ix - 1).get(3));
                    boxVectorsAngle.getLast().getLast().add(mc.rand.nextInt(degreeBound));
                }

                boxesAnglesStep.getLast().add(mc.rand.nextBoolean() ? -1 : 1);
                boxesAnglesStep.getLast().add(mc.rand.nextBoolean() ? -1 : 1);
                boxesAnglesStep.getLast().add(mc.rand.nextBoolean() ? -1 : 1);
                boxesAnglesStep.getLast().add(mc.rand.nextBoolean() ? -1 : 1);

                // pixels + coloring
                Point pixelP = boxesPsMatrix.get(iy).get(ix);
                for (int l = 0; l < boxSize / pixelSize; l++) {
                    for (int k = 0; k < boxSize / pixelSize; k++) {
                        pixelsPsMatrix.getLast().add(pixelP);

                        pixelsColorScale.getLast().add(calcNoiseColor(
                                pixelsPsMatrix.getLast().getLast(),

                                boxVectorsPs.get(l).get(k).get(0),
                                boxVectorsPs.get(l).get(k).get(1),
                                boxVectorsPs.get(l).get(k).get(2),
                                boxVectorsPs.get(l).get(k).get(3),

                                boxVectorsAngle.get(l).get(k).get(0),
                                boxVectorsAngle.get(l).get(k).get(1),
                                boxVectorsAngle.get(l).get(k).get(2),
                                boxVectorsAngle.get(l).get(k).get(3)
                        ));
                        pixelP = new Point(pixelP.x + pixelSize, pixelP.y);
                    }
                    pixelP = new Point(pixelP.x - boxSize, pixelP.y + pixelSize);
                }
            }
        }
    }

    private int calcNoiseColor(Point pixelP, Point boxP1, Point boxP2, Point boxP3, Point boxP4, int boxDegreeAng1, int boxDegreeAng2, int boxDegreeAng3, int boxDegreeAng4) {
        // step 1: find dot products of all corner points
        double boxRadiansAng1 = Math.toRadians(boxDegreeAng1);
        double boxRadiansAng2 = Math.toRadians(boxDegreeAng2);
        double boxRadiansAng3 = Math.toRadians(boxDegreeAng3);
        double boxRadiansAng4 = Math.toRadians(boxDegreeAng4);

        double dotProduct1 = calcDotProduct(boxRadiansAng1, boxP1, pixelP, boxP4);
        double dotProduct2 = calcDotProduct(boxRadiansAng2, boxP2, pixelP, boxP3);
        double dotProduct3 = calcDotProduct(boxRadiansAng3, boxP3, pixelP, boxP2);
        double dotProduct4 = calcDotProduct(boxRadiansAng4, boxP4, pixelP, boxP1);

        // step 2: use linear interpolation formula
        double horLI1 =
                (boxSize - Math.abs(pixelP.x - boxP1.x)) * dotProduct1 +
                Math.abs(pixelP.x - boxP2.x) * dotProduct2;
        double horLI2 =
                (boxSize - Math.abs(pixelP.x - boxP3.x)) * dotProduct3 +
                Math.abs(pixelP.x - boxP4.x) * dotProduct4;
        // step 3: return the final result!
        double decimalValue = (boxSize - Math.abs(pixelP.y - boxP3.y)) * horLI1 + (Math.abs(pixelP.y - boxP3.y)) * horLI2;
        return (int) (Math.abs(decimalValue / 500));
    }

    private double calcDotProduct(double angRadians, Point boxP, Point pixelP, Point rightBottomP) {
        double horLength = pixelP.x - rightBottomP.x;
        double verLength = pixelP.y - rightBottomP.y;
        double horDotProduct = horLength * Math.cos(angRadians);
        double verDotProduct = verLength * Math.sin(angRadians);
        return horDotProduct + verDotProduct;
    }

    private void updatePixelsColor() {
        for (int l = 0; l <  pixelsColorScale.size(); l++) {
//            boxVectorsAngle.get(l).set(0, (int) (boxVectorsAngle.get(l).get(0) + boxesAnglesStep.get(l).get(0)));
//            boxVectorsAngle.get(l).set(1, (int) (boxVectorsAngle.get(l).get(1) + boxesAnglesStep.get(l).get(1)));
//            boxVectorsAngle.get(l).set(2, (int) (boxVectorsAngle.get(l).get(2) + boxesAnglesStep.get(l).get(2)));
//            boxVectorsAngle.get(l).set(3, (int) (boxVectorsAngle.get(l).get(3) + boxesAnglesStep.get(l).get(3)));

            for (int i = 0; i < boxSize / pixelSize; i++) {
                for (int k = 0; k < boxSize / pixelSize; k++) {
                    pixelsColorScale.get(i).set(k, calcNoiseColor(
                            pixelsPsMatrix.getLast().getLast(),
                            boxVectorsPs.get(i).get(k).get(0),
                            boxVectorsPs.get(i).get(k).get(1),
                            boxVectorsPs.get(i).get(k).get(2),
                            boxVectorsPs.get(i).get(k).get(3),
                            boxVectorsAngle.get(i).get(k).get(0),
                            boxVectorsAngle.get(i).get(k).get(1),
                            boxVectorsAngle.get(i).get(k).get(2),
                            boxVectorsAngle.get(i).get(k).get(3)
                    ));
                }
            }
        }
    }

    private Polygon createPolygon(Point p, int radius, double degAngle) {
        int[] xPoints = new int[3];
        int[] yPoints = new int[3];

        int radiusCopy = radius / 7;
        radius /= 7;

        for (int k = 0; k < 3; k++) {
            radians = Math.toRadians(degAngle);
            Point theP = new Point(
                    (int) (Math.cos(radians) * radiusCopy + p.x),
                    (int) (Math.sin(radians) * radiusCopy + p.y)
            );
            xPoints[k] = theP.x;
            yPoints[k] = theP.y;
            degAngle += 120;
            radiusCopy = radius;
        }
        return new Polygon(xPoints, yPoints, 3);
    }

    public PerlinNoise(MainClass lc) { super(lc); }
}
