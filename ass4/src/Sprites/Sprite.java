//211721477 Omri Nahum
package Sprites;

import biuoop.DrawSurface;

/**
 * The Sprites.Sprite interface represents an object that can be drawn on a DrawSurface
 * and can update its state over time.
 */
public interface Sprite {

    /**
     * Draws the sprite on the given DrawSurface.
     *
     * @param d The DrawSurface on which to draw the sprite.
     */
    void drawOn(DrawSurface d);

    /**
     * Notifies the sprite that a unit of time has passed.
     * This method is typically called repeatedly to update the sprite's state.
     */
    void timePassed();
}