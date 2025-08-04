import biuoop.GUI;
import biuoop.Sleeper;
import biuoop.DrawSurface;

/**
 * This class represents the animation of multiple bouncing balls sized as
 * defined as arguments in the cli.
 */
public class MultipleBouncingBallsAnimation {

    static final int GUI_WIDTH = 800;
    static final int GUI_HEIGHT = 600;
    static final int SLEEP_TIME = 50;

    static final float SATURATION = 0.9f;
    static final float BRIGHTNESS = 0.9f;

    static final int BIG_BALL_SIZE = 50;
    static final int SIZE_CAP = 75;
    static final int MIN_BALL_SIZE = 2;

    /**
     * static Method in order to run the animation on a given array of balls.
     *
     * @param balls the array of balls to animate
     */
    public static void drawAnimation(Ball[] balls) {
        // create the GUI basics
        GUI gui = new GUI("Bouncing Ball Animation", GUI_WIDTH, GUI_HEIGHT);
        Sleeper sleeper = new Sleeper();

        // now create the animation loop
        while (true) {
            DrawSurface d = gui.getDrawSurface();
            MultipleBouncingBallsAnimation.checkAllCollision(balls);
            for (Ball ball : balls) {
                ball.moveOneStep(GUI_WIDTH, GUI_HEIGHT);
                ball.drawOn(d);
            }
            gui.show(d);
            sleeper.sleepFor(SLEEP_TIME); // wait for 50 milliseconds.
        }
    }

    /**
     * Check if any two balls are colliding and set their velocities accordingly.
     *
     * @param balls the array of balls to check against
     */
    private static void checkAllCollision(Ball[] balls) {
        for (int i = 0; i < balls.length; i++) {
            for (int j = i + 1; j < balls.length; j++) {
                if (balls[i].isColliding(balls[j])) {
                    balls[i].setVelocity(balls[i].getBounceVelocity(balls[j]));
                    balls[j].setVelocity(balls[j].getBounceVelocity(balls[i]));
                }
            }
        }
    }

    /**
     * The main method to run the animation of multiple bouncing balls given in the
     * cli.
     *
     * @param args Command-line arguments.
     */
    public static void main(String[] args) {
        // first process the command line arguments into an array of balls
        if (args.length == 0) {
            System.out.println("Requires At Least One Size Argument");
            System.exit(1);
        }
        // edge case for running via ant with no args
        if ("${args}".equals(args[0])) {
            System.out.println("Requires At Least One Size Argument");
            System.exit(1);
        }

        // create the array of balls and spawn them in random positions
        Ball[] balls = new Ball[args.length];
        for (int i = 0; i < args.length; i++) {
            // create Ball with random color and starting position
            int size = 0;
            // catch any non int input
            try {
                size = Integer.parseInt(args[i]);
            } catch (Exception e) {
                System.err.println("Requires Integer Argument(s)");
                System.exit(1);
            }
            // if size is greater than limiter, set it to the limiter
            size = size > SIZE_CAP ? SIZE_CAP : size;
            // if size is smaller than minimum, set it to the minimum
            size = size < MIN_BALL_SIZE ? MIN_BALL_SIZE : size;

            int x = (int) (Math.random() * GUI_WIDTH);
            int y = (int) (Math.random() * GUI_HEIGHT);

            for (int j = 0; j < i; j++) {
                // check if the ball collides with any of the balls up to it in the array
                if (balls[j].wouldCollide(x, y, size)) {
                    // if so, set the new position to be a random one
                    x = (int) (Math.random() * GUI_WIDTH);
                    y = (int) (Math.random() * GUI_HEIGHT);
                    // reset to beginning of loop/array to check all previous balls again
                    j = -1;
                }
            }

            // create the Ball instance in array with random color
            float randHue = (float) Math.random();
            balls[i] = new Ball(x, y, size, java.awt.Color.getHSBColor(randHue, SATURATION, BRIGHTNESS));
            // Now set the random, curved, velocity
            double angle = Math.random() * 360;
            // set the speed gradient equation as: 25-6*log(x+1) or 1 if bigger than 50
            double speed = (size >= BIG_BALL_SIZE) ? 1 : 25 - 6 * Math.log(size + 1);
            balls[i].setVelocity(Velocity.fromAngleAndSpeed(angle, speed));
        }

        // call the drawAnimation method to start the animation
        MultipleBouncingBallsAnimation.drawAnimation(balls);
    }
}
