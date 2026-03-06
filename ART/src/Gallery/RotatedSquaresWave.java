package Gallery;

import MainClasses.Art;
import MainClasses.MainClass;

import java.awt.*;
import java.util.ArrayList;

public class RotatedSquaresWave extends Art {

    int factor = 3;

    double xAxes, yAxes;
    int squareL;
    int squaresCols, squaresRows;
    int squaresDist;
    Point startP;
    Point rectsSize;

    ArrayList<ArrayList<Integer>> rotationProb;
    ArrayList<ArrayList<Point>> squares;

    @Override
    public void init() {
        squareL = 50;
        squaresCols = 20; // X
        squaresRows = 10; // Y
        squaresDist = squareL / 3;

        xAxes = mc.scp.x - (squareL + squaresDist / 2) * squaresCols / 2;
        yAxes = mc.scp.y - (squareL + squaresDist / 2) * squaresRows / 2;
        startP = new Point((int) xAxes, (int) yAxes);
        rectsSize = new Point(squaresCols * (squareL + squaresDist) - 30, squaresRows * (squareL + squaresDist) - squareL);

        squares = new ArrayList<>();
        rotationProb = new ArrayList<>();

        mc.cc.hsbHoeStep = 0.003f;
        mc.timer.setDelay(10);
    }

    @Override
    public void create() {
        factor = 1;
        double yAxesCopy = yAxes;

        for (int i = 0; i < squaresCols; i++) {
            rotationProb.add(new ArrayList<>());
//            squares.add(new ArrayList<>());
            for (int j = 0; j < squaresRows; j++) {
                rotationProb.get(i).add(mc.rand.nextInt(factor) + 45);
                squares.add(addSquares(new Point((int) xAxes, (int) yAxes), i, j));
                mc.cc.addNewColors();
                yAxes += squareL + squaresDist;
            }
            factor += 90 / squaresCols;
            xAxes += squareL + squaresDist;
            yAxes = yAxesCopy;
        }
    }

    private ArrayList<Point> addSquares(Point p, int row, int col) {
        ArrayList<Point> square = new ArrayList<>();
        int degAng = rotationProb.get(row).get(col);
        for (int i = 0; i < 4; i++) {
            double radAngle = Math.toRadians(degAng);
            square.add(new Point((int) (Math.cos(radAngle) * squareL + p.x), (int) (Math.sin(radAngle) * squareL + p.y)));
            degAng += 90;
        }

        return square;
    }

    private void rotateSquares() {
        for (int i = 0; i < squares.size(); i++) {

        }
    }

    @Override
    public void update() {

    }

    @Override
    public void draw(Graphics2D g2) {
        g2.setStroke(new BasicStroke(1));
        g2.setColor(Color.white);
//        g2.fillRect(startP.x, startP.y, rectsSize.x, rectsSize.y);

        float stroke = 1f;
        double rgbValue = 255;
        int colsCounter = squaresCols;
        for (int i = 0; i < squares.size(); i++) {
            int[] xPoints = {squares.get(i).get(0).x, squares.get(i).get(1).x, squares.get(i).get(2).x, squares.get(i).get(3).x};
            int[] yPoints = {squares.get(i).get(0).y, squares.get(i).get(1).y, squares.get(i).get(2).y, squares.get(i).get(3).y};
            g2.setColor(mc.cc.hsbColors.get(i));
            g2.setColor(Color.white);
            g2.setColor(new Color((int) rgbValue, (int) rgbValue, (int) rgbValue));
            g2.setStroke(new BasicStroke(stroke));
            g2.drawPolygon(xPoints, yPoints, 4);

            if(i >= colsCounter) {
                stroke += 5.5f;
                rgbValue -= 255 / squaresCols * 2.35;
                colsCounter += squaresCols;
                System.out.println(rgbValue);
            }
        }

//        g2.setFont(new Font("Arial Black", Font.PLAIN, 15));
//        g2.drawString("xAxes: " + xAxes, 20, 30);
//        g2.drawString("yAxes: " + yAxes, 20, 50);
    }

    public RotatedSquaresWave(MainClass lc) { super(lc); }
}
