//211721477 Omri Nahum

import biuoop.DrawSurface;

import java.util.ArrayList;

/**
 * The SpriteCollection class manages a collection of sprites and provides methods
 * to manipulate and interact with them.
 */
public class SpriteCollection {
    private ArrayList<Sprite> sList;  // List to hold sprites

    /**
     * Constructs an empty SpriteCollection.
     */
    public SpriteCollection() {
        this.sList = new ArrayList<>();
    }

    /**
     * Constructs a SpriteCollection initialized with the given list of sprites.
     *
     * @param sList The initial list of sprites to add to the collection.
     */
    public SpriteCollection(ArrayList<Sprite> sList) {
        this.sList = sList;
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
     * Calls the timePassed() method on all sprites in the collection.
     * This method is typically called once per frame to update sprite states.
     */
    public void notifyAllTimePassed() {
        for (Sprite s : this.sList) {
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