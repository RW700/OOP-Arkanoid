import biuoop.GUI;
import biuoop.Sleeper;
import biuoop.DrawSurface;

/**
 * This class represents an animation of multiple bouncing balls sized as
 * defined as arguments in the cli, with random speeds and colors with behavior
 * working around a gray box and a yellow box.
 */
public class MultipleFramesBouncingBallsAnimation {

    static final int GUI_WIDTH = 800;
    static final int GUI_HEIGHT = 600;
    static final int SLEEP_TIME = 50;

    static final float SATURATION = 0.9f;
    static final float BRIGHTNESS = 0.9f;

    static final int GRAY_START = 50;
    static final int GRAY_SIZE = 450;
    static final int GRAY_END = GRAY_START + GRAY_SIZE;

    static final int YELLOW_START = 450;
    static final int YELLOW_SIZE = 150;
    static final int YELLOW_END = YELLOW_START + YELLOW_SIZE;

    static final int BIG_BALL_SIZE = 50;
    static final int SIZE_CAP = 60;
    static final int MIN_BALL_SIZE = 2;

    /**
     * static Method in order to run the animation on a given array of balls.
     *
     * @param balls the array of balls to animate
     */
    private static void drawAnimation(Ball[] balls) {
        // create the GUI basics
        GUI gui = new GUI("Bouncing Ball Animation", GUI_WIDTH, GUI_HEIGHT);
        Sleeper sleeper = new Sleeper();

        // now create the animation loop
        while (true) {
            DrawSurface d = gui.getDrawSurface();
            // draw the background Gray rectangle
            d.setColor(java.awt.Color.GRAY);
            d.fillRectangle(GRAY_START, GRAY_START, GRAY_SIZE, GRAY_SIZE);
            // handle any potential collisions and adjust velocities
            MultipleFramesBouncingBallsAnimation.checkAllCollision(balls);
            // loop through all the balls to move and draw them
            for (Ball ball : balls) {
                // method for checking if the ball changes box and adjusting velocity
                ball.checkGrayAreaChange();
                // checks if the ball steps into the yellow area and adjusts velocity
                ball.checkYellowCollision();
                // method to check if oversteps the GUI border and moves next step
                ball.moveOneStep(GUI_WIDTH, GUI_HEIGHT);
                ball.drawOn(d);
            }
            // draw the yellow rectangle over everything
            d.setColor(java.awt.Color.YELLOW);
            d.fillRectangle(YELLOW_START, YELLOW_START, YELLOW_SIZE, YELLOW_SIZE);
            // done with drawing everything, so show the surface
            gui.show(d);
            // wait for 50 milliseconds and run loop again
            sleeper.sleepFor(SLEEP_TIME);
        }

    }

    /**
     * Check if the given radius around the given coordinates touch the gray area.
     *
     * @param x      the x coordinate of the ball
     * @param y      the y coordinate of the ball
     * @param radius the radius of the ball
     * @return true if the ball is in the gray area, false otherwise
     */
    public static Boolean isInGrayArea(double x, double y, int radius) {

        double left = x - radius;
        double right = x + radius;
        double top = y - radius;
        double bottom = y + radius;
        double halfPoint = radius * Math.sqrt(2) / 2;

        /*
         * check if any of the perpendicular extremes or any 45 degree extreme of the
         * ball are in the gray area or if the center point is (accounting for if
         * radius is bigger than the area)
         * note: this may not account for extremely large ball which completely covers
         * the gray area but is not centered in it
         */
        Boolean leftInGray = (left >= GRAY_START && left <= GRAY_END)
                && y >= GRAY_START && y <= GRAY_END;
        Boolean rightInGray = (right >= GRAY_START && right <= GRAY_END)
                && y >= GRAY_START && y <= GRAY_END;
        Boolean topInGray = (x >= GRAY_START && x <= GRAY_END)
                && top >= GRAY_START && top <= GRAY_END;
        Boolean bottomInGray = (x >= GRAY_START && x <= GRAY_END)
                && bottom >= GRAY_START && bottom <= GRAY_END;
        Boolean centerInGray = (x >= GRAY_START && x <= GRAY_END
                && y >= GRAY_START && y <= GRAY_END);
        Boolean tRInGray = (x + halfPoint >= GRAY_START && x + halfPoint <= GRAY_END
                && y + halfPoint >= GRAY_START && y + halfPoint <= GRAY_END);
        Boolean tLInGray = (x - halfPoint >= GRAY_START && x - halfPoint <= GRAY_END
                && y + halfPoint >= GRAY_START && y + halfPoint <= GRAY_END);
        Boolean bLInGray = (x - halfPoint >= GRAY_START && x - halfPoint <= GRAY_END
                && y - halfPoint >= GRAY_START && y - halfPoint <= GRAY_END);
        Boolean bRInGray = (x + halfPoint >= GRAY_START && x + halfPoint <= GRAY_END
                && y - halfPoint >= GRAY_START && y - halfPoint <= GRAY_END);

        return (leftInGray || rightInGray || topInGray || bottomInGray
                || centerInGray || tRInGray || tLInGray || bLInGray || bRInGray);
    }

    /**
     * Check if the given radius around the given coordinates touch the yellow area.
     *
     * @param x      the x coordinate of the ball
     * @param y      the y coordinate of the ball
     * @param radius the radius of the ball
     *
     * @return true if the ball is in the yellow area, false otherwise
     */
    public static Boolean isInYellowArea(double x, double y, int radius) {
        double left = x - radius;
        double right = x + radius;
        double top = y - radius;
        double bottom = y + radius;
        double halfPoint = radius * Math.sqrt(2) / 2;

        /*
         * check if any of the perpendicular extremes or any 45 degree extreme of the
         * ball are in the yellow area or if the center point is (accounting for if
         * radius is bigger than the area)
         * note: may not account for extremely large ball which completely covers the
         * yellow area but is not centered in it
         */

        Boolean leftInYellow = (left >= YELLOW_START && left <= YELLOW_END)
                && y >= YELLOW_START && y <= YELLOW_END;
        Boolean rightInYellow = (right >= YELLOW_START && right <= YELLOW_END)
                && y >= YELLOW_START && y <= YELLOW_END;
        Boolean topInYellow = (x >= YELLOW_START && x <= YELLOW_END)
                && top >= YELLOW_START && top <= YELLOW_END;
        Boolean bottomInYellow = (x >= YELLOW_START && x <= YELLOW_END)
                && bottom >= YELLOW_START && bottom <= YELLOW_END;
        Boolean centerInYellow = (x >= YELLOW_START && x <= YELLOW_END
                && y >= YELLOW_START && y <= YELLOW_END);
        Boolean tRInYellow = (x + halfPoint >= YELLOW_START && x + halfPoint <= YELLOW_END
                && y + halfPoint >= YELLOW_START && y + halfPoint <= YELLOW_END);
        Boolean tLInYellow = (x - halfPoint >= YELLOW_START && x - halfPoint <= YELLOW_END
                && y + halfPoint >= YELLOW_START && y + halfPoint <= YELLOW_END);
        Boolean bLInYellow = (x - halfPoint >= YELLOW_START && x - halfPoint <= YELLOW_END
                && y - halfPoint >= YELLOW_START && y - halfPoint <= YELLOW_END);
        Boolean bRInYellow = (x + halfPoint >= YELLOW_START && x + halfPoint <= YELLOW_END
                && y - halfPoint >= YELLOW_START && y - halfPoint <= YELLOW_END);

        return (leftInYellow || rightInYellow || topInYellow || bottomInYellow
                || centerInYellow || tRInYellow || tLInYellow || bLInYellow || bRInYellow);

    }

    /**
     * Check if the given coordinates and radius extend over the GUI border.
     *
     * @param x      the x coordinate of the ball
     * @param y      the y coordinate of the ball
     * @param radius the radius of the ball
     *
     * @return true if the ball is too big for the area, false otherwise
     */
    public static Boolean isOverGUIBorder(double x, double y, int radius) {
        double left = x - radius;
        double right = x + radius;
        double top = y - radius;
        double bottom = y + radius;

        /*
         * check if the ball is out of bounds - for any point to be out, the extremity
         * must also be out, so:
         */
        return (left < 0 || right > GUI_WIDTH || top < 0 || bottom > GUI_HEIGHT);
    }

    /**
     * Check if any two balls are colliding and set their velocities accordingly.
     *
     * @param balls the array of balls to check against
     *
     */
    private static void checkAllCollision(Ball[] balls) {
        for (int i = 0; i < balls.length; i++) {
            for (int j = i + 1; j < balls.length; j++) {
                if (balls[i].isColliding(balls[j])) {
                    // check if the balls are colliding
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

        // create Ball array and spawn them in
        Ball[] balls = new Ball[args.length];
        for (int i = 0; i < args.length; i++) {
            // create Ball with random color and starting position
            int radius = 0;
            try {
                radius = Integer.parseInt(args[i]);
            } catch (Exception e) {
                System.out.println("Requires Integer Argument(s)");
                System.exit(1);
            }
            // if size is greater than limiter, set it to the limiter
            radius = radius > SIZE_CAP ? SIZE_CAP : radius;
            // if size is smaller than minimum, set it to the minimum
            radius = radius < MIN_BALL_SIZE ? MIN_BALL_SIZE : radius;

            // first half - set to inside the gray rectangle but not in yellow
            int x, y;
            if (i < args.length / 2) {
                // randomize location in gray area, skewed to avoid being half in
                x = ((int) (Math.random() * (GRAY_SIZE - 2 * radius))) + GRAY_START + radius;
                y = ((int) (Math.random() * (GRAY_SIZE - 2 * radius))) + GRAY_START + radius;
                // if in yellow area set to random location in gray area again
                while (MultipleFramesBouncingBallsAnimation.isInYellowArea(x, y, radius)) {
                    x = ((int) (Math.random() * (GRAY_SIZE - 2 * radius))) + GRAY_START + radius;
                    y = ((int) (Math.random() * (GRAY_SIZE - 2 * radius))) + GRAY_START + radius;
                }
            } else {
                // second half - set to randomly and keep trying if in either rectangle
                x = (int) (Math.random() * GUI_WIDTH);
                y = (int) (Math.random() * GUI_HEIGHT);
                while (MultipleFramesBouncingBallsAnimation.isInGrayArea(x, y, radius)
                        || MultipleFramesBouncingBallsAnimation.isInYellowArea(x, y, radius)
                        || MultipleFramesBouncingBallsAnimation.isOverGUIBorder(x, y, radius)) {
                    x = (int) (Math.random() * GUI_WIDTH);
                    y = (int) (Math.random() * GUI_HEIGHT);
                }
            }
            // create Ball object in array with random color
            float randHue = (float) Math.random();
            balls[i] = new Ball(x, y, radius, java.awt.Color.getHSBColor(randHue, SATURATION, BRIGHTNESS));
            // Now set the random, curved, velocity
            double angle = Math.random() * 360;
            // set the speed gradient equation as: 25-6*log(x+1) or 1 if bigger than 50
            double speed = (radius >= BIG_BALL_SIZE) ? 1 : 25 - 6 * Math.log(radius + 1);
            balls[i].setVelocity(Velocity.fromAngleAndSpeed(angle, speed));
        }

        // call the drawAnimation method to start the animation
        MultipleFramesBouncingBallsAnimation.drawAnimation(balls);
    }
}
