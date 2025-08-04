package game.objects;

import biuoop.DrawSurface;
import biuoop.KeyboardSensor;
import game.collision.Collidable;
import shapes.primitives.Point;
import shapes.composites.Rectangle;
import shapes.dynamics.Velocity;
import game.core.Game;
import shapes.composites.Ball;


/**
 * The Paddle class represents the paddle in the game.
 * It is a Sprite and Collidable object that can move left and right
 * based on keyboard input and interacts with other objects in the game.
 */
public class Paddle implements Sprite, Collidable {
    private KeyboardSensor keyboard;
    private Rectangle paddleRect;
    private java.awt.Color color = java.awt.Color.YELLOW;

    private static final int MOVE_DISTANCE = 10;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 20;

    // Real range is 0-800, doubled the range (plus paddle width) and offset slightly to use
    // 2 equidistant paddles for smooth overflow
    private static final int LEFT_RESET_X = -200;
    private static final int RIGHT_RESET_X = 1500;

    /**
     * Constructor for Paddle.
     *
     * @param x the x coordinate of the paddle's upper left corner
     * @param keyboard the keyboard sensor
     */
    public Paddle(int x, KeyboardSensor keyboard) {
        this.keyboard = keyboard;
        this.paddleRect = new Rectangle(new Point(x, 560), PADDLE_WIDTH, PADDLE_HEIGHT);
    }

    /**
     * Constructor for Paddle.
     *
     * @param keyboard the keyboard sensor
     */
    public Paddle(KeyboardSensor keyboard) {
        this.keyboard = keyboard;
        this.paddleRect = new Rectangle(new Point(350, 560), PADDLE_WIDTH, PADDLE_HEIGHT);
    }

    /**
     * Moves the paddle to the left by a predefined distance.
     */
    public void moveLeft() {
        if (this.paddleRect.getUpperLeft().getX() - MOVE_DISTANCE < LEFT_RESET_X) {
            double x = RIGHT_RESET_X - this.paddleRect.getWidth();
            double y = this.paddleRect.getUpperLeft().getY();
            this.paddleRect = new Rectangle(new Point(x, y), paddleRect.getWidth(), paddleRect.getHeight());
        }
        // Move the paddle left by a certain amount
        double x = this.paddleRect.getUpperLeft().getX() - MOVE_DISTANCE;
        double y = this.paddleRect.getUpperLeft().getY();
        this.paddleRect = new Rectangle(new Point(x, y), paddleRect.getWidth(), paddleRect.getHeight());
    }

    /**
     * Moves the paddle to the right by a predefined distance.
     */
    public void moveRight() {
        if (this.paddleRect.getUpperLeft().getX() + this.paddleRect.getWidth() + MOVE_DISTANCE > RIGHT_RESET_X) {
            double x = LEFT_RESET_X;
            double y = this.paddleRect.getUpperLeft().getY();
            this.paddleRect = new Rectangle(new Point(x, y), paddleRect.getWidth(), paddleRect.getHeight());
        }
        // Move the paddle left by a certain amount
        double x = this.paddleRect.getUpperLeft().getX() + MOVE_DISTANCE;
        double y = this.paddleRect.getUpperLeft().getY();
        this.paddleRect = new Rectangle(new Point(x, y), paddleRect.getWidth(), paddleRect.getHeight());
    }

    /**
     * Returns the paddle's color.
     *
     * @return the colorof the paddle
     */
    public java.awt.Color getColor() {
        // Return the color of the paddle
        return this.color;
    }

    /**
     * Notifies the paddle that a unit of time has passed.
     * Checks for keyboard input and moves the paddle accordingly.
     */
    public void timePassed() {
        if (this.keyboard.isPressed(KeyboardSensor.LEFT_KEY)
                || this.keyboard.isPressed("a")) {
            this.moveLeft();
        }
        if (this.keyboard.isPressed(KeyboardSensor.RIGHT_KEY)
                || this.keyboard.isPressed("d")) {
            this.moveRight();
        }
    }

    /**
     * Get's the zone a given x is within the paddle.
     *
     * @param x the x coordinate to check
     * @return the zone of the paddle
     */
    public int getZone(double x) {
        // Get the zone of the paddle based on the x coordinate
        double paddleX = this.paddleRect.getUpperLeft().getX();
        double zoneWidth = this.paddleRect.getWidth() / 5;
        if (x < paddleX + zoneWidth) {
            return 1;
        } else if (x < paddleX + 2 * zoneWidth) {
            return 2;
        } else if (x < paddleX + 3 * zoneWidth) {
            return 3;
        } else if (x < paddleX + 4 * zoneWidth) {
            return 4;
        } else {
            return 5;
        }
    }

    /**
     * Draws the paddle on the given DrawSurface.
     *
     * @param d the DrawSurface to draw on
     */
    public void drawOn(DrawSurface d) {
        // Draw the paddle on the surface
        d.setColor(this.color);
        d.fillRectangle((int) this.paddleRect.getUpperLeft().getX(),
                (int) this.paddleRect.getUpperLeft().getY(),
                (int) this.paddleRect.getWidth(), (int) this.paddleRect.getHeight());
    }

    /**
     * Returns object of the rectangle representing the paddle's collision area.
     *
     * @return the rectangle representing the paddle's collision area
     */

    public Rectangle getCollisionRectangle() {
        // Return the rectangle representing the paddle's collision area
        return new Rectangle(this.paddleRect.getUpperLeft(),
                this.paddleRect.getWidth(), this.paddleRect.getHeight());
    }

    /**
     * Handles the collision of an object with the block. Given a point on the
     * block, returns the adjusted bounce off velocity
     *
     * @param hitter        the Ball that hit the block
     * @param collisionPoint  the point where the collision occurs
     * @param currentVelocity the current velocity of the object before collision
     * @return the new velocity of the object after the collision
     */
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {

        // get the collision zone that was hit
        int zone = this.getZone(collisionPoint.getX());
        // get the current speed of the ball
        double speed = currentVelocity.getSpeed();
        // now based on zone, returnt he new velocity based on the angle
        if (zone == 1) {
            // zone 1: 300 degrees
            return Velocity.fromAngleAndSpeed(300, speed);
        } else if (zone == 2) {
            // zone 2: 330 degrees
            return Velocity.fromAngleAndSpeed(330, speed);
        } else if (zone == 3) {
            // zone 3: 0 degrees
            return new Velocity(currentVelocity.getDx(), -currentVelocity.getDy());
        } else if (zone == 4) {
            // zone 4: 30 degrees
            return Velocity.fromAngleAndSpeed(30, speed);
        } else {
            // zone 5: 60 degrees
            return Velocity.fromAngleAndSpeed(60, speed);
        }
    }

    // Add this paddle to the game.
    /**
     * Adds this paddle to the game as a collidable and a sprite.
     *
     * @param g the game to which the paddle will be added
     */
    public void addToGame(Game g) {
        g.addCollidable(this);
        g.addSprite(this);
    }
}