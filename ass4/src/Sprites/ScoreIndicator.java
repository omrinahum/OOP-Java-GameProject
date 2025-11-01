// 211721477 Omri Nahum
package Sprites;

import Hit.Counter;
import biuoop.DrawSurface;

import java.awt.Color;

/**
 * The Sprites.ScoreIndicator class is responsible for displaying the current score on the screen.
 */
public class ScoreIndicator implements Sprite {
    private Counter score;

    /**
     * Constructs a Sprites.ScoreIndicator.
     *
     * @param score The Hit.Counter that holds the current score.
     */
    public ScoreIndicator(Counter score) {
        this.score = score;
    }

    /**
     * Draws the score indicator on the given DrawSurface.
     *
     * @param d The DrawSurface to draw on.
     */
    public void drawOn(DrawSurface d) {
        // Set the text color to black
        d.setColor(Color.BLACK);
        // Draw the score text at the middle upper screen
        d.drawText(350, 12, "Score: " + this.score.getValue(), 12);
    }

    /**
     * Notify the sprite that time has passed.
     * This method currently does nothing, but it's required by the Sprites.Sprite interface.
     */
    public void timePassed() {
    }
}
