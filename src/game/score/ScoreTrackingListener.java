package game.score;

import game.listener.HitListener;
import game.objects.Block;
import shapes.composites.Ball;

/**
 * A listener that tracks and updates the score when blocks are hit.
 */
public class ScoreTrackingListener implements HitListener {
    private Counter currentScore;

    private static final int BLOCK_WORTH = 5;

    /**
     * Constructor for ScoreTrackingListener.
     *
     * @param scoreCounter the counter that tracks the current score
     */
    public ScoreTrackingListener(Counter scoreCounter) {
        this.currentScore = scoreCounter;
    }

    /**
     * This method is called whenever the beingHit object is hit.
     *
     * @param beingHit the Block that was hit
     * @param hitter   the Ball that did the hitting
     */
    public void hitEvent(Block beingHit, Ball hitter) {
        if (beingHit.getColor() != hitter.getColor()) {
            // Increase the score by the block's worth
            this.currentScore.increase(BLOCK_WORTH);
        }
    }
}
