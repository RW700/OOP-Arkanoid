package shapes.composites;

import biuoop.DrawSurface;
import game.collision.Collidable;
import game.listener.HitListener;
import shapes.primitives.Line;
import shapes.primitives.Point;
import shapes.dynamics.Velocity;
import game.core.Game;
import game.core.GameEnvironment;
import game.objects.Sprite;
import game.collision.CollisionInfo;

import java.util.List;


/**
 * Ball Class: represents a ball in 2D space (aka a circle).
 * Has variables: center (Point), radius (int), color (java.awt.Color), velocity
 * (Velocity).
 * Methods: getters, draw on surface, set Velocity, bounce velocity, check if
 * changing into or out of gray area, check if hitting yellow area, move next
 * step, and if colliding.
 */
public class Ball implements Sprite {
    // variables: center, radius, color, velocity
    private Point center;
    private int radius;
    private java.awt.Color color;
    private Velocity velocity;
    private GameEnvironment gameEnvironment;
    private List<HitListener> hitListeners;


    /**
     * constructor for creating a Ball instance via int x and y coords.
     *
     * @param x       the x-coordinate of the ball's center
     * @param y       the y-coordinate of the ball's center
     * @param r       the radius of the ball
     * @param color   the color of the ball
     * @param gameEnv the game environment
     */
    public Ball(int x, int y, int r, java.awt.Color color, GameEnvironment gameEnv) {
        this.center = new Point(x, y);
        this.radius = r;
        this.color = color;
        this.gameEnvironment = gameEnv;
    }

    /**
     * constructor for creating a Ball instance via int x and y coords but without
     * gameEnv.
     *
     * @param x     the x-coordinate of the ball's center
     * @param y     the y-coordinate of the ball's center
     * @param r     the radius of the ball
     * @param color the color of the ball
     */
    public Ball(int x, int y, int r, java.awt.Color color) {
        this(x, y, r, color, new GameEnvironment());
    }

    /**
     * constructor for creating a Ball instance via center Point.
     *
     * @param center the center point of the ball
     * @param r      the radius of the ball
     * @param color  the color of the ball
     */
    public Ball(Point center, int r, java.awt.Color color) {
        this((int) center.getX(), (int) center.getY(), r, color, new GameEnvironment());
    }

    /**
     * Getter for the Point object of the ball's center.
     *
     * @return the center point
     */
    public Point getCenter() {
        return new Point(this.center.getX(), this.center.getY());
    }

    /**
     * Getter for the x-coordinate of the ball's center as int.
     *
     * @return the x-coordinate as an integer
     */
    public int getX() {
        return (int) this.center.getX();
    }

    /**
     * Getter for the y-coordinate of the ball's center as int.
     *
     * @return the y-coordinate as an integer
     */
    public int getY() {
        return (int) this.center.getY();
    }

    /**
     * Getter for the radius of the ball.
     *
     * @return the radius as an integer
     */
    public int getSize() {
        return this.radius;
    }

    /**
     * Getter for the color of the ball.
     *
     * @return the color as a java.awt.Color object
     */
    public java.awt.Color getColor() {
        return this.color;
    }

    /**
     * Setter for the color of the ball.
     *
     * @param color the new color to set
     */
    public void setColor(java.awt.Color color) {
        this.color = color;
    }

    /**
     * Method to draw the ball on a given DrawSurface.
     *
     * @param surface the DrawSurface to draw on
     */
    public void drawOn(DrawSurface surface) {
        // set the color
        surface.setColor(this.color);
        // draw the ball
        surface.fillCircle((int) this.center.getX(), (int) this.center.getY(), this.radius);
    }

    /**
     * Method to set the velocity of the ball via Velocity object.
     *
     * @param v the new velocity to set as Velocity object
     */
    public void setVelocity(Velocity v) {
        this.velocity = new Velocity(v.getDx(), v.getDy());
    }

    /**
     * Method to set the velocity of the ball via dx and dy values.
     *
     * @param dx the change in x-coordinate
     * @param dy the change in y-coordinate
     */
    public void setVelocity(double dx, double dy) {
        this.velocity = new Velocity(dx, dy);
    }

    /**
     * Method to get the current velocity of the ball.
     *
     * @return the current velocity as a Velocity object
     */
    public Velocity getVelocity() {
        return new Velocity(this.velocity.getDx(), this.velocity.getDy());
    }

    /**
     * Method to get the adjusted velocity of the ball when bouncing off another
     * ball.
     *
     * @param otherBall the other ball to check against
     *
     * @return the adjusted velocity as a Velocity object
     */
    public Velocity getBounceVelocity(Ball otherBall) {
        // set velocity components as local variables for convenience
        double dx = this.getVelocity().getDx();
        double dy = this.getVelocity().getDy();

        // Calculate the vector between the centers of the two balls
        double deltaX = this.getX() - otherBall.getX();
        double deltaY = this.getY() - otherBall.getY();
        double distance = Math.sqrt(deltaX * deltaX + deltaY * deltaY);

        // Normalize the vector
        double nx = deltaX / distance;
        double ny = deltaY / distance;

        // Calculate the relative velocity
        double relativeDx = this.getVelocity().getDx() - otherBall.getVelocity().getDx();
        double relativeDy = this.getVelocity().getDy() - otherBall.getVelocity().getDy();

        // Calculate the velocity along the normal vector using a dot product
        double dotProduct = relativeDx * nx + relativeDy * ny;

        /*
         * Should be handled prior, but just in case it slipped through:
         * If the balls are moving apart, no need to change velocity, so return old
         * Velocity as Velocity object
         */
        if (dotProduct > 0) {
            return new Velocity(dx, dy);
        }

        // Calculate the new velocity components
        double newDx = dx - 2 * dotProduct * nx;
        double newDy = dy - 2 * dotProduct * ny;

        // Scale down to maintain the same net velocity
        double originalSpeed = Math.sqrt(dx * dx + dy * dy);
        double newSpeed = Math.sqrt(newDx * newDx + newDy * newDy);
        double scale = originalSpeed / newSpeed;

        newDx *= scale;
        newDy *= scale;

        // Return the new, scaled down, velocity as a Velocity object
        return new Velocity(newDx, newDy);
    }

    /**
     * Method to move the ball to its next position based on its velocity,
     * accounting for bouncing off the borders of the GUI.
     */
    public void moveOneStep() {

        // create tradjectory line
        Line tradjectory = new Line(this.getCenter(), this.getVelocity().applyToPoint(this.getCenter()));

        // check for collision with the environment
        CollisionInfo collisionInfo = this.gameEnvironment.getClosestCollision(tradjectory);
        // if there is a collision, get the collision point and the collidable
        if (collisionInfo != null) {
            Point collisionPoint = collisionInfo.collisionPoint();
            Collidable collidable = collisionInfo.collisionObject();
            this.center = collisionInfo.preCollisionPoint();
            this.velocity = collidable.hit(this, collisionPoint, this.getVelocity());
        } else {
            // otherwise we're good to go, just move
            this.center = this.getVelocity().applyToPoint(this.center);
        }
    }

    /**
     * Method to check if intersecting with another ball.
     *
     * @param other the other ball to check intersection with
     *
     * @return true if intersecting, false otherwise
     */
    public boolean isColliding(Ball other) {
        double distance = this.getCenter().distance(other.getCenter());
        return distance <= (this.getSize() + other.getSize());
    }

    /**
     * Method to check if given coordinates and radius would intersect with the
     * ball.
     *
     * @param x the x-coordinate of the point
     * @param y the y-coordinate of the point
     * @param r the radius of the point
     *
     * @return true if intersecting, false otherwise
     */
    public boolean wouldCollide(int x, int y, int r) {
        double distance = this.getCenter().distance(new Point(x, y));
        return distance <= (this.getSize() + r);
    }

    /**
     * Method to check if coordinates and radius would intersect with other
     * coordinates and radius.
     *
     * @param x1 the x-coordinate of the point
     * @param y1 the y-coordinate of the point
     * @param r1 the radius of the point
     * @param x2 the x-coordinate of the other point
     * @param y2 the y-coordinate of the other point
     * @param r2 the radius of the other point
     *
     * @return true if intersecting, false otherwise
     */
    public static boolean pointsWouldCollide(double x1, double y1, double r1,
            double x2, double y2, double r2) {
        double distance = new Point(x1, y1).distance(new Point(x2, y2));
        return distance <= (r1 + r2);
    }

    /**
     * Method to notify the ball that time has passed, and it should move.
     */
    public void timePassed() {
        // move the ball one step
        this.moveOneStep();
    }

    /**
     * Method to add the ball to the game.
     *
     * @param g the game to add the ball to
     */
    public void addToGame(Game g) {
        // add the ball to the game
        g.addSprite(this);
    }

    /**
     * Removes the ball from the game.
     *
     * @param game the game from which the block will be removed
     */
    public void removeFromGame(Game game) {
        // remove from the sprite list
        game.removeSprite(this);
    }

}