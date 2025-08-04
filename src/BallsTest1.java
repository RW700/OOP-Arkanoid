import biuoop.GUI;
import biuoop.DrawSurface;

/**
 * Balls basic test number 1.
 */
public class BallsTest1 {

    static final int WIDTH = 400;
    static final int HEIGHT = 400;

    /**
     * The main method initializes the GUI and draws balls on the surface.
     *
     * @param args command-line arguments (not used in this program)
     */
    public static void main(String[] args) {
        GUI gui = new GUI("Balls Test 1", WIDTH, HEIGHT);
        DrawSurface d = gui.getDrawSurface();

        Ball b1 = new Ball(100, 100, 30, java.awt.Color.RED);
        Ball b2 = new Ball(100, 150, 10, java.awt.Color.BLUE);
        Ball b3 = new Ball(80, 249, 50, java.awt.Color.GREEN);

        b1.drawOn(d);
        b2.drawOn(d);
        b3.drawOn(d);

        gui.show(d);
    }
}