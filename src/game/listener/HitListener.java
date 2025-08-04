package game.listener;

import shapes.composites.Ball;
import game.objects.Block;

/**
 * The HitListener interface should be implemented by objects that want to be
 * notified when they are hit.
 */
public interface HitListener {
    /**
     * This method is called whenever the beingHit object is hit.
     *
     * @param beingHit the Block that was hit
     * @param hitter   the Ball that did the hitting
     */
    void hitEvent(Block beingHit, Ball hitter);
}