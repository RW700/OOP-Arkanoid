import biuoop.DrawSurface;
import biuoop.GUI;
import biuoop.Sleeper;

/**
 * This class represents an animation of a single ball based on command line
 * ball information.
 */
public class BouncingBallAnimation {

    static final int WIDTH = 200;
    static final int HEIGHT = 200;
    static final int RADIUS = 30;
    static final int SLEEP_TIME = 50;

    private static void drawAnimation(Point start, double dx, double dy) {
        GUI gui = new GUI("Bouncing Ball Animation", WIDTH, HEIGHT);
        Sleeper sleeper = new Sleeper();
        Ball ball = new Ball((int) start.getX(), (int) start.getY(), RADIUS, java.awt.Color.BLACK);
        ball.setVelocity(dx, dy);
        while (true) {
            ball.moveOneStep(WIDTH, HEIGHT);
            DrawSurface d = gui.getDrawSurface();
            ball.drawOn(d);
            gui.show(d);
            sleeper.sleepFor(SLEEP_TIME); // wait for 50 milliseconds.
        }
    }

    /**
     * The main method to run the bouncing ball animation.
     *
     * @param args command-line arguments, must be in the order of x, y, dx, dy
     */
    public static void main(String[] args) {
        if (args.length != 4) {
            System.out.println("Requires Arguments: <x> <y> <dx> <dy>");
            System.exit(1);
        }
        // handles setting values based on cli arguments
        double x = 0, y = 0, dx = 0, dy = 0;
        // account for any error if non-double entered in cli
        try {
            x = Double.parseDouble(args[0]);
            y = Double.parseDouble(args[1]);
            dx = Double.parseDouble(args[2]);
            dy = Double.parseDouble(args[3]);
        } catch (Exception e) {
            System.out.println("Requires Numerical Arguments: <x> <y> <dx> <dy>");
            System.exit(1);
        }
        BouncingBallAnimation.drawAnimation(new Point(x, y), dx, dy);
    }
}
