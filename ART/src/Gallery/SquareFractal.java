package Gallery;

import MainClasses.Art;
import MainClasses.MainClass;

import java.awt.*;
import java.awt.geom.Point2D;
import java.util.ArrayList;


public class SquareFractal extends Art {

    int iterations;
    int iterationsCounter;
    double squareSize;

    ArrayList<Point2D.Double> squaresP;
    ArrayList<Color> squaresColor;

    public SquareFractal(MainClass lc) {
        super(lc);
    }

    @Override
    public void create() {
        mc.cc.changeColor();
        squaresP.add(new Point2D.Double(mc.scp.x - squareSize / 2, mc.scp.y - squareSize / 2));
        squaresColor.add(new Color(mc.cc.hsbColor.getRed(), mc.cc.hsbColor.getGreen(), mc.cc.hsbColor.getBlue()));
    }

    @Override
    public void draw(Graphics2D g2) {
        mc.cc.changeColor();
        for (int i = 0; i < squaresP.size(); i++) {
            g2.setColor(squaresColor.get(i));
            g2.fillRect(
                    (int) squaresP.get(i).x,
                    (int) squaresP.get(i).y,
                    (int) squareSize, (int) squareSize
            );
        }

        g2.setColor(Color.getHSBColor(1 - mc.cc.hsbHoeValue, 1, 1));
        g2.drawString("squareSize: " + squareSize, 20, 20);
        g2.drawString("hsbValue1: " + mc.cc.hsbHoeValue, 20, 40);
        g2.drawString("hsbValue2: " + mc.cc.hsbHoeValue2, 20, 60);
        g2.drawString("squaresAmount: " + squaresP.size(), 20, 80);
        g2.drawString("squaresColorsAmount: " + squaresColor.size(), 20, 100);
        g2.drawString("iterations: " + iterations + " - " + iterationsCounter, 20, 160);
    }

    @Override
    public void init() {
        iterations = 5;
        iterationsCounter = iterations;
        squareSize = 875;
        mc.cc.hsbHoeStep = 0.1f;

        squaresP = new ArrayList<>();
        squaresColor = new ArrayList<>();
    }

    private void iterate() {
        squareSize = Math.ceil(squareSize / 5);
        mc.cc.hsbHoeStep /= 10;
        squaresColor.clear();

        for (int j = 0; j < 1; j++) {
//        for (int j = 0; j < iterations; j++) {
            ArrayList<Point2D.Double> newSquaresP = new ArrayList<>();

//            Collections.shuffle(squaresP);
            boolean randBool = mc.rand.nextBoolean();
            for (int i = 0; i < squaresP.size(); i++) {
                ArrayList<Point2D.Double> squaresSet = new ArrayList<>();
                Point2D.Double square = new Point2D.Double(squaresP.get(i).x, squaresP.get(i).y);

                squaresSet.add(new Point2D.Double(square.x, square.y));
                squaresSet.add(new Point2D.Double(square.x + squareSize, square.y));
                squaresSet.add(new Point2D.Double(square.x + squareSize * 2, square.y));
                squaresSet.add(new Point2D.Double(square.x + squareSize * 3, square.y));
                squaresSet.add(new Point2D.Double(square.x + squareSize * 4, square.y));

                squaresSet.add(new Point2D.Double(square.x, square.y + squareSize));
                squaresSet.add(new Point2D.Double(square.x + squareSize, square.y + squareSize));
                squaresSet.add(new Point2D.Double(square.x + squareSize * 2, square.y + squareSize));
                squaresSet.add(new Point2D.Double(square.x + squareSize * 3, square.y + squareSize));
                squaresSet.add(new Point2D.Double(square.x + squareSize * 4, square.y + squareSize));

                squaresSet.add(new Point2D.Double(square.x, square.y + squareSize * 2));
                squaresSet.add(new Point2D.Double(square.x + squareSize, square.y + squareSize * 2));
                squaresSet.add(new Point2D.Double(square.x + squareSize * 2, square.y + squareSize * 2));
                squaresSet.add(new Point2D.Double(square.x + squareSize * 3, square.y + squareSize * 2));
                squaresSet.add(new Point2D.Double(square.x + squareSize * 4, square.y + squareSize * 2));

                squaresSet.add(new Point2D.Double(square.x, square.y + squareSize * 3));
                squaresSet.add(new Point2D.Double(square.x + squareSize, square.y + squareSize * 3));
                squaresSet.add(new Point2D.Double(square.x + squareSize * 2, square.y + squareSize * 3));
                squaresSet.add(new Point2D.Double(square.x + squareSize * 3, square.y + squareSize * 3));
                squaresSet.add(new Point2D.Double(square.x + squareSize * 4, square.y + squareSize * 3));

                squaresSet.add(new Point2D.Double(square.x, square.y + squareSize * 4));
                squaresSet.add(new Point2D.Double(square.x + squareSize, square.y + squareSize * 4));
                squaresSet.add(new Point2D.Double(square.x + squareSize * 2, square.y + squareSize * 4));
                squaresSet.add(new Point2D.Double(square.x + squareSize * 3, square.y + squareSize * 4));
                squaresSet.add(new Point2D.Double(square.x + squareSize * 4, square.y + squareSize * 4));

                if(true) {
//                    newSquaresP.add(squaresSet.get(0));
                    newSquaresP.add(squaresSet.get(1));
//                    newSquaresP.add(squaresSet.get(2));
                    newSquaresP.add(squaresSet.get(3));
//                    newSquaresP.add(squaresSet.get(4));
                    newSquaresP.add(squaresSet.get(5));
                    newSquaresP.add(squaresSet.get(7));
                    newSquaresP.add(squaresSet.get(9));

//                    newSquaresP.add(squaresSet.get(10));
                    newSquaresP.add(squaresSet.get(11));
//                    newSquaresP.add(squaresSet.get(12));
                    newSquaresP.add(squaresSet.get(13));
//                    newSquaresP.add(squaresSet.get(14));

                    newSquaresP.add(squaresSet.get(15));
                    newSquaresP.add(squaresSet.get(17));
                    newSquaresP.add(squaresSet.get(19));
//                    newSquaresP.add(squaresSet.get(20));
                    newSquaresP.add(squaresSet.get(21));
//                    newSquaresP.add(squaresSet.get(22));
                    newSquaresP.add(squaresSet.get(23));
//                    newSquaresP.add(squaresSet.get(24));

                } else {
                    newSquaresP.add(squaresSet.get(0));
                    newSquaresP.add(squaresSet.get(2));
                    newSquaresP.add(squaresSet.get(3));
                    newSquaresP.add(squaresSet.get(4));
                    newSquaresP.add(squaresSet.get(5));
                    newSquaresP.add(squaresSet.get(7));
                    newSquaresP.add(squaresSet.get(10));
                    newSquaresP.add(squaresSet.get(11));
                    newSquaresP.add(squaresSet.get(12));
                    newSquaresP.add(squaresSet.get(13));
                    newSquaresP.add(squaresSet.get(14));
                    newSquaresP.add(squaresSet.get(17));
//                    newSquaresP.add(squaresSet.get(19));
                    newSquaresP.add(squaresSet.get(20));
                    newSquaresP.add(squaresSet.get(21));
                    newSquaresP.add(squaresSet.get(22));
//                    newSquaresP.add(squaresSet.get(24));
                }

                for (int k = 0; k < 12; k++) {

//                    newSquaresP.add(squaresSet.get(k));
//                    newSquaresP.add(squaresSet.remove(mc.rand.nextInt(squaresSet.size())));
                    mc.cc.changeColor();
                    squaresColor.add(new Color(
                            mc.cc.hsbColor.getRed(),
                            mc.cc.hsbColor.getGreen(),
                            mc.cc.hsbColor.getBlue()
                    ));
                }
            }
            squaresP = newSquaresP;
        }
    }

    @Override
    public void update() {
//        iterate();
        if(--iterationsCounter > 0) { iterate(); }
    }
}
