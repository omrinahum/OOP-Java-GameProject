//211721477 Omri Nahum
package Collidables;

import Game.GameEnvironment;
import Geometry.Point;
import Geometry.Rectangle;
import Other.MathComp;
import Sprites.Ball;
import Sprites.Sprite;
import Sprites.Velocity;
import Game.Game;
import biuoop.DrawSurface;
import biuoop.KeyboardSensor;

import java.awt.Color;
import java.util.List;

/**
 * The Collidables.Paddle class represents a player-controlled paddle in a game.
 * It implements both the Sprites.Sprite and Collidables.Collidable interfaces.
 */
public class Paddle implements Sprite, Collidable {
    static final double BOUNDS_WIDTH = 10;    // Width of the paddle's bounds
    static final int PADDLE_SPEED = 6;        // Speed at which the paddle moves

    private biuoop.KeyboardSensor keyboard;   // Keyboard sensor used to control the paddle
    private Rectangle rect;                   // Rectangular shape of the paddle
    private Color color;                      // Color of the paddle
    private int moveStep;                     // Pixels the paddle moves per key press
    private double screenWidth;               // Width of the game screen
    private GameEnvironment gameEnvironment;  // Game.Game environment containing collidables


    /**
     * Constructor for creating a new Collidables.Paddle.
     *
     * @param keyboard    The keyboard sensor used to control the paddle.
     * @param rect        The rectangular shape of the paddle.
     * @param color       The color of the paddle.
     * @param screenWidth The width of the game screen.
     */
    public Paddle(KeyboardSensor keyboard, Rectangle rect, Color color, double screenWidth) {
        this.keyboard = keyboard;
        this.rect = rect;
        this.color = color;
        this.moveStep = PADDLE_SPEED;
        this.screenWidth = screenWidth;
        this.gameEnvironment = new GameEnvironment();
    }

    /**
     * Sets the game environment for the paddle.
     *
     * @param gameEnvironment The game environment to set.
     */
    public void setGameEnvironment(GameEnvironment gameEnvironment) {
        this.gameEnvironment = gameEnvironment;
    }

    /**
     * Checks if the paddle going to collide with any ball in the game environment if the moves any direction.
     *
     * @return true if the paddle collides with any ball, false otherwise.
     */
    public boolean isCollideWithBall() {
        double leftX = rect.getUpperLeft().getX() - moveStep;
        double rightX = rect.getUpperLeft().getX() + moveStep;
        double y = rect.getUpperLeft().getY();
        // Adjust left and right x coordinates based on screen bounds
        if (leftX < BOUNDS_WIDTH) {
            leftX = leftX + screenWidth - rect.getWidth() - BOUNDS_WIDTH;
        }
        if (rightX + rect.getWidth() > screenWidth - BOUNDS_WIDTH) {
            rightX = rightX - screenWidth + rect.getWidth() + BOUNDS_WIDTH;
        }
        // Create rectangles representing the paddle's left and right possible next move
        Rectangle leftRect = new Rectangle(new Point(leftX, y), rect.getWidth(), rect.getHeight());
        Rectangle rightRect = new Rectangle(new Point(rightX, y), rect.getWidth(), rect.getHeight());
        // Check each ball to see if it collides with either leftRect or rightRect
        List<Ball> bList = this.gameEnvironment.getBalls();
        for (Ball b : bList) {
            if (b.isInsideRect(leftRect) || b.isInsideRect(rightRect)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Moves the paddle left by 'moveStep' pixels, wrapping around the screen if necessary.
     */
    public void moveLeft() {
        double newX = rect.getUpperLeft().getX() - moveStep;
        // Check if moving left would cause a collision with any ball
        if (isCollideWithBall()) {
            // If collision detected, exit the method early and don't let the paddle move - doing so to prevent bugs.
            return;
        }
        // Adjust newX to handle screen wrapping (left edge)
        if (newX < BOUNDS_WIDTH) {
            newX = newX + screenWidth - rect.getWidth() - 2 * BOUNDS_WIDTH;
        }
        this.rect = new Rectangle(new Point(newX, rect.getUpperLeft().getY()), rect.getWidth(), rect.getHeight());
    }

    /**
     * Moves the paddle right by 'moveStep' pixels, wrapping around the screen if necessary.
     */
    public void moveRight() {
        double newX = rect.getUpperLeft().getX() + moveStep;
        // Check if moving left would cause a collision with any ball
        if (isCollideWithBall()) {
            // If collision detected, exit the method early and don't let the paddle move - doing so prevent bugs.
            return;
        }
        // Adjust newX to handle screen wrapping (right edge)
        if (newX + rect.getWidth() > screenWidth - BOUNDS_WIDTH) {
            newX = newX - screenWidth + rect.getWidth() + 2 * BOUNDS_WIDTH;
        }
        this.rect = new Rectangle(new Point(newX, rect.getUpperLeft().getY()), rect.getWidth(), rect.getHeight());
    }

    // Sprites.Sprite

    /**
     * Implements the timePassed method from the Sprites.Sprite interface.
     * Moves the paddle left or right based on the user's keyboard input.
     */
    @Override
    public void timePassed() {
        if (keyboard.isPressed(KeyboardSensor.LEFT_KEY)) {
            this.moveLeft();
        }
        if (keyboard.isPressed(KeyboardSensor.RIGHT_KEY)) {
            this.moveRight();
        }
    }

    /**
     * Implements the drawOn method from the Sprites.Sprite interface.
     * Draws the paddle on the given DrawSurface.
     *
     * @param d The DrawSurface on which to draw the paddle.
     */
    @Override
    public void drawOn(DrawSurface d) {
        d.setColor(color);
        d.fillRectangle((int) rect.getUpperLeft().getX(), (int) rect.getUpperLeft().getY(),
                (int) rect.getWidth(), (int) rect.getHeight());
        d.setColor(Color.BLACK);
        d.drawRectangle((int) rect.getUpperLeft().getX(), (int) rect.getUpperLeft().getY(),
                (int) rect.getWidth(), (int) rect.getHeight());
    }


    /**
     * Implements the getCollisionRectangle method from the Collidables.Collidable interface.
     * Returns the collision rectangle of the paddle.
     *
     * @return The collision rectangle of the paddle.
     */
    @Override
    public Rectangle getCollisionRectangle() {
        return this.rect;
    }

    /**
     * Implements the hit method from the Collidables.Collidable interface.
     * Determines the new velocity of a ball after hitting the paddle.
     *
     * @param collisionPoint  The point where the collision occurred.
     * @param currentVelocity The current velocity of the colliding object.
     * @return The new velocity of the colliding object after the collision.
     */
    @Override
    public Velocity hit(Point collisionPoint, Velocity currentVelocity, Ball hitter) {
        double regWidth = rect.getWidth() / 5;
        double xDiff = collisionPoint.getX() - rect.getUpperLeft().getX();
        double yDiff = collisionPoint.getY() - rect.getUpperLeft().getY();
        // Check if the collision is on the sides of the paddle
        if (MathComp.compareDoubles(xDiff, 0)) {
            return new Velocity(-Math.abs(currentVelocity.getDx()), -Math.abs(currentVelocity.getDy()));
        }
        if (MathComp.compareDoubles(xDiff, rect.getWidth())) {
            return new Velocity(Math.abs(currentVelocity.getDx()), Math.abs(currentVelocity.getDy()));
        }
        // Check if the collision is on the bottom of the paddle
        if (MathComp.compareDoubles(yDiff, rect.getHeight())) {
            return new Velocity(currentVelocity.getDx(), Math.abs(currentVelocity.getDy()));
        }
        // Determine which region the collisionPoint is in
        int region = (int) (xDiff / regWidth) + 1;
        double speed = currentVelocity.getSpeed();
        double angle;
        switch (region) {
            case 1:
                angle = 300;
                break;
            case 2:
                angle = 330;
                break;
            case 4:
                angle = 30;
                break;
            case 5:
                angle = 60;
                break;
            case 3:
            default:
                // Region 3, or any other case, just reverse the vertical direction
                return new Velocity(currentVelocity.getDx(), -currentVelocity.getDy());
        }
        return Velocity.fromAngleAndSpeed(angle, speed);
    }

    /**
     * Adds this paddle to the game, registering it as both a sprite and a collidable object.
     *
     * @param g The game in which to add this paddle.
     */
    public void addToGame(Game g) {
        g.addSprite(this);
        g.addCollidable(this);
    }
}