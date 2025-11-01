// 211721477 Omri Nahum
package Hit;

import Game.Game;
import Sprites.Ball;
import Collidables.Block;

/**
 * A Hit.HitListener that handles the removal of blocks when they are hit.
 */
public class BlockRemover implements HitListener {
    private Game game;
    private Counter remainingBlocks;

    /**
     * Constructs a Hit.BlockRemover for the specified game and counter.
     *
     * @param game The game from which blocks will be removed.
     * @param remainingBlocks The counter for remaining blocks.
     */
    public BlockRemover(Game game, Counter remainingBlocks) {
        this.game = game;
        this.remainingBlocks = remainingBlocks;
    }

    /**
     * Removes the block from the game and updates the remaining blocks counter
     * when the block is hit by a ball. Changes the ball's color to the block's color.
     *
     * @param beingHit The block that was hit.
     * @param hitter The ball that hit the block.
     */
    public void hitEvent(Block beingHit, Ball hitter) {
        beingHit.removeHitListener(this);
        beingHit.removeFromGame(this.game);
        this.remainingBlocks.decrease(1);
        hitter.setColor(beingHit.getColor());
    }
}
