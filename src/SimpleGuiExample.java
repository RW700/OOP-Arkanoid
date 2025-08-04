import biuoop.GUI;
import biuoop.DrawSurface;

import java.util.Random;
import java.awt.Color;

/**
 * SimpleGuiExample demonstrates drawing random circles on a GUI window.
 */
public class SimpleGuiExample {

    /**
     * Draws 10 random circles on a GUI window.
     */
    public void drawRandomCircles() {
        Random rand = new Random(); // create a random-number generator
        // Create a window with the title "Random Circles Example"
        // which is 400 pixels wide and 300 pixels high.
        GUI gui = new GUI("Random Circles Example", 400, 300);
        DrawSurface d = gui.getDrawSurface();
        for (int i = 0; i < 10; ++i) {
            int x = rand.nextInt(400) + 1; // get integer in range 1-400
            int y = rand.nextInt(300) + 1; // get integer in range 1-300
            int r = 5 * (rand.nextInt(4) + 1); // get integer in 5,10,15,20
            d.setColor(Color.RED);
            d.fillCircle(x, y, r);
        }
        gui.show(d);
    }

    /**
     * The main method to run the SimpleGuiExample program.
     * It creates an instance of SimpleGuiExample and calls the drawRandomCircles
     * method.
     *
     * @param args command-line arguments (not used in this program)
     */
    public static void main(String[] args) {
        SimpleGuiExample example = new SimpleGuiExample();
        example.drawRandomCircles();
        biuoop.Sleeper sleeper = new biuoop.Sleeper();
        while (true) {
            sleeper.sleepFor(1000);
            example.drawRandomCircles();
        }
    }
}