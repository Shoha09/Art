package Gallery;

import MainClasses.Art;
import MainClasses.MainClass;

import java.awt.*;
import java.util.ArrayList;

public class ExperimentalClass extends Art {

    int timerDelay = 1000;

    int numerator = 1;
    int denominator = 1;
    int sum = 0;

    @Override
    public void init() {
        mc.timer.setDelay(timerDelay);
    }

    @Override
    public void create() {

    }

    @Override
    public void update() {
        for (int i = 0; i < 1; i++) {
            System.out.println(sum);
            sum += numerator / denominator;
            denominator++;
        }
    }

    @Override
    public void draw(Graphics2D g2) {
        g2.setStroke(new BasicStroke(1));
        g2.setColor(Color.white);

//        g2.setFont(new Font("Arial Black", Font.PLAIN, 15));
//        g2.drawString("xAxes: " + xAxes, 20, 30);
//        g2.drawString("yAxes: " + yAxes, 20, 50);
    }

    public ExperimentalClass(MainClass lc) { super(lc); }
}
