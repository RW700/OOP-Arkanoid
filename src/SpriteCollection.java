import biuoop.DrawSurface;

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
        sprites.add(spriteToAdd);
    }

    /**
     * Notifies all sprites in the collection that time has passed.
     * Calls the timePassed method on each sprite.
     */
    public void notifyAllTimePassed() {
        // loop over all sprites and call timePassed() on each one.
        for (Sprite s : sprites) {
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
        // loop over all sprites and call drawOn(d) on each one.
        for (Sprite s : sprites) {
            s.drawOn(d);
        }
    }
}