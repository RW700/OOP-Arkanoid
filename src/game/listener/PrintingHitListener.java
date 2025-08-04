package game.listener;

import game.objects.Block;
import shapes.composites.Ball;

/**
 * The PrintingHitListener class implements the HitListener interface and
 * prints a message to the console whenever a block is hit.
 */
public class PrintingHitListener implements HitListener {
    /**
     * This method is called whenever the beingHit object is hit.
     *
     * @param beingHit the Block that was hit
     * @param hitter   the Ball that did the hitting
     */
    public void hitEvent(Block beingHit, Ball hitter) {
        System.out.println("A Block was hit.");
        hitter.setColor(beingHit.getColor());
    }
}