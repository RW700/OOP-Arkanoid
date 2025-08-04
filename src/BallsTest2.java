import biuoop.GUI;
import biuoop.Sleeper;
import biuoop.DrawSurface;

/**
 * Balls basic test number 2.
 */
public class BallsTest2 {

    static final int WIDTH = 200;
    static final int HEIGHT = 200;
    static final int RADIUS = 30;
    static final int SLEEP_TIME = 50;

    private static void drawAnimation() {
        GUI gui = new GUI("Balls Test 2", WIDTH, HEIGHT);
        biuoop.Sleeper sleeper = new biuoop.Sleeper();
        java.util.Random rand = new java.util.Random();
        while (true) {
            DrawSurface d = gui.getDrawSurface();
            Ball ball = new Ball(rand.nextInt(WIDTH), rand.nextInt(HEIGHT), RADIUS, java.awt.Color.BLACK);
            ball.drawOn(d);
            gui.show(d);
            sleeper.sleepFor(SLEEP_TIME); // wait for 50 milliseconds.
        }
    }

    private static void drawAnimationV2(Point start, double dx, double dy) {
        GUI gui = new GUI("Balls Test 2 V2", WIDTH, HEIGHT);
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

    private static void drawAnimationV3(Point start, double speed, double angle) {
        GUI gui = new GUI("Balls Test 2 V3", WIDTH, HEIGHT);
        Sleeper sleeper = new Sleeper();
        Ball ball = new Ball((int) start.getX(), (int) start.getY(), RADIUS, java.awt.Color.BLACK);
        ball.setVelocity(Velocity.fromAngleAndSpeed(angle, speed));
        while (true) {
            ball.moveOneStep(WIDTH, HEIGHT);
            DrawSurface d = gui.getDrawSurface();
            ball.drawOn(d);
            gui.show(d);
            sleeper.sleepFor(SLEEP_TIME); // wait for 50 milliseconds.
        }
    }

    /**
     * The main method calls the various static method tests to start the animation.
     *
     * @param args command-line arguments (not used in this program)
     */
    public static void main(String[] args) {
        // Comment the non-desired tests to run
        BallsTest2.drawAnimation();
        BallsTest2.drawAnimationV2(new Point(20, 20), 1, 1);
        BallsTest2.drawAnimationV3(new Point(100, 100), 1, 180);
    }
}