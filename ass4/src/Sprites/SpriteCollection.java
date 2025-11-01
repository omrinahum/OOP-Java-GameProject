//211721477 Omri Nahum
package Sprites;

import biuoop.DrawSurface;

import java.util.ArrayList;

/**
 * The Sprites.SpriteCollection class manages a collection of sprites and provides methods
 * to manipulate and interact with them.
 */
public class SpriteCollection {
    private ArrayList<Sprite> sList;  // List to hold sprites

    /**
     * Constructs an empty Sprites.SpriteCollection.
     */
    public SpriteCollection() {
        this.sList = new ArrayList<>();
    }

    /**
     * Adds a sprite to the collection.
     *
     * @param s The sprite to add.
     */
    public void addSprite(Sprite s) {
        this.sList.add(s);
    }

    /**
     * Removes a Sprites.Sprite from the list of sprites.
     *
     * @param s the Sprites.Sprite to remove
     */
    public void removeSprite(Sprite s) {
        this.sList.remove(s);
    }

    /**
     * Calls the timePassed() method on all sprites in the collection.
     * This method is typically called once per frame to update sprite states.
     */
    public void notifyAllTimePassed() {
        ArrayList<Sprite> spritesCopy = new ArrayList<>(this.sList);
        for (Sprite s : spritesCopy) {
            s.timePassed();
        }
    }

    /**
     * Calls the drawOn(d) method on all sprites in the collection.
     * This method is typically called once per frame to draw all sprites on a DrawSurface.
     *
     * @param d The DrawSurface on which to draw the sprites.
     */
    public void drawAllOn(DrawSurface d) {
        for (Sprite s : this.sList) {
            s.drawOn(d);
        }
    }
}