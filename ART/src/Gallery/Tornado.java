package Gallery;
import MainClasses.*;


import java.awt.*;
import java.util.ArrayList;

public class Tornado extends Art {

    int screenCenterX;
    int screenCenterY;

    int sizeInc = -1;
    int minSize = 1, maxSize = 150;

    Point p = new Point();
    double radius = 0, radiusStep = 1;
    double angle = 0, angleStep = 2;

    int maxRadius = 100;
    int maxVelX = 50;
    int maxVelY = 50;

    int xVel = 3, yVel = 1;
    int ovalSize = minSize;
    int checkingCollisionCount = 40;

    // lists
    ArrayList<Point> points = new ArrayList<>();
    ArrayList<Integer> ovalsSize = new ArrayList<>();

    public void create(){
        screenCenterX = mc.rand.nextInt(mc.screenWidth);
        screenCenterY = mc.rand.nextInt(mc.screenHeight);
        p.setLocation(screenCenterX, screenCenterY);
       // points.add(p);
    }

    public Tornado(MainClass lc) {
        super(lc);
    }

    @Override
    public void init() {

    }

    private void spin() {
        checkCollision();
        controlScope();

        double radians = Math.toRadians(angle);

        // rotation && movement
        p.x = (int) (radius * Math.cos(radians)) + screenCenterX;
        p.y = (int) (radius * Math.sin(radians)) + screenCenterY;
        radius += radiusStep;
        angle += angleStep;
        points.add(new Point(p));
        mc.cc.addNewColors();

        System.out.println("rad:" + radius);
        System.out.println("ang:" + angle);
    }

    private void controlScope() {
        double posRadius = radius < 0 ? radius * -1 : radius; // converting radius to positive

        screenCenterX += xVel;
        screenCenterY += yVel;

        if(ovalSize == minSize || ovalSize == maxSize) { sizeInc *= -1; }
        ovalSize += sizeInc;
        ovalsSize.add(ovalSize);
    }

    private void checkCollision() {
        if(checkingCollisionCount != 40) { checkingCollisionCount++; }
        else if (p.x + ovalSize + xVel >= mc.screenWidth || p.x - xVel <= 0 ||
                p.y + ovalSize + yVel >= mc.screenHeight || p.y - yVel <= 0) {
            radiusStep *= -1;
            angleStep *= -1;
            checkingCollisionCount = 0;
            xVel = p.x + ovalSize + xVel > mc.screenWidth || p.x - xVel < 0 ? xVel * -1 : xVel;
            yVel = p.y + ovalSize + yVel > mc.screenHeight || p.y - yVel < 0 ? yVel * -1 : yVel;
        }
    }

    public void draw(Graphics2D g2) {
        spin();

        for (int i = 0; i < points.size() - 1; i++) {
//            g2.setColor(mp.cc.colors.get(i));
            g2.setColor(mc.cc.colors.get(mc.cc.colors.size() - i - 1));
            g2.fillRect(points.get(i).x, points.get(i).y, ovalsSize.get(i), ovalsSize.get(i));
//            g2.drawLine(points.get(i).x, points.get(i).y, points.get(i + 1).x, points.get(i + 1).y);
        }

        g2.setColor(Color.white);
        g2.setFont(new Font("stencil", Font.PLAIN, 30));
        g2.drawString("oval size: " + ovalSize, 10, 25);
        g2.drawString("max radius: " + maxRadius, 10, 65);
    }

    @Override
    public void update() {

    }
}
