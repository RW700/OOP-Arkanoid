package game.score;

import biuoop.DrawSurface;
import game.core.Game;
import game.objects.Sprite;

/**
 * The ScoreIndicator class is responsible for displaying the current score in the game.
 * It holds a reference to a Counter object that tracks the score.
 */
public class ScoreIndicator implements Sprite {
    private Counter score;

    private static final int FONT_SIZE = 18;
    private static final int X = 380;
    private static final int Y = 17;
    private static final java.awt.Color COLOR = java.awt.Color.BLACK;

    /**
     * Constructor for ScoreIndicator.
     *
     * @param score the score counter
     */
    public ScoreIndicator(Counter score) {
        this.score = score;
    }

    /**
     * Draws the score on the screen at the specified coordinates.
     *
     * @param d the DrawSurface to draw on
     */
    public void drawOn(DrawSurface d) {
        // draw the score:
        d.setColor(java.awt.Color.BLACK);
        String scoreText = "Score: " + score.getValue();
        d.drawText(X, Y, scoreText, FONT_SIZE);

    }

    /**
     * Notifies the sprite that time has passed.
     */
    public void timePassed() {
        // No action needed for score indicator on time passed
    }

    /**
     * Returns the color used for the score indicator text.
     *
     * @return the color of the score indicator
     */
    public java.awt.Color getColor() {
        return COLOR;
    }

    /**
     * Adds the indicator to the game.
     *
     * @param game the game to which the block will be added
     */
    public void addToGame(Game game) {
        // add to sprite list
        game.addSprite(this);
    }

}
