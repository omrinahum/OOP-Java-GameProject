//211721477 Omri Nahum
package Sprites;

import Hit.Counter;
import Hit.HitListener;
import Collidables.Block;

/**
 * Sprites.ScoreTrackingListener is a Hit.HitListener that updates the game score when a block is hit.
 */
public class ScoreTrackingListener implements HitListener {
    private Counter currentScore;

    /**
     * Constructor for creating a Sprites.ScoreTrackingListener.
     *
     * @param scoreCounter The Hit.Counter that tracks the current score.
     */
    public ScoreTrackingListener(Counter scoreCounter) {
        this.currentScore = scoreCounter;
    }

    /**
     * This method is called whenever a ball hits a block.
     * It increases the current score by 5 points.
     *
     * @param beingHit The block that was hit.
     * @param hitter The ball that hit the block.
     */
    public void hitEvent(Block beingHit, Ball hitter) {
        this.currentScore.increase(5);
    }
}
