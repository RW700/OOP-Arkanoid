import biuoop.GUI;
import biuoop.Sleeper;

import biuoop.DrawSurface;
import game.core.GameEnvironment;
import game.objects.SpriteCollection;
import shapes.composites.Ball;
import game.objects.Block;
import shapes.dynamics.Velocity;
import shapes.primitives.Point;
import shapes.composites.Rectangle;

/**
 * Balls basic test number 1.
 */
public class TestEnvironment {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int SLEEP_TIME = 50;
    private static final float SATURATION = 0.9f;
    private static final float BRIGHTNESS = 0.9f;

    /**
     * static Method in order to run the animation on a given array of balls.
     *
     * @param balls            the array of balls to animate
     * @param spriteCollection the sprite collection to draw on
     */
    public static void drawAnimation(Ball[] balls, SpriteCollection spriteCollection) {
        // create the GUI basics
        GUI gui = new GUI("Bouncing Ball Animation", WIDTH, HEIGHT);
        Sleeper sleeper = new Sleeper();

        // now create the animation loop
        while (true) {
            DrawSurface d = gui.getDrawSurface();
            spriteCollection.notifyAllTimePassed();
            spriteCollection.drawAllOn(d);
            // for (Collidable coll : gameEnv.getCollidables()) {
            // coll.drawOn(d);
            // }
            // for (Ball ball : balls) {
            // ball.moveOneStep();
            // ball.drawOn(d);
            // }
            gui.show(d);
            sleeper.sleepFor(SLEEP_TIME); // wait for 50 milliseconds.
        }
    }

    /**
     * The main method initializes the GUI and draws balls on the surface.
     *
     * @param args command-line arguments (not used in this program)
     */
    public static void main(String[] args) {

        GameEnvironment gameEnv = new GameEnvironment();
        SpriteCollection spriteCollection = new SpriteCollection();

        Rectangle leftWallRect = new Rectangle(new Point(-5, -5), 5, HEIGHT + 10);
        Rectangle rightWallRect = new Rectangle(new Point(WIDTH, -5), 5, HEIGHT + 10);
        Rectangle topWallRect = new Rectangle(new Point(-5, -5), WIDTH + 10, 5);
        Rectangle bottomWallRect = new Rectangle(new Point(-5, HEIGHT), WIDTH + 10, 5);

        Block leftBlock = new Block(leftWallRect, java.awt.Color.WHITE);
        Block rightBlock = new Block(rightWallRect, java.awt.Color.WHITE);
        Block topBlock = new Block(topWallRect, java.awt.Color.WHITE);
        Block bottomBlock = new Block(bottomWallRect, java.awt.Color.WHITE);

        Rectangle rect1 = new Rectangle(new Point(10, 10), 50, 10);
        Rectangle rect2 = new Rectangle(new Point(400, 50), 22, 60);
        Rectangle rect3 = new Rectangle(new Point(600, 500), 84, 18);
        Rectangle rect4 = new Rectangle(new Point(40, 200), 60, 95);
        Rectangle rect5 = new Rectangle(new Point(700, 40), 34, 50);
        Block block1 = new Block(rect1, java.awt.Color.RED);
        Block block2 = new Block(rect2, java.awt.Color.GREEN);
        Block block3 = new Block(rect3, java.awt.Color.BLUE);
        Block block4 = new Block(rect4, java.awt.Color.YELLOW);
        Block block5 = new Block(rect5, java.awt.Color.MAGENTA);
        gameEnv.addCollidable(block1);
        gameEnv.addCollidable(block2);
        gameEnv.addCollidable(block3);
        gameEnv.addCollidable(block4);
        gameEnv.addCollidable(block5);

        gameEnv.addCollidable(leftBlock);
        gameEnv.addCollidable(rightBlock);
        gameEnv.addCollidable(topBlock);
        gameEnv.addCollidable(bottomBlock);

        spriteCollection.addSprite(block1);
        spriteCollection.addSprite(block2);
        spriteCollection.addSprite(block3);
        spriteCollection.addSprite(block4);
        spriteCollection.addSprite(block5);
        spriteCollection.addSprite(leftBlock);
        spriteCollection.addSprite(rightBlock);
        spriteCollection.addSprite(topBlock);
        spriteCollection.addSprite(bottomBlock);

        Ball[] balls = new Ball[2];
        int size1 = 10;
        int size2 = 10;
        int x1 = (int) (Math.random() * WIDTH);
        int y1 = (int) (Math.random() * HEIGHT);
        int x2 = (int) (Math.random() * WIDTH);
        int y2 = (int) (Math.random() * HEIGHT);
        float randHue1 = (float) Math.random();
        float randHue2 = (float) Math.random();
        balls[0] = new Ball(x1, y1, size1, java.awt.Color.getHSBColor(randHue1, SATURATION, BRIGHTNESS), gameEnv);
        balls[1] = new Ball(x2, y2, size2, java.awt.Color.getHSBColor(randHue2, SATURATION, BRIGHTNESS), gameEnv);
        double angle1 = Math.random() * 360;
        double angle2 = Math.random() * 360;
        double speed1 = 20;
        double speed2 = 30;
        balls[0].setVelocity(Velocity.fromAngleAndSpeed(angle1, speed1));
        balls[1].setVelocity(Velocity.fromAngleAndSpeed(angle2, speed2));

        spriteCollection.addSprite(balls[0]);
        spriteCollection.addSprite(balls[1]);

        drawAnimation(balls, spriteCollection);
    }
}