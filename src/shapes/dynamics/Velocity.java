package shapes.dynamics;

import shapes.primitives.Point;

/**
 * Velocity Class: Represents the velocity of an object.
 * Has variables: dx (double), dy (double).
 * Methods: get next position of point, get dx, get dy, calculate velocity from
 * angle and speed.
 */
public class Velocity {
    private double dx;
    private double dy;

    /**
     * Constructor for creating a Velocity instance.
     *
     * @param dx the speed of the x-coordinate
     * @param dy the speed of the y-coordinate
     */
    public Velocity(double dx, double dy) {
        this.dx = dx;
        this.dy = dy;
    }

    /**
     * Find the next position of a point after moving it by the velocity.
     *
     * @param p the point to move
     * @return the new point after moving
     */
    public Point applyToPoint(Point p) {
        double newX = p.getX() + this.dx;
        double newY = p.getY() + this.dy;
        return new Point(newX, newY);
    }

    /**
     * Getter for the dx value.
     *
     * @return the dx value
     */
    public double getDx() {
        return this.dx;
    }

    /**
     * Getter for the dy value.
     *
     * @return the dy value
     */
    public double getDy() {
        return this.dy;
    }

    /**
     * Method to create a velocity from an angle and speed, offset so up is 0
     * degrees.
     *
     * @param angle the angle in degrees
     * @param speed the speed of the ball
     *
     * @return a new Velocity object with the calculated dx and dy
     */
    public static Velocity fromAngleAndSpeed(double angle, double speed) {
        double dx = speed * Math.cos(Math.toRadians(angle - 90));
        double dy = speed * Math.sin(Math.toRadians(angle - 90));
        return new Velocity(dx, dy);
    }

    /**
     * Method to get the speed of an object.
     *
     * @return the speed of the object.
     */
    public double getSpeed() {
        return Math.sqrt(this.dx * this.dx + this.dy * this.dy);
    }
}
