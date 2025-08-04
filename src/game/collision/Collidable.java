package game.collision;

import biuoop.DrawSurface;
import shapes.primitives.Point;
import shapes.composites.Rectangle;
import shapes.dynamics.Velocity;
import game.core.Game;
import shapes.composites.Ball;

/**
 * The Collidable interface represents objects that can be collided with.
 * It provides methods to get the collision shape and handle collision events.
 */
public interface Collidable {

    /**
     * Gets the collision rectangle of the object.
     *
     * @return the rectangle representing the collision shape.
     */
    Rectangle getCollisionRectangle();

    /**
     * Notify the object that we collided with it at a specific collision point
     * with a given velocity. The method calculates and returns the new velocity
     * expected after the hit, based on the force the object inflicted.
     *
     * @param hitter        the ball that hit the collidable object.
     * @param collisionPoint  the point where the collision occurred.
     * @param currentVelocity the velocity of the object before the collision.
     * @return the new velocity of the object after the collision.
     */
    Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity);

    /**
     * Gets the color of the collidable object.
     *
     * @return the color of the object.
     */
    java.awt.Color getColor();

    /**
     * Draws the collidable object on a given DrawSurface.
     *
     * @param surface the DrawSurface to draw on.
     */
    void drawOn(DrawSurface surface);

    /**
     * Add the sprite to the game.
     *
     * @param game the game to which the sprite will be added
     */
    void addToGame(Game game);

}