package Gallery;
import MainClasses.*;

import java.awt.*;
import java.awt.geom.Line2D;
import java.util.ArrayList;
import java.util.Collections;

public class RandRoad extends Art {

    // other
    double screenCenterX, screenCenterY;

    // line
    ArrayList<Line2D> linesPath;
    ArrayList<Integer> linesStroke;
    Line2D startingLineP;
    double lineLength;
    double lineMinLength, lineMaxLength;
    double lineStep;

    // direction
    String direction;
    int rightSum, leftSum, upSum, downSum;
    int rightUpSum, rightDownSum, leftUpSum, leftDownSum;

    String[] allDirs;
    String[] horAndVerDirs;
    String[] diagonalDirs;
    String[] usableDirs;

    String[] dirsNameData;
    int[] dirsSumData;
    Color[] dirsColorData;

    public void init() {
        // other
        screenCenterX = (double) mc.screenWidth / 2;
        screenCenterY = (double) mc.screenHeight / 2;

        // line
        lineMinLength = 1; lineMaxLength = 100;
        lineLength = (lineMaxLength - lineMinLength) / 2; // setting mid length
        lineStep = 0.5;
        startingLineP = new Line2D.Double(screenCenterX, screenCenterY, screenCenterX, screenCenterY);

        linesPath = new ArrayList<>(); linesPath.add(startingLineP);
        linesStroke = new ArrayList<>(); linesStroke.add(1);


        // direction
        rightSum = 0; leftSum = 0; upSum = 0; downSum = 0;
        rightUpSum = 0; rightDownSum = 0; leftUpSum = 0; leftDownSum = 0;

        allDirs = new String[]{"r", "l", "u", "d", "ru", "rd", "lu", "ld"};
        horAndVerDirs = new String[]{"r", "l", "u", "d"};
        diagonalDirs = new String[]{"ru", "rd", "lu", "ld"};

        usableDirs = allDirs;
//        usableDirs = horAndVerDirs;
//        usableDirs = diagonalDirs;

        dirsNameData = new String[]{"Right", "Left", "Up", "Down", "RightUp", "RightDown", "LeftUp", "LeftDown"};
        dirsSumData = new int[]{0, 0, 0, 0, 0, 0, 0, 0};
        dirsColorData = new Color[]{Color.white, Color.white, Color.white, Color.white, Color.white, Color.white, Color.white, Color.white};
    }

    @Override
    public void create() {

    }

    public RandRoad(MainClass lc) {
        super(lc);
    }

    public void draw(Graphics2D g2) {
        logic();

        g2.setStroke(new BasicStroke(3));
        for(int i = 0; i < linesPath.size(); i++) {
//            g2.setStroke(new BasicStroke(linesStroke.get(i) / 8));
//            g2.setStroke(new BasicStroke(linesStroke.getLast()));
            g2.setColor(mc.cc.colors.get(mc.cc.colors.size() - i - 1));
            g2.draw(linesPath.get(i));
        }

        g2.drawLine((int) linesPath.getLast().getX2(), (int) linesPath.getLast().getY2(),
                (int) linesPath.getLast().getX2(), (int) linesPath.getLast().getY2() + 3000);
        g2.drawLine((int) linesPath.getLast().getX2(), (int) linesPath.getLast().getY2(),
                (int) linesPath.getLast().getX2(), (int) linesPath.getLast().getY2() - 3000);
        g2.drawLine((int) linesPath.getLast().getX2(), (int) linesPath.getLast().getY2(),
                (int) linesPath.getLast().getX2() + 3000,(int) linesPath.getLast().getY2());
        g2.drawLine((int) linesPath.getLast().getX2(), (int) linesPath.getLast().getY2(),
                (int) linesPath.getLast().getX2() - 3000, (int) linesPath.getLast().getY2());

//        g2.setFont(new Font("Arial Black", Font.PLAIN, 30));
//        g2.setColor(Color.white);
//        for (int i = 0, y = 30; i < allDirs.length; i++) {
//            g2.setColor(dirsColorData[i]);
//            g2.drawString(dirsNameData[i] + " Sum: " + dirsSumData[i], g2.getFont().getSize(), y * (i + 1));
//            g2.drawString("Line Length " + lineLength, 30, mp.screenHeight - g2.getFont().getSize());
//        }
    }

    @Override
    public void update() {

    }

    public void addLine() {
        switch (direction) { // ADDING TO LINES WITH CURRENT DIRECTION
            case "r":
                linesPath.add(new Line2D.Double(linesPath.getLast().getX2(),
                        linesPath.getLast().getY2(),
                        linesPath.getLast().getX2() + lineLength,
                        linesPath.getLast().getY2()));
                dirsSumData[0] = ++rightSum; break;
            case "l":
                linesPath.add(new Line2D.Double(linesPath.getLast().getX2(),
                        linesPath.getLast().getY2(),
                        linesPath.getLast().getX2() - lineLength,
                        linesPath.getLast().getY2()));
                dirsSumData[1] = ++leftSum; break;
            case "u":
                linesPath.add(new Line2D.Double(linesPath.getLast().getX2(),
                        linesPath.getLast().getY2(),
                        linesPath.getLast().getX2(),
                        linesPath.getLast().getY2() - lineLength));
                dirsSumData[2] = ++upSum; break;
            case "d":
                linesPath.add(new Line2D.Double(linesPath.getLast().getX2(),
                        linesPath.getLast().getY2(),
                        linesPath.getLast().getX2(),
                        linesPath.getLast().getY2() + lineLength));
                dirsSumData[3] = ++downSum; break;
            case "ru":
                linesPath.add(new Line2D.Double(linesPath.getLast().getX2(),
                        linesPath.getLast().getY2(),
                        linesPath.getLast().getX2() + lineLength,
                        linesPath.getLast().getY2() - lineLength));
                dirsSumData[4] = ++rightUpSum; break;
            case "rd":
                linesPath.add(new Line2D.Double(linesPath.getLast().getX2(),
                        linesPath.getLast().getY2(),
                        linesPath.getLast().getX2() + lineLength,
                        linesPath.getLast().getY2() + lineLength));
                dirsSumData[5] = ++rightDownSum; break;
            case "lu":
                linesPath.add(new Line2D.Double(linesPath.getLast().getX2(),
                        linesPath.getLast().getY2(),
                        linesPath.getLast().getX2() - lineLength,
                        linesPath.getLast().getY2() - lineLength));
                dirsSumData[6] = ++leftUpSum; break;
            case "ld":
                linesPath.add(new Line2D.Double(linesPath.getLast().getX2(),
                        linesPath.getLast().getY2(),
                        linesPath.getLast().getX2() - lineLength,
                        linesPath.getLast().getY2() + lineLength));
                dirsSumData[7] = ++leftDownSum; break;
        }
    }

    public void logic() {
        // REVERSING VALUE OF STEP IF IT'S OUT OF BOUNDS
        if(lineLength <= lineMinLength || lineLength >= lineMaxLength) {
            lineStep *= -1;
            Collections.reverse(mc.cc.colors);
        }

        // SETTING NEW RANDOM DIRECTION TO THE PATH
        direction = usableDirs[mc.rand.nextInt(usableDirs.length)];

        // CONTROLLING HORIZONTAL && VERTICAL BOUNDS COLLISION
        if(linesPath.getLast().getX2() < 0 && linesPath.getLast().getY2() > 0 && linesPath.getLast().getY2() < mc.screenHeight)
        { direction = "r"; }
        if(linesPath.getLast().getX2() > mc.screenWidth && linesPath.getLast().getY2() > 0 && linesPath.getLast().getY2() < mc.screenHeight)
        { direction = "l"; }
        if(linesPath.getLast().getY2() < 0 && linesPath.getLast().getX2() > 0 && linesPath.getLast().getX2() < mc.screenWidth)
        { direction = "d"; }
        if(linesPath.getLast().getY2() > mc.screenHeight && linesPath.getLast().getX2() > 0 && linesPath.getLast().getX2() < mc.screenWidth)
        { direction = "u"; }

        // CONTROLLING DIAGONAL BOUNDS COLLISION
        if(linesPath.getLast().getX2() < 0 && linesPath.getLast().getY2() < 0)
        { direction = "rd"; }
        if(linesPath.getLast().getX2() > mc.screenWidth && linesPath.getLast().getY2() < 0)
        { direction = "ld"; }
        if(linesPath.getLast().getX2() < 0 && linesPath.getLast().getY2() > mc.screenHeight)
        { direction = "ru"; }
        if(linesPath.getLast().getX2() > mc.screenWidth && linesPath.getLast().getY2() > mc.screenHeight)
        { direction = "lu"; }

        // CHANGING DATA COLOR BY SIZE

        for (int i = 0; i < dirsColorData.length; i++) { dirsColorData[i] = Color.white; }
        int minSumIndex = 0, maxSumIndex = 0, midSumIndex = 0;
        for (int j = 0; j < dirsSumData.length - 1; j++) {
            if(dirsSumData[maxSumIndex] < dirsSumData[j + 1]) { maxSumIndex = j + 1; }
            if(dirsSumData[midSumIndex] > dirsSumData[j + 1]) { minSumIndex = j + 1; }
        }
        dirsColorData[minSumIndex] = Color.yellow;
        dirsColorData[maxSumIndex] = Color.cyan;

        lineLength += lineStep;
        linesStroke.add((int) lineLength);
        mc.cc.addNewColors();
        addLine();
    }
}



























//        g2.setColor(Color.WHITE);
//        g2.setFont(new Font("IMPACT", Font.PLAIN, 20));
//
//        g2.drawString("LINES SUM: " + lines.size(), 20, 20 + g2.getFont().getSize());
//        g2.drawString("LINE LENGTH: " + lineLength, 20, 20 + g2.getFont().getSize() * 2);
//        g2.drawString("INCREASER: " + lineIncrease, 20, 20 + g2.getFont().getSize() * 3);
//        g2.drawString("CURRENT DIR: " + direction, 20, 20 + g2.getFont().getSize() * 4);
//
//        g2.drawString("D SUM: " + downSum, 20, mp.screenHeight - g2.getFont().getSize());
//        g2.drawString("U SUM: " + upSum, 20, mp.screenHeight - g2.getFont().getSize() * 2);
//        g2.drawString("L SUM: " + leftSum, 20, mp.screenHeight - g2.getFont().getSize() * 3);
//        g2.drawString("R SUM: " + rightSum, 20, mp.screenHeight - g2.getFont().getSize() * 4);
