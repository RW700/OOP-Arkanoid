package game.core;

import game.collision.Collidable;
import game.collision.CollisionInfo;
import shapes.primitives.Line;
import shapes.primitives.Point;

/**
 * The GameEnvironment class represents the environment in which objects can
 * collide.
 * It manages a list of collidable objects and provides functionality to
 * determine
 * the closest collision point for a given trajectory.
 */
public class GameEnvironment {
    // the list of collidables in the environment.
    private java.util.List<Collidable> collidables;

    /**
     * Constructor for GameEnvironment.
     * Initializes the, empty, collidables list.
     */
    public GameEnvironment() {
        this.collidables = new java.util.ArrayList<>();
    }

    /**
     * Add a given collidable to the environment's list.
     *
     * @param c the collidable to add
     */
    public void addCollidable(Collidable c) {
        // careful: not creating new because we don't know downstream class, so be very
        // careful the fact that there can be external references to it
        if (c != null) {
            this.collidables.add(c);
        }
    }

    /**
     * Remove a given collidable from the environment's list.
     *
     * @param c the collidable to remove
     */
    public void removeCollidable(Collidable c) {
        if (c != null) {
            this.collidables.remove(c);
        }
    }

    /**
     * Get collidables from the environment's list.
     *
     * @return a list of collidables in the environment
     */
    public java.util.List<Collidable> getCollidables() {
        // careful: not creating new because we don't know downstream class, so be very
        // careful the fact that there can be external references to it
        return this.collidables;
    }

    /**
     * Determines the closest collision point of an object moving along a
     * trajectory.
     *
     * @param trajectory the line representing the object's movement path
     * @return the CollisionInfo of the closest collision, or null if no collision
     *         occurs
     */
    public CollisionInfo getClosestCollision(Line trajectory) {
        // if no collidables, return null
        if (this.collidables.isEmpty()) {
            return null;
        }
        // create a list of collision info objects
        java.util.List<CollisionInfo> collisionInfos = new java.util.ArrayList<>();
        for (Collidable col : this.collidables) {
            // get the intersection points of the line with the collidable
            java.util.List<Point> intersectionPoints = col.getCollisionRectangle()
                    .intersectionPoints(trajectory);
            // if there are intersection points, add them to the list
            if (intersectionPoints != null) {
                for (Point intersPoint : intersectionPoints) {
                    collisionInfos.add(new CollisionInfo(intersPoint, col));
                }
            }
        }
        // if no collisions, return null
        if (collisionInfos.isEmpty()) {
            return null;
        }
        // find the closest collision
        CollisionInfo closestCollision = collisionInfos.get(0);
        for (CollisionInfo collInfo : collisionInfos) {
            if (collInfo.collisionPoint().distance(trajectory.start()) < closestCollision.collisionPoint()
                    .distance(trajectory.start())) {
                closestCollision = collInfo;
            }
        }
        return closestCollision;
    }
}
