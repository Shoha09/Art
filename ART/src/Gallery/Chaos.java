package Gallery;
import MainClasses.*;

import java.awt.*;
import java.awt.geom.Line2D;
import java.util.ArrayList;

public class Chaos extends Art{

    // meshes settings
    int rectWidth;
    int rectHeight;
    int ovalSize;

    ArrayList<Line2D> lines;
    ArrayList<Oval> ovals;
    ArrayList<Rectangle> rects;

    public void init() {
        // meshes settings
        rectWidth = 60;
        rectHeight = 60;
        ovalSize = 60;

        lines = new ArrayList<>();
//        ovals = new ArrayList<>();
        rects = new ArrayList<>();
    }

    public void create() {

    }

    public Chaos(MainClass lc) {
        super(lc);
    }

    public void draw(Graphics2D g2) {
        for (int i = 0; i < 2; i++) { addNewMeshes(); } // loop to control speed
        // LOGIC

        //------------------------------------------------------

        // DRAW
        g2.setStroke(new BasicStroke(3));
        for (int i = 0; i < lines.size(); i++) {
            g2.setColor(mc.cc.colors.get(mc.cc.colors.size() - i - 1));

//            g2.drawLine((int) lines.get(i).getX1(), (int) lines.get(i).getY1(), (int) lines.get(i).getX2(), (int) lines.get(i).getY2());
//            g2.drawOval(ovals.get(i).x, ovals.get(i).y, ovals.get(i).width, ovals.get(i).height);
            g2.drawRect(rects.get(i).x, rects.get(i).y, rects.get(i).width, rects.get(i).height);
        }
    }

    @Override
    public void update() {

    }

    private void addNewMeshes() {
        // color
        mc.cc.addNewColors();

        // LINE
        double lineX1 = mc.rand.nextInt(mc.screenWidth);
        double lineY1 = mc.rand.nextInt(mc.screenHeight);
        double lineX2 = mc.rand.nextInt(mc.screenWidth);
        double lineY2 = mc.rand.nextInt(mc.screenHeight);
        lines.add(new Line2D.Double(lineX1, lineY1, lineX2, lineY2));

        // OVAL
        int ovalX = mc.rand.nextInt(mc.screenWidth);
        int ovalY = mc.rand.nextInt(mc.screenHeight);
        ovals.add(new Oval(ovalX, ovalY, mc.rand.nextInt(100), mc.rand.nextInt(100)));

        // RECT
        int rectX = mc.rand.nextInt(mc.screenWidth);
        int rectY = mc.rand.nextInt(mc.screenHeight);
        rects.add(new Rectangle(rectX, rectY, mc.rand.nextInt(100), mc.rand.nextInt(100)));
    }

    static class Oval {
        int x, y, width, height;
        public Oval(int x, int y, int width, int height) {
            this.x = x; this.y = y;
            this.width = width; this.height = height;
        }
    }
}