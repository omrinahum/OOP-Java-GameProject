// 211721477 Omri Nahum
package Sprites;

import Collidables.Collidable;
import Collidables.CollisionInfo;
import Game.Game;
import Game.GameEnvironment;
import Geometry.Line;
import Geometry.Point;
import Geometry.Rectangle;
import Other.MathComp;
import biuoop.DrawSurface;

import java.awt.Color;

/**
 * Represents a ball object with a center point, radius, color, and velocity.
 * The ball is also constrained within specified bounds.
 */
public class Ball implements Sprite {
    private Point center;                  // The center point of the ball
    private int r;                         // The radius of the ball
    private Color color;                   // The color of the ball
    private Velocity v;                    // The velocity of the ball
    private GameEnvironment gameEnvironment;  // The game environment which defines the boundaries for the ball


    /**
     * Constructor for creating a Sprites.Ball object with default velocity.
     *
     * @param center          The center point of the ball.
     * @param r               The radius of the ball.
     * @param color           The color of the ball.
     * @param gameEnvironment The game environment of the ball .
     */
    public Ball(Point center, int r, java.awt.Color color, GameEnvironment gameEnvironment) {
        this.center = center;
        this.r = r;
        this.color = color;
        // Initialize the velocity with default values
        this.v = new Velocity();
        this.gameEnvironment = gameEnvironment;
    }


    /**
     * Constructor for creating a Sprites.Ball object with specified velocity.
     *
     * @param center          The center point of the ball.
     * @param r               The radius of the ball.
     * @param color           The color of the ball.
     * @param v               The velocity of the ball.
     * @param gameEnvironment The game environment of the ball.
     */
    public Ball(Point center, int r, java.awt.Color color, Velocity v, GameEnvironment gameEnvironment) {
        this.center = center;
        this.r = r;
        this.color = color;
        this.v = v;
        this.gameEnvironment = gameEnvironment;
    }

    /**
     * Retrieves the x-coordinate of the center of the ball.
     *
     * @return The x-coordinate of the center of the ball.
     */
    public int getX() {
        return (int) this.center.getX(); // Casting the x-coordinate to an integer
    }

    /**
     * Retrieves the y-coordinate of the center of the ball.
     *
     * @return The y-coordinate of the center of the ball.
     */
    public int getY() {
        return (int) this.center.getY(); // Casting the y-coordinate to an integer
    }

    /**
     * Retrieves the size (radius) of the ball.
     *
     * @return The size (radius) of the ball.
     */
    public int getSize() {
        return this.r;
    }

    /**
     * Retrieves the color of the ball.
     *
     * @return The color of the ball.
     */
    public java.awt.Color getColor() {
        return this.color;
    }

    /**
     * Returns the current center point of the ball.
     *
     * @return a Geometry.Point representing the center of the ball.
     */
    public Point getCenter() {
        return this.center;
    }

    /**
     * Sets the velocity of the ball.
     *
     * @param v The velocity to set.
     */
    public void setVelocity(Velocity v) {
        this.v = v;
    }

    /**
     * Sets the color of the object.
     *
     * @param color The new color to set for the object.
     */
    public void setColor(java.awt.Color color) {
        this.color = color;
    }


    /**
     * Sets the velocity of the ball with individual components.
     *
     * @param dx The horizontal component of the velocity.
     * @param dy The vertical component of the velocity.
     */
    public void setVelocity(double dx, double dy) {
        this.v = new Velocity(dx, dy);
    }

    /**
     * Retrieves the velocity of the ball.
     *
     * @return The velocity of the ball.
     */
    public Velocity getVelocity() {
        return this.v;
    }


    /**
     * Computes the trajectory of the ball based on its current velocity and center point.
     *
     * @return a Geometry.Line representing the trajectory from the current center to the endpoint
     * calculated using the current velocity.
     */
    public Line computeTrajectory() {
        Point endPoint = this.v.applyToPoint(this.center);
        return new Line(this.center, endPoint);
    }

    /**
     * Moves the ball one step in its current direction. If the ball's trajectory intersects
     * with any collidable object, the ball's position is updated to just before the collision
     * point, and its velocity is updated based on the collision. If there is no collision,
     * the ball moves to the end of its trajectory.
     */
    public void moveOneStep() {
        // Compute the ball trajectory
        Line trajectory = this.computeTrajectory();
        // Check if moving on this trajectory will hit anything
        CollisionInfo collisionInfo = this.gameEnvironment.getClosestCollision(trajectory);
        // If no collision, move the ball to the end of the trajectory
        if (collisionInfo == null) {
            this.center = this.getVelocity().applyToPoint(this.center);
        } else {
            Point collisionPoint = collisionInfo.collisionPoint();
            Collidable collisionObject = collisionInfo.collisionObject();
            this.center = new Point(collisionPoint.getX() - 0.2 * this.v.getDx(),
                    collisionPoint.getY() - 0.2 * this.v.getDy());
            this.setVelocity(collisionObject.hit(collisionPoint, this.v, this));
        }
    }


    /**
     * Checks if the center of this object, considering its radius, is inside the given rectangle.
     *
     * @param rect The rectangle to check against.
     * @return true if the center of the object is inside the rectangle boundary considering its radius
     * false otherwise.
     */
    public boolean isInsideRect(Rectangle rect) {
        // Get the coordinates of the point
        double x = this.center.getX();
        double y = this.center.getY();
        // Get the boundaries of the rectangle
        double minX = rect.getUpperLeft().getX();
        double minY = rect.getUpperLeft().getY();
        double maxX = minX + rect.getWidth();
        double maxY = minY + rect.getHeight();
        // Check if the point with radius r is inside the rectangle boundary
        return (MathComp.isGreatOrEq(x + this.r, minX) && MathComp.isLessOrEq(x - this.r, maxX)
                && MathComp.isGreatOrEq(y + this.r, minY) && MathComp.isLessOrEq(y - this.r, maxY));
    }


    /**
     * Draws the ball on the given DrawSurface.
     *
     * @param surface The DrawSurface to draw the ball on.
     */
    @Override
    public void drawOn(DrawSurface surface) {
        // Set the color of the surface to the color of the ball
        surface.setColor(this.getColor());
        // Fill a circle with the center coordinates and size of the ball
        surface.fillCircle((int) this.center.getX(), (int) this.center.getY(), this.getSize());
        // Draw a red point inside the ball
        surface.setColor(Color.RED);
        surface.drawCircle((int) this.center.getX(), (int) this.center.getY(), 1);

    }

    /**
     * Updates the state of the ball by moving it one step.
     * This method is called to indicate that time has passed for the ball.
     */
    @Override
    public void timePassed() {
        this.moveOneStep();
    }

    /**
     * Adds this ball to the specified game.
     *
     * @param game the game to which this ball will be added
     */
    public void addToGame(Game game) {
        game.addSprite(this);
    }

}


