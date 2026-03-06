package MainClasses;

import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;

public class ColorsClass {

    private boolean increaseRGB;
    private int rgbIncr;
    public float hsbHoeValue, hsbHoeValue2, hsbHoeStep;

    public Color violet;
    public Color hsbColor;
    public Color hsbColor2;

    private ArrayList<Integer> rgbOrder;
    private ArrayList<Integer> rgb;

    public ArrayList<ArrayList<Color>> allPallettes;
    public ArrayList<Color> randPallette;
    public ArrayList<Color> colors;
    public ArrayList<Color> brightColors;
    public ArrayList<Color> greyColors;
    public ArrayList<Color> mainColors;
    public ArrayList<Color> randColors;
    public ArrayList<Color> randGreyColors;
    public ArrayList<Color> randMainColors;
    public ArrayList<Color> randBrightColors;
    public ArrayList<Color> specificColors;
    public ArrayList<Color> hsbColors;

    private void init() {
        increaseRGB = true;
        rgbIncr = 10;
        hsbHoeValue = (float) mc.rand.nextDouble(0.2);
        hsbHoeValue2 = (float) (mc.rand.nextDouble(0.2) + 0.6);
        hsbHoeStep = 0.0001f;

        violet = new Color(150, 0, 250);

        rgbOrder = new ArrayList<>();
        rgb = new ArrayList<>();

        allPallettes = new ArrayList<>();

        colors = new ArrayList<>();
        brightColors = new ArrayList<>();
        greyColors = new ArrayList<>();
        mainColors = new ArrayList<>();
        randColors = new ArrayList<>();
        randGreyColors = new ArrayList<>();
        randMainColors = new ArrayList<>();
        randBrightColors = new ArrayList<>();
        specificColors = new ArrayList<>();
        hsbColors = new ArrayList<>();

        createPallette();

        randPallette = allPallettes.get(mc.rand.nextInt(allPallettes.size()));
    }

    private void create() {
        rgbOrder.add(0); rgbOrder.add(1); rgbOrder.add(2);

        rgb.add(mc.rand.nextInt(256));
        rgb.add(mc.rand.nextInt(256));
        rgb.add(mc.rand.nextInt(256));

        hsbColors.add(Color.red);

        mainColors.add(new Color(255, 0, 0)); // RED
        mainColors.add(new Color(0, 255, 0)); // GREEN
        mainColors.add(new Color(0, 150, 255)); // BLUE
        mainColors.add(new Color(255, 0, 255)); // PINK
        mainColors.add(new Color(0, 255, 255)); // CYAN
        mainColors.add(new Color(255, 255, 0)); // YELLOW
        mainColors.add(new Color(70, 0, 255)); // VIOLET
        mainColors.add(new Color(255, 136, 0, 255)); // ORANGE
        mainColors.add(new Color(0, 255, 157)); // BLUE-GREEN
        Collections.shuffle(mainColors);
    }

    public void addNewColors() {
        updateRGB();

        // list
        colors.add(new Color(rgb.get(0), rgb.get(1), rgb.get(2)));
        brightColors.add(new Color(rgb.get(0), rgb.get(1), rgb.get(2), 255));
        randColors.add(new Color(mc.rand.nextInt(256), mc.rand.nextInt(256), mc.rand.nextInt(256)));
        greyColors.add(new Color(rgb.getLast(), rgb.getLast(), rgb.getLast()));
        randGreyColors.add(new Color(randColors.getLast().getBlue(), randColors.getLast().getBlue(), randColors.getLast().getBlue()));
        randMainColors.add(mainColors.get(mc.rand.nextInt(mainColors.size())));
        randBrightColors.add(new Color(mc.rand.nextInt(256), mc.rand.nextInt(256), mc.rand.nextInt(256), 255));
//                specificColors.add(colorsPallettes.get(2).get(mp.rand.nextInt(colorsPallettes.get(2).size())));
        specificColors.add(randPallette.get(mc.rand.nextInt(randPallette.size())));
        hsbColors.add(Color.getHSBColor(hsbHoeValue, 1, 0.9f));
    }

    public void changeColor() {
        updateRGB();

        // item
        hsbColor = Color.getHSBColor(hsbHoeValue, 1, 0.9f);
        hsbColor2 = Color.getHSBColor(hsbHoeValue2, 1, 0.9f);
    }

    MainClass mc;
    public ColorsClass(MainClass mc) {
        this.mc = mc;
        init(); create();
    }

    public Color getRainbowColor(int value) {
        double h = (value & 0xFF) / 256.0 * 360.0; // 0..360 (360 exclusive)
        double s = 1.0;   // 100%
        double l = 0.5;   // 50%

        double c = (1.0 - Math.abs(2.0 * l - 1.0)) * s; // = 1.0 here
        double hp = h / 60.0;
        double x = c * (1.0 - Math.abs((hp % 2.0) - 1.0));
        double r1=0, g1=0, b1=0;

        if      (0 <= hp && hp < 1) { r1 = c; g1 = x; b1 = 0; }
        else if (1 <= hp && hp < 2) { r1 = x; g1 = c; b1 = 0; }
        else if (2 <= hp && hp < 3) { r1 = 0; g1 = c; b1 = x; }
        else if (3 <= hp && hp < 4) { r1 = 0; g1 = x; b1 = c; }
        else if (4 <= hp && hp < 5) { r1 = x; g1 = 0; b1 = c; }
        else                        { r1 = c; g1 = 0; b1 = x; } // 5..6

        double m = l - c / 2.0; // = 0.0 here (since c=1, l=0.5)
        int r = (int)Math.round(255.0 * (r1 + m));
        int g = (int)Math.round(255.0 * (g1 + m));
        int b = (int)Math.round(255.0 * (b1 + m));

        // clamp just in case
        r = Math.min(255, Math.max(0, r));
        g = Math.min(255, Math.max(0, g));
        b = Math.min(255, Math.max(0, b));

        return new Color(r, g, b);
    }

    private void updateRGB() {
        // updating custom RGB values
        if (increaseRGB) {
            if (rgb.get(rgbOrder.get(0)) + rgbIncr < 256) {
                rgb.set(rgbOrder.getFirst(), rgb.get(rgbOrder.getFirst()) + rgbIncr);
            } else if (rgb.get(rgbOrder.get(1)) + rgbIncr < 256) {
                rgb.set(rgbOrder.get(1), rgb.get(rgbOrder.get(1)) + rgbIncr);
            } else if (rgb.get(rgbOrder.get(2)) + rgbIncr < 256) {
                rgb.set(rgbOrder.get(2), rgb.get(rgbOrder.get(2)) + rgbIncr);
            } else {
                increaseRGB = false;
                Collections.shuffle(rgbOrder);
            }
        } else {
            if (rgb.get(rgbOrder.get(0)) - rgbIncr > 0) {
                rgb.set(rgbOrder.getFirst(), rgb.get(rgbOrder.getFirst()) - rgbIncr);
            } else if (rgb.get(rgbOrder.get(1)) - rgbIncr > 0) {
                rgb.set(rgbOrder.get(1), rgb.get(rgbOrder.get(1)) - rgbIncr);
            } else if (rgb.get(rgbOrder.get(2)) - rgbIncr > 0) {
                rgb.set(rgbOrder.get(2), rgb.get(rgbOrder.get(2)) - rgbIncr);
            } else {
                increaseRGB = true;
                Collections.shuffle(rgbOrder);
            }
        }

        // updating hsb value
        if(hsbHoeValue >= 1) { hsbHoeValue = 0; }
        if(hsbHoeValue2 >= 1) { hsbHoeValue2 = 0; }
        hsbHoeValue += hsbHoeStep;
        hsbHoeValue2 += hsbHoeStep;
    }

    public void setNewPallette() {
        randPallette = allPallettes.get(mc.rand.nextInt(allPallettes.size()));
    }

    private void createPallette() {
        // Pallette number #0
        // Colors: green, light green, dark green
        ArrayList<Color> pallette0 = new ArrayList<>();
        pallette0.add(Color.decode("#99DDC8"));
        pallette0.add(Color.decode("#95BF74"));
        pallette0.add(Color.decode("#659B5E"));
        pallette0.add(Color.decode("#556F44"));
        pallette0.add(Color.decode("#283F3B"));
        allPallettes.add(pallette0);

        // Pallette number #1
        // Colors: red, light red, dark red
        ArrayList<Color> pallette1 = new ArrayList<>();
        pallette1.add(Color.decode("#3A3335"));
        pallette1.add(Color.decode("#D81E5B"));
        pallette1.add(Color.decode("#F0544F"));
        pallette1.add(Color.decode("#FDF0D5"));
        pallette1.add(Color.decode("#C6D8D3"));
        allPallettes.add(pallette1);

        // Pallette number #2
        // Colors: cyan, light green, grey, blue-green, spring green.
        ArrayList<Color> pallette2 = new ArrayList<>();
        pallette2.add(Color.decode("#587291"));
        pallette2.add(Color.decode("#2F97C1"));
        pallette2.add(Color.decode("#1CCAD8"));
        pallette2.add(Color.decode("#15E6CD"));
        pallette2.add(Color.decode("#0CF574"));
        allPallettes.add(pallette2);
    }
}
