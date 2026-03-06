package MainClasses;

import Gallery.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class MainClass extends JPanel implements ActionListener {

    // Variables
    public int screenWidth, screenHeight;
    public Point scp;

    // Classes
    public Random rand;
    public Timer timer;
    public ColorsClass cc;
    private Art currentArt;

    public MainClass(Dimension screenSize) {
        setBounds(0, 0, screenSize.width, screenSize.height);
        setFocusable(false);

        screenWidth = screenSize.width;
        screenHeight = screenSize.height;
        scp = new Point(screenWidth / 2, screenHeight / 2);

        rand = new Random();
        timer = new Timer(100, this);
        cc = new ColorsClass(this);

//        currentArt = new Chaos(this);
//        currentArt = new RandRoad(this);
//        currentArt = new BouncingMeshes(this);
//        currentArt = new Spiral(this);
//        currentArt = new DragonCurve(this);
//        currentArt = new Tornado(this);
//        currentArt = new Squares(this);
//        currentArt = new FractalTree(this);
//        currentArt = new Pendulums(this);
//        currentArt = new Chart(this);
//        currentArt = new Star(this);
//        currentArt = new Waves(this);
//        currentArt = new SolarSystem(this);
//        currentArt = new RisingCircles(this);
//        currentArt = new Sunlight(this);
//        currentArt = new Crankshaft(this);
//        currentArt = new CircleCollision(this);
//        currentArt = new UnreleasedMosaic(this);
//        currentArt = new CircularLines(this);
//        currentArt = new SierpinskiTriangle(this);

        currentArt = new ExperimentalClass(this);

//        currentArt = new PerlinNoise(this);
//        currentArt = new LightReflection(this);
//        currentArt = new RandomPathway(this);
//        currentArt = new DecreasingCircles(this);
//        currentArt = new MandelbrotSet(this);
//        currentArt = new KochSnowflake(this);
//        currentArt = new IncreasingRandShapes(this);
//        currentArt = new LineTransformer(this);
//        currentArt = new SquareFractal(this);
//        currentArt = new FloatingLines(this);
//        currentArt = new Earthquake(this);


        timer.start();
    }
    private void draw(Graphics2D g2) {
        g2.setColor(Color.black);
        g2.fillRect(0, 0, screenWidth, screenHeight);

        currentArt.draw(g2);
        currentArt.update();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponents(g);
        Graphics2D g2 = (Graphics2D) g;
        draw(g2);
    }

    @Override
    public void actionPerformed(ActionEvent e) { repaint(); }
}
