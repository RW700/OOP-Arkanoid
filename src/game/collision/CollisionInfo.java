package game.collision;

import shapes.primitives.Point;
import shapes.composites.Rectangle;

/**
 * The CollisionInfo class represents information about a collision,
 * including the point of collision and the object involved.
 */
public class CollisionInfo {
    private Point collisionPoint;
    private Collidable collisionObject;

    /**
     * Constructs a CollisionInfo object with the specified collision point and
     * object.
     *
     * @param collisionPoint  the point where the collision occurs
     * @param collisionObject the object involved in the collision
     */
    public CollisionInfo(Point collisionPoint, Collidable collisionObject) {
        this.collisionPoint = new Point(collisionPoint.getX(), collisionPoint.getY());
        // careful: not creating new because we don't know downstream class, so be aware
        this.collisionObject = collisionObject;
    }

    /**
     * Returns the point at which the collision occurs.
     *
     * @return a new Point object representing the collision point
     */
    public Point collisionPoint() {
        return new Point(this.collisionPoint.getX(), this.collisionPoint.getY());
    }

    /**
     * Returns the collidable object involved in the collision. As of rn, returns
     * the object itself not a copy.
     *
     * @return the collidable object involved in the collision
     */
    public Collidable collisionObject() {
        // careful: not creating new because we don't know downstream class, so be aware
        return this.collisionObject;
    }

    /**
     * Returns Point just before the collision.
     *
     * @return a Point object right before the collision.
     */

    public Point preCollisionPoint() {
        int offset = 3;
        double collisionY = collisionPoint.getY();
        double collisionX = collisionPoint.getX();
        Rectangle collisRect = collisionObject.getCollisionRectangle();
        double boxLeft = collisRect.getUpperLeft().getX();
        double boxRight = boxLeft + collisRect.getWidth();
        double boxTop = collisRect.getUpperLeft().getY();
        double boxBottom = boxTop + collisRect.getHeight();

        double newX = collisionX;
        double newY = collisionY;

        if (Point.doubleEquals(collisionX, boxLeft)) {
            newX = boxLeft - offset;
        }
        if (Point.doubleEquals(collisionX, boxRight)) {
            newX = boxRight + offset;
        }
        if (Point.doubleEquals(collisionY, boxTop)) {
            newY = boxTop - offset;
        }
        if (Point.doubleEquals(collisionY, boxBottom)) {
            newY = boxBottom + offset;
        }

        return new Point(newX, newY);
    }
}
