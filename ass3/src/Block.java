//211721477 Omri Nahum

import biuoop.DrawSurface;

import java.awt.Color;

/**
 * The Block class represents a block in the game that can be collided with and drawn on the screen.
 * It extends the Rectangle class and implements the Collidable and Sprite interfaces.
 */
public class Block extends Rectangle implements Collidable, Sprite {
    private Point upperLeft;  // The upper-left corner of the block
    private double width;     // The width of the block
    private double height;    // The height of the block
    private Color color;      // The color of the block

    /**
     * Constructs a Block with the specified location, width, and height, using black as the default color.
     *
     * @param upperLeft The upper-left point of the block.
     * @param width     The width of the block.
     * @param height    The height of the block.
     */
    public Block(Point upperLeft, double width, double height) {
        super(upperLeft, width, height);
        this.color = Color.black;
    }

    /**
     * Constructs a Block with the specified location, width, height, and color.
     *
     * @param upperLeft The upper-left point of the block.
     * @param width     The width of the block.
     * @param height    The height of the block.
     * @param color     The color of the block.
     */
    public Block(Point upperLeft, double width, double height, Color color) {
        super(upperLeft, width, height);
        this.color = color;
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
     * @return the Rectangle that represents the collision shape of the block.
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
    public Velocity hit(Point collisionPoint, Velocity currentVelocity) {
        // Get the edges of the rectangle
        Line topEdge = this.getTopEdge();
        Line bottomEdge = this.getBottomEdge();
        Line leftEdge = this.getLeftEdge();
        //Line rightEdge = this.getRightEdge();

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
        // if (rightEdge.isOnLine(collisionPoint.getX(), collisionPoint.getY())) {
        return new Velocity(Math.abs(currentVelocity.getDx()), currentVelocity.getDy());
        //}
        // If the collision point is exactly on a corner, invert both dx and dy
        // return new Velocity(-currentVelocity.getDx(), -currentVelocity.getDy());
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
}
