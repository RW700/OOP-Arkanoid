package game.score;

import game.core.Game;
import game.listener.HitListener;
import game.objects.Block;
import shapes.composites.Ball;

/**
 * BallRemover is a HitListener that removes balls from the game when they hit the bottom,
 * and updates the counter of remaining balls. It also removes itself as a listener
 * from the ball once the ball is removed.
 */
public class BallRemover implements HitListener {
    private Game game;
    private Counter remainingBalls;

    /**
     * Constructor for BlockRemover.
     *
     * @param game           the game instance where blocks are removed
     * @param remainingBalls the counter that tracks the number of remaining blocks
     */
    public BallRemover(Game game, Counter remainingBalls) {
        this.game = game;
        this.remainingBalls = remainingBalls;
    }

    /**
     * Called when the bottom is hit by a ball.
     * Removes the ball from the game, decreases the remaining balls counter,
     * and removes this listener from the ball.
     *
     * @param beingHit the block that was hit
     * @param hitter   the ball that hit the block
     */
    public void hitEvent(Block beingHit, Ball hitter) {
        // Remove the block from the game
        hitter.removeFromGame(this.game);

        // Decrease the count of remaining blocks
        this.remainingBalls.decrease(1);
    }


}
