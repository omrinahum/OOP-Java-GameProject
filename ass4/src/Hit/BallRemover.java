// 211721477 Omri Nahum
package Hit;

import Game.Game;
import Sprites.Ball;
import Collidables.Block;

/**
 * Hit.BallRemover is a Hit.HitListener that removes balls from the game when they hit a block.
 * It also updates the counter for the remaining balls in the game.
 */
public class BallRemover implements HitListener {
    private Game game;
    private Counter remainingBalls;

    /**
     * Constructor for creating a Hit.BallRemover with an existing Hit.Counter for remaining balls.
     *
     * @param game           The game from which balls will be removed.
     * @param remainingBalls The Hit.Counter tracking the number of remaining balls.
     */
    public BallRemover(Game game, Counter remainingBalls) {
        this.game = game;
        this.remainingBalls = remainingBalls;
    }

    /**
     * This method is called whenever a ball hits a block.
     * It removes the ball from the game, updates the remaining balls counter,
     * and sets the ball's color to the color of the block it hit.
     *
     * @param beingHit The block that was hit.
     * @param hitter   The ball that hit the block.
     */
    public void hitEvent(Block beingHit, Ball hitter) {
        this.game.removeSprite(hitter);
        this.game.getGameEnvironment().removeBall(hitter);
        this.remainingBalls.decrease(1);
        hitter.setColor(beingHit.getColor());
    }
}