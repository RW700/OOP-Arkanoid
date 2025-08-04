package game.objects;

import biuoop.DrawSurface;

import java.util.ArrayList;
import java.util.List;

/**
 * SpriteCollection is a class that manages a collection of Sprite objects.
 * It provides methods to add sprites, notify them of time passing, and draw
 * them on a surface.
 */
public class SpriteCollection {
    // A collection of sprites.
    private java.util.List<Sprite> sprites;

    /**
     * Constructs a new SpriteCollection object.
     * Initializes an empty list of sprites.
     */
    public SpriteCollection() {
        // Initializes an empty list of sprites.
        this.sprites = new java.util.ArrayList<>();
    }

    /**
     * Adds a sprite to the collection.
     *
     * @param spriteToAdd the sprite to be added to the collection
     */
    public void addSprite(Sprite spriteToAdd) {
        if (spriteToAdd != null) {
            sprites.add(spriteToAdd);
        }
    }

    /**
     * Removes a sprite from the collection.
     *
     * @param spriteToRemove the sprite to be removed from the collection
     */
    public void removeSprite(Sprite spriteToRemove) {
        if (spriteToRemove != null) {
            sprites.remove(spriteToRemove);
        }
    }

    /**
     * Notifies all sprites in the collection that time has passed.
     * Calls the timePassed method on each sprite.
     */
    public void notifyAllTimePassed() {
        // Make a copy of the sprites before iterating over them.
        List<Sprite> spriteCopy = new ArrayList<Sprite>(this.sprites);
        // loop over all sprites and call timePassed() on each one.
        for (Sprite s : spriteCopy) {
            s.timePassed();
        }
    }

    /**
     * Draws all sprites in the collection on the given DrawSurface.
     *
     * @param d the DrawSurface on which to draw the sprites
     */
    public void drawAllOn(DrawSurface d) {
        // set background color to dark gray
        d.setColor(new java.awt.Color(0, 0, 136)); // Royal Blue
        d.fillRectangle(0, 0, d.getWidth(), d.getHeight());
        // Make a copy of the sprites before iterating over them.
        List<Sprite> spriteCopy = new ArrayList<Sprite>(this.sprites);
        // loop over all sprites and call drawOn(d) on each one.
        for (Sprite s : spriteCopy) {
            s.drawOn(d);
        }
    }
}