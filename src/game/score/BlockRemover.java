package game.score;

import game.listener.HitListener;
import game.core.Game;
import game.objects.Block;
import shapes.composites.Ball;

/**
 * BlockRemover is a HitListener that removes blocks from the game when they are hit,
 * and updates the counter of remaining blocks. It also removes itself as a listener
 * from the block once the block is removed.
 */
public class BlockRemover implements HitListener {
    private Game game;
    private Counter remainingBlocks;

    /**
     * Constructor for BlockRemover.
     *
     * @param game           the game instance where blocks are removed
     * @param remainingBlocks the counter that tracks the number of remaining blocks
     */
    public BlockRemover(Game game, Counter remainingBlocks) {
        this.game = game;
        this.remainingBlocks = remainingBlocks;
    }

    /**
     * Called when a block is hit by a ball.
     * Removes the block from the game, decreases the remaining blocks counter,
     * and removes this listener from the block.
     *
     * @param beingHit the block that was hit
     * @param hitter   the ball that hit the block
     */
    public void hitEvent(Block beingHit, Ball hitter) {
        if (beingHit.getColor() != hitter.getColor()) {
            // set the ball's color to the block's color
            hitter.setColor(beingHit.getColor());

            // Remove the block from the game
            beingHit.removeFromGame(this.game);

            // Decrease the count of remaining blocks
            this.remainingBlocks.decrease(1);

            // Remove this listener from the block
            beingHit.removeHitListener(this);
        }
    }
}
