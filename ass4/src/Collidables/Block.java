//211721477 Omri Nahum
package Collidables;

import Geometry.Line;
import Geometry.Point;
import Geometry.Rectangle;
import Hit.HitListener;
import Hit.HitNotifier;
import Sprites.Ball;
import Sprites.Sprite;
import Game.Game;
import Sprites.Velocity;
import biuoop.DrawSurface;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * The Collidables.Block class represents a block in the game that can be collided with and drawn on the screen.
 * It extends the Geometry.Rectangle class and implements the Collidables.Collidable and Sprites.Sprite interfaces.
 */
public class Block extends Rectangle implements Collidable, Sprite, HitNotifier {
    private Point upperLeft;  // The upper-left corner of the block
    private double width;     // The width of the block
    private double height;    // The height of the block
    private Color color;      // The color of the block
    private List<HitListener> hitListeners;

    /**
     * Constructs a Collidables.Block with the specified location, width, height, and color.
     *
     * @param upperLeft The upper-left point of the block.
     * @param width     The width of the block.
     * @param height    The height of the block.
     * @param color     The color of the block.
     */
    public Block(Point upperLeft, double width, double height, Color color) {
        super(upperLeft, width, height);
        this.color = color;
        this.hitListeners = new ArrayList<>();
    }

    /**
     * Gets the color of the block.
     *
     * @return The color of the block.
     */
    public Color getColor() {
        return this.color;
    }

    /**
     * Returns the "collision shape" of the object.
     *
     * @return the Geometry.Rectangle that represents the collision shape of the block.
     */
    @Override
    public Rectangle getCollisionRectangle() {
        return this;
    }

    /**
     * Notify the object that we collided with it at collisionPoint with a given velocity.
     * The return is the new velocity expected after the hit.
     *
     * @param collisionPoint  the point at which the collision occurs.
     * @param currentVelocity the current velocity of the ball.
     * @return the new velocity after the collision.
     */
    @Override
    public Velocity hit(Point collisionPoint, Velocity currentVelocity, Ball hitter) {
        // Get the edges of the rectangle
        Line topEdge = this.getTopEdge();
        Line bottomEdge = this.getBottomEdge();
        Line leftEdge = this.getLeftEdge();
        if (!ballColorMatch(hitter)) {
            this.notifyHit(hitter);
        }

        // Determine which side of the rectangle was hit using the isOnLine method
        if (topEdge.isOnLine(collisionPoint.getX(), collisionPoint.getY())) {
            return new Velocity(currentVelocity.getDx(), -Math.abs(currentVelocity.getDy()));
        }
        if (bottomEdge.isOnLine(collisionPoint.getX(), collisionPoint.getY())) {
            return new Velocity(currentVelocity.getDx(), Math.abs(currentVelocity.getDy()));
        }
        if (leftEdge.isOnLine(collisionPoint.getX(), collisionPoint.getY())) {
            return new Velocity(-Math.abs(currentVelocity.getDx()), currentVelocity.getDy());
        }
        return new Velocity(Math.abs(currentVelocity.getDx()), currentVelocity.getDy());

    }


    /**
     * Draws the block on the given DrawSurface.
     *
     * @param surface the DrawSurface on which the block should be drawn.
     */
    @Override
    public void drawOn(DrawSurface surface) {
        // Set the color of the surface to the color of the block and fill the rectangle
        surface.setColor(this.getColor());
        surface.fillRectangle((int) getUpperLeft().getX(), (int) getUpperLeft().getY(),
                (int) getWidth(), (int) getHeight());
        // Draw the border of the block
        surface.setColor(Color.BLACK);
        surface.drawRectangle((int) getUpperLeft().getX(), (int) getUpperLeft().getY(),
                (int) getWidth(), (int) getHeight());
    }

    /**
     * Notifies the block that time has passed. Currently, the block does nothing when time passes.
     * You can add behavior here if you want the block to be animated.
     */
    @Override
    public void timePassed() {
        // Currently, the block does nothing when time passes.
        // You can add behavior here if you want the block to be animated.
    }

    /**
     * Adds this block to the game by registering it as a sprite and collidable object.
     *
     * @param game The game to which this block should be added.
     */
    public void addToGame(Game game) {
        game.addSprite(this);
        game.addCollidable(this);
    }

    /**
     * Adds a Hit.HitListener to the list of listeners that are notified when a hit event occurs.
     *
     * @param hl The Hit.HitListener to be added to the list of listeners.
     */
    public void addHitListener(HitListener hl) {
        this.hitListeners.add(hl);
    }

    /**
     * Removes a Hit.HitListener from the list of listeners so it will no longer receive hit events.
     *
     * @param hl The Hit.HitListener to be removed from the list of listeners.
     */
    public void removeHitListener(HitListener hl) {
        this.hitListeners.remove(hl);
    }

    /**
     * Notifies all registered HitListeners of a hit event.
     * A copy of the hitListeners list is created to avoid ConcurrentModificationException
     * during iteration if the listeners are modified.
     *
     * @param hitter The Sprites.Ball that caused the hit event.
     */
    public void notifyHit(Ball hitter) {
        // Make a copy of the hitListeners before iterating over them.
        List<HitListener> listeners = new ArrayList<>(this.hitListeners);
        // Notify all listeners about a hit event:
        for (HitListener hl : listeners) {
            hl.hitEvent(this, hitter);
        }
    }

    /**
     * Check if the color of the specified ball matches the color of the block.
     * If the colors match, it returns true; otherwise, it returns false.
     *
     * @param ball The Sprites.Ball object whose color is to be compared with the block's color.
     * @return true if the ball's color matches the block's color; false otherwise.
     */
    public boolean ballColorMatch(Ball ball) {
        if (ball.getColor().equals(this.color)) {
            return true;
        }
        return false;
    }

    /**
     * Removes this block from the game by removing it from both the Collidables and Sprites lists.
     *
     * @param game The `Game.Game` instance from which the block should be removed.
     */
    public void removeFromGame(Game game) {
        game.removeCollidable(this);
        game.removeSprite(this);
    }
}

