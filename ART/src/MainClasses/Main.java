package MainClasses;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        JFrame myFrame = new JFrame("Art Gallery");
        myFrame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        myFrame.setUndecorated(true);
        myFrame.setResizable(false);
        myFrame.setVisible(true);
        myFrame.add(new MainClass(myFrame.getSize()));
        myFrame.revalidate();
//        myFrame.dispose();
    }
}

















































































//public class Main {
//
//    // CLASSES
//    private Art currentArt;
////    private MainClass fCanvas;
////    public ColorsClass cc;
//
//    // OTHER
//    public Random rand;
//
//    public int screenWidth, screenHeight;
//    public Point screenCenterP;
//
//    public Main() {
//
//        // ART CLASSES

//
//
//        // ADDITIONAL CLASSES
////        fCanvas = new MainClass(this);
////        new Thread(fCanvas).start();
//        //        cc = new ColorsClass(this);
//
//
//        // OTHER TOOLS
//        rand = new Random();
//    }
//
//    protected void update() {
////        do {
////            do {
////                Graphics2D g = (Graphics2D) getFC().bs.getDrawGraphics();
////                g.setColor(Color.BLACK);
////                g.fillRect(0, 0, getFC().getWidth(), getFC().getHeight());
////
////                g.setColor(Color.RED);
////                g.fillOval(100, 100, 100, 100);
////
////                g.dispose();
////            } while (getFC().bs.contentsRestored());
////
////            getFC().bs.show();
////        } while (getFC().bs.contentsLost());
//    }
//
////    public MainClass getFC() { return fCanvas; }
//
//    public static void main(String[] args) {
////        new Main();
//        MainClass fCanvas = new MainClass();
//        new Thread(fCanvas).start();
//    }
//}