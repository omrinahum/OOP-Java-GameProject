// 211721477 Omri Nahum
package Hit;

import Sprites.Ball;
import Collidables.Block;

/**
 * This interface is used to listen for hit events between a Sprites.Ball and a Collidables.Block.
 * Classes that implement this interface should define what happens when a Sprites.Ball hits a Collidables.Block.
 */
public interface HitListener {

    /**
     * This method is called when a Sprites.Ball hits a Collidables.Block.
     *
     * @param beingHit the Collidables.Block that was hit
     * @param hitter the Sprites.Ball that hit the Collidables.Block
     */
    void hitEvent(Block beingHit, Ball hitter);
}