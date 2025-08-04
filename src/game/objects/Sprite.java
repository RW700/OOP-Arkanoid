package game.objects;

import biuoop.DrawSurface;
import game.core.Game;

/**
 * The Sprite interface represents a game object that can be drawn on the screen
 * and can respond to the passage of time.
 */
public interface Sprite {
    /**
     * Draws the sprite to the given DrawSurface.
     *
     * @param d the surface on which the sprite will be drawn
     */

    void drawOn(DrawSurface d);

    /**
     * Notifies the sprite that time has passed.
     */
    void timePassed();

    /**
     * Returns the color of the sprite.
     *
     * @return the color of the sprite
     */
    java.awt.Color getColor();

    /**
     * Add the sprite to the game.
     *
     * @param game the game to which the sprite will be added
     */
    void addToGame(Game game);
}