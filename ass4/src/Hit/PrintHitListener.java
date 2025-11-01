//211721477 Omri Nahum
package Hit;

import Sprites.Ball;
import Collidables.Block;

/**
 * A listener that prints a message to the console when a block is hit.
 */
public class PrintHitListener implements HitListener {
    /**
     * Prints a message to the console indicating that a block was hit.
     *
     * @param beingHit The block that was hit.
     * @param hitter The ball that hit the block.
     */
    public void hitEvent(Block beingHit, Ball hitter) {
        System.out.println("A Collidables.Block was hit.");
    }
}
