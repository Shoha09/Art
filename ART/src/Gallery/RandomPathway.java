package Gallery;

import MainClasses.Art;
import MainClasses.MainClass;

import java.awt.*;
import java.util.ArrayList;

public class RandomPathway extends Art {
    int boxWidth, boxHeight;
    int trailSize;
    int offset;

    Point boxP;
    Point deathTouchP;

    char direction;
    String availableDirections;
    String allPossibleDirections;

    ArrayList<Point> pathway;
    ArrayList<Point> deathTouchPs;
    ArrayList<Point> rectLinesPs;

    @Override
    public void init() {
        boxWidth = 10;
        boxHeight = 10;
        trailSize = 1;
        offset = 1;

        boxP = new Point(mc.scp.x - boxWidth / 2, mc.scp.y - boxHeight / 2);

        availableDirections = "udrl";
        allPossibleDirections = "udrlxyzw";
        direction = availableDirections.charAt(mc.rand.nextInt(4));

        pathway = new ArrayList<>();
        deathTouchPs = new ArrayList<>();
        rectLinesPs = new ArrayList<>();
    }

    @Override
    public void create() {
        updateBorders();

        pathway.add(new Point(
           rectLinesPs.get(mc.rand.nextInt(rectLinesPs.size())).x,
           rectLinesPs.get(mc.rand.nextInt(rectLinesPs.size())).y
        ));
    }

    private void updateBorders() {
        boxWidth += 20;
        boxHeight += 10;
        boxP = new Point(mc.scp.x - boxWidth / 2, mc.scp.y - boxHeight / 2);

        rectLinesPs.clear();
        deathTouchPs.clear();
        pathway.add(deathTouchP);
        mc.cc.addNewColors();

        for (int i = 0; i < boxWidth; i += offset) {
            rectLinesPs.add(new Point(boxP.x + i, boxP.y));
            rectLinesPs.add(new Point(boxP.x + i, boxP.y + boxHeight));
        }
        for (int i = 0; i < boxHeight; i += offset) {
            rectLinesPs.add(new Point(boxP.x, boxP.y + i));
            rectLinesPs.add(new Point(boxP.x + boxWidth, boxP.y + i));
        }

        deathTouchP = rectLinesPs.get(mc.rand.nextInt(rectLinesPs.size()));
        deathTouchPs.add(deathTouchP);
    }

    boolean testBool = true;
    @Override
    public void draw(Graphics2D g2) {
//        if (testBool) { init(); testBool = false; }

        for (int i = 0; i < 100; i++) {
            update();
        }

        g2.setColor(Color.white);
        g2.drawRect(boxP.x, boxP.y, boxWidth, boxHeight);
        for (int i = 0; i < pathway.size(); i++) {
            g2.setColor(mc.cc.colors.get(i));
//            g2.setColor(lc.cc.colors.get(lc.cc.colors.size() - i - 1));
            g2.fillRect(pathway.get(i).x, pathway.get(i).y, trailSize, trailSize);
        }

//        g2.setColor(Color.gray);
//        for (int i = 0; i < deathTouchPs.size(); i++) {
//            g2.fillRect(deathTouchPs.get(i).x, deathTouchPs.get(i).y, trailSize, trailSize);
//        }
    }

    @Override
    public void update() {
        // apply new point
        deathTouchP = updatedPoint(direction);

        // keep randTrialP away from out of border
        if(deathTouchP.x > boxP.x + boxWidth) { deathTouchP = new Point(deathTouchP.x - trailSize, deathTouchP.y); }
        if(deathTouchP.x < boxP.x) { deathTouchP = new Point(deathTouchP.x + trailSize, deathTouchP.y); }
        if(deathTouchP.y > boxP.y + boxHeight) { deathTouchP = new Point(deathTouchP.x, deathTouchP.y - trailSize); }
        if(deathTouchP.y < boxP.y) { deathTouchP = new Point(deathTouchP.x, deathTouchP.y + trailSize); }

        // check if randTrialP collided deathTouch
        while(deathTouchPs.contains(deathTouchP)) {
            direction = availableDirections.charAt(mc.rand.nextInt(4));
            deathTouchP = updatedPoint(direction);
            if(
                    updatedPoint(direction).x < boxP.x + boxWidth &&
                            updatedPoint(direction).x > boxP.x &&
                            updatedPoint(direction).y < boxP.y + boxHeight &&
                            updatedPoint(direction).y > boxP.y
            )  { deathTouchP = updatedPoint(direction); }
        }

        // check if randTrialP touched pathway
        if(
                pathway.contains(updatedPoint('r')) ||
                pathway.contains(updatedPoint('l')) ||
                pathway.contains(updatedPoint('d')) ||
                pathway.contains(updatedPoint('u')) ||
                pathway.contains(updatedPoint('z')) ||
                pathway.contains(updatedPoint('x')) ||
                pathway.contains(updatedPoint('w')) ||
                pathway.contains(updatedPoint('y'))
        ) {
            updateBorders();
            return;
        }

        deathTouchPs.add(deathTouchP);
        direction = availableDirections.charAt(mc.rand.nextInt(4));
    }

    private Point updatedPoint(char inpDirection) {
        switch (inpDirection) {
            case 'u': return new Point(deathTouchP.x, deathTouchP.y - offset);
            case 'd': return new Point(deathTouchP.x, deathTouchP.y + offset);
            case 'l': return new Point(deathTouchP.x - offset, deathTouchP.y);
            case 'r': return new Point(deathTouchP.x + offset, deathTouchP.y);
            case 'z': return new Point(deathTouchP.x + offset, deathTouchP.y + offset);
            case 'x': return new Point(deathTouchP.x + offset, deathTouchP.y - offset);
            case 'w': return new Point(deathTouchP.x - offset, deathTouchP.y + offset);
            case 'y': return new Point(deathTouchP.x - offset, deathTouchP.y - offset);
            default: return new Point(0, 0);
        }
    }

    public RandomPathway(MainClass lc) {
        super(lc);
    }
}

// check if this point already exists
//        while(true) {
//            if(!pathway.contains(updatePath(direction))) {
//                trailP = updatePath(direction);
//                break;
//            } else {
//                direction = "udrl".charAt(lc.rand.nextInt(4));
//            }
//
//            if(
//                    pathway.contains(updatePath('r')) &&
//                    pathway.contains(updatePath('l')) &&
//                    pathway.contains(updatePath('u')) &&
//                    pathway.contains(updatePath('d'))
//            ) {
//                trailP = new Point(lc.rand.nextInt(boxWidth) + boxP.x, lc.rand.nextInt(boxHeight) + boxP.y);
//                break;
//            };
//        }
