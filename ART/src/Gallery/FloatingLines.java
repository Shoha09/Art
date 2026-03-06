package Gallery;

import MainClasses.Art;
import MainClasses.MainClass;

import java.awt.*;
import java.awt.geom.Line2D;
import java.awt.geom.Point2D;
import java.util.ArrayList;

public class FloatingLines extends Art {
    public FloatingLines(MainClass mc) {
        super(mc);
    }

    Point2D.Double p1, p2;
    Point2D.Double p1Dir, p2Dir;

    ArrayList<Line2D.Double> lines;

    double p1Vel, p2Vel;

    @Override
    public void init() {
        mc.timer.setDelay(1);
        mc.cc.hsbHoeStep = 0.001f;

        p1 = new Point2D.Double(mc.scp.x, mc.scp.y);
        p2 = new Point2D.Double(mc.scp.x, mc.scp.y);

        lines = new ArrayList<>();
    }

    @Override
    public void create() {

    }

    @Override
    public void draw(Graphics2D g2) {
        mc.cc.addNewColors();
        g2.setStroke(new BasicStroke(1));
        for (int i = 0; i < lines.size(); i++) {
            g2.setColor(mc.cc.hsbColors.get(mc.cc.hsbColors.size() - lines.size()));
            g2.draw(lines.get(i));
        }
//        g2.setColor(mc.cc.hsbColors.getLast());
//        g2.drawLine((int) p1.x, (int) p1.y, (int) p2.x, (int) p2.y);
    }

    @Override
    public void update() {
        mc.cc.addNewColors();

        p1Vel = 8;
        p2Vel = 8;

        double p1OffsetX = p1Vel, p1OffsetY = p1Vel;
        double p2OffsetX = p2Vel, p2OffsetY = p2Vel;

        int randNum = mc.rand.nextInt(3);
        if(randNum == 0) {p1OffsetX = -p1Vel;
        } else if(randNum == 2){p1OffsetX = 0;}
        randNum = mc.rand.nextInt(3);
        if(randNum == 0) {p1OffsetY = -p1Vel;
        } else if(randNum == 2){p1OffsetY = 0;}
        randNum = mc.rand.nextInt(3);
        if(randNum == 0) {p2OffsetX = -p2Vel;
        } else if(randNum == 2){p2OffsetX = 0;}
        randNum = mc.rand.nextInt(3);
        if(randNum == 0) {p2OffsetY = -p2Vel;
        } else if(randNum == 2){p2OffsetY = 0;}

        p1Dir = new Point2D.Double(p1OffsetX, p1OffsetY);
        p2Dir = new Point2D.Double(p2OffsetX, p2OffsetY);

        p1 = new Point2D.Double(p1.x + p1Dir.x, p1.y + p1Dir.y);
        p2 = new Point2D.Double(p2.x + p2Dir.x, p2.y + p2Dir.y);

        lines.add(new Line2D.Double(p1, p2));

        if(lines.size() > 50) { lines.removeFirst(); mc.cc.hsbColors.removeFirst(); }
    }
}
