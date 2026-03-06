package MainClasses;

import java.awt.*;

public abstract class Art {

    protected MainClass mc;
    public Art(MainClass mc) {
        this.mc = mc;
        init(); create();
    }

    public abstract void init();
    public abstract void create();
    public abstract void draw(Graphics2D g2);
    public abstract void update();
}
