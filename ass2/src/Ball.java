// 211721477 Omri Nahum

import biuoop.DrawSurface;
import java.awt.Color;

/**
 * Represents a ball object with a center point, radius, color, and velocity.
 * The ball is also constrained within specified bounds.
 */
public class Ball {
    // Default width and height for the boundary within which the ball can move and for the gray and yellow rectangles
    static final int DEFAULT_WIDTH = 800;
    static final int DEFAULT_HEIGHT = 600;
    static final int GREY_REC_X1 = 50;
    static final int GREY_REC_Y1 = 50;
    static final int GREY_REC_X2 = 500;
    static final int GREY_REC_Y2 = 500;
    static final int YELLOW_REC_X1 = 450;
    static final int YELLOW_REC_Y1 = 450;
    static final int YELLOW_REC_X2 = 600;
    static final int YELLOW_REC_Y2 = 600;


    // Fields to store the center point, radius, color, and velocity of the ball
    private Point center;
    private int r; // Radius of the ball
    private Color color;
    private Velocity v; // Velocity of the ball
    // Fields to define the boundaries within which the ball can move
    private int lowBX;
    private int lowBY;
    private int highBX;
    private int highBY;


    /**
     * Constructor for creating a Ball object with default velocity.
     *
     * @param center The center point of the ball.
     * @param r      The radius of the ball.
     * @param color  The color of the ball.
     */
    public Ball(Point center, int r, java.awt.Color color) {
        this.center = center;
        this.r = r;
        this.color = color;
        // Initialize the velocity with default values
        this.v = new Velocity();
        // Initialize the ball bounds with default values
        this.lowBX = 0;
        this.lowBY = 0;
        this.highBX = DEFAULT_WIDTH;
        this.highBY = DEFAULT_HEIGHT;
    }


    /**
     * Constructor for creating a Ball object with specified velocity.
     *
     * @param center The center point of the ball.
     * @param r      The radius of the ball.
     * @param color  The color of the ball.
     * @param v      The velocity of the ball.
     */
    public Ball(Point center, int r, java.awt.Color color, Velocity v) {
        this.center = center;
        this.r = r;
        this.color = color;
        this.v = v;
        // Initialize the ball bounds with default values
        this.lowBX = 0;
        this.lowBY = 0;
        this.highBX = DEFAULT_WIDTH;
        this.highBY = DEFAULT_HEIGHT;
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
     * Sets the velocity of the ball.
     *
     * @param v The velocity to set.
     */
    public void setVelocity(Velocity v) {
        this.v = v;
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
     * Sets the bounds for the Ball object's movement.
     *
     * @param lowBX  The lower bound for the x-coordinate.
     * @param lowBY  The lower bound for the y-coordinate.
     * @param highBX The upper bound for the x-coordinate.
     * @param highBY The upper bound for the y-coordinate.
     */
    public void setBounds(int lowBX, int lowBY, int highBX, int highBY) {
        this.lowBX = lowBX;
        this.lowBY = lowBY;
        this.highBX = highBX;
        this.highBY = highBY;
    }


    /**
     * Moves the ball one step according to its current velocity, within boundaries.
     * If the ball reaches the left or right boundary, its horizontal velocity is adjusted.
     * If the ball reaches the top or bottom boundary, its vertical velocity is adjusted.
     */
    public void moveOneStep() {
        // Calculate the next position of the ball
        Point nextPosition = this.getVelocity().applyToPoint(this.center);
        // Check if the next position exceeds the boundaries and adjust velocity accordingly
        if (nextPosition.getX() - this.getSize() < this.lowBX) {
            this.setVelocity(new Velocity(Math.abs(this.v.getDx()), this.v.getDy()));
        }
        if (nextPosition.getX() + this.getSize() > this.highBX) {
            this.setVelocity(new Velocity(-(Math.abs(this.v.getDx())), this.v.getDy()));
        }
        if (nextPosition.getY() - this.getSize() < this.lowBY) {
            this.setVelocity(new Velocity(this.v.getDx(), Math.abs(this.v.getDy())));
        }
        if (nextPosition.getY() + this.getSize() > this.highBY) {
            this.setVelocity(new Velocity(this.v.getDx(), -(Math.abs(this.v.getDy()))));
        }
        // Update the position of the ball
        this.center = this.getVelocity().applyToPoint(this.center);
    }

    /**
     * Moves the ball one step based on its current velocity, adjusting for boundaries
     * and avoiding specified rectangular areas.
     * If the ball reaches the left or right boundary, its horizontal velocity is adjusted.
     * If the ball reaches the top or bottom boundary, its vertical velocity is adjusted.
     */
    public void moveOneStepNoRect() {
        // Calculate the next position based on the current velocity
        Point nextPosition = this.getVelocity().applyToPoint(this.center);
        // Adjust velocity if the next position exceeds the boundaries
        if (nextPosition.getX() - this.getSize() < this.lowBX) {
            this.setVelocity(new Velocity(Math.abs(this.v.getDx()), this.v.getDy()));
        }
        if (nextPosition.getX() + this.getSize() > this.highBX) {
            this.setVelocity(new Velocity(-(Math.abs(this.v.getDx())), this.v.getDy()));
        }
        if (nextPosition.getY() - this.getSize() < this.lowBY) {
            this.setVelocity(new Velocity(this.v.getDx(), Math.abs(this.v.getDy())));
        }
        if (nextPosition.getY() + this.getSize() > this.highBY) {
            this.setVelocity(new Velocity(this.v.getDx(), -(Math.abs(this.v.getDy()))));
        }
        // Check and avoid rectangles bounds
        rectBound(GREY_REC_X1, GREY_REC_Y1, GREY_REC_X2, GREY_REC_Y2, nextPosition);
        rectBound(YELLOW_REC_X1, YELLOW_REC_Y1, YELLOW_REC_X2, YELLOW_REC_Y2, nextPosition);
        // Update the center of the ball to the next position
        this.center = this.getVelocity().applyToPoint(this.center);
    }

    /**
     * Adjusts the ball's velocity if its next position is inside a specified rectangle boundary.
     *
     * @param lowBX  The lower bound for the x-coordinate of the rectangle.
     * @param lowBY  The lower bound for the y-coordinate of the rectangle.
     * @param highBX The upper bound for the x-coordinate of the rectangle.
     * @param highBY The upper bound for the y-coordinate of the rectangle.
     * @param p      The next position of the ball.
     */
    public void rectBound(int lowBX, int lowBY, int highBX, int highBY, Point p) {
        // Check if the next position of the ball is inside the specified rectangle
        if (isInsideRect(p.getX(), p.getY(), lowBX, lowBY, highBX, highBY, this.getSize())) {
            // Adjust the ball's velocity if its next position is inside the rectangle
            if (this.center.getX() < lowBX) {
                this.setVelocity(new Velocity(-Math.abs(this.v.getDx()), this.v.getDy()));
            }
            if (this.center.getX() > highBX) {
                this.setVelocity(new Velocity((Math.abs(this.v.getDx())), this.v.getDy()));
            }
            if (this.center.getY() < lowBY) {
                this.setVelocity(new Velocity(this.v.getDx(), -Math.abs(this.v.getDy())));
            }
            if (this.center.getY() > highBY) {
                this.setVelocity(new Velocity(this.v.getDx(), Math.abs(this.v.getDy())));
            }
        }
    }

    /**
     * Checks if a point with a given radius is inside a specified rectangle boundary.
     *
     * @param x    The x-coordinate of the point.
     * @param y    The y-coordinate of the point.
     * @param minX The minimum x-coordinate of the rectangle boundary.
     * @param minY The minimum y-coordinate of the rectangle boundary.
     * @param maxX The maximum x-coordinate of the rectangle boundary.
     * @param maxY The maximum y-coordinate of the rectangle boundary.
     * @param r    The radius of the point (used for collision detection).
     * @return True if the point is inside the rectangle boundary, false otherwise.
     */
    public static boolean isInsideRect(double x, double y, double minX, double minY, double maxX, double maxY, int r) {
        // Check if the point with radius r is inside the rectangle boundary
        return (MathComp.isGreatOrEq(x + r, minX) && MathComp.isLessOrEq(x - r, maxX)
                && MathComp.isGreatOrEq(y + r, minY) && MathComp.isLessOrEq(y - r, maxY));
    }

    /**
     * Draws the ball on the given DrawSurface.
     *
     * @param surface The DrawSurface to draw the ball on.
     */
    public void drawOn(DrawSurface surface) {
        // Set the color of the surface to the color of the ball
        surface.setColor(this.getColor());
        // Fill a circle with the center coordinates and size of the ball
        surface.fillCircle((int) this.center.getX(), (int) this.center.getY(), this.getSize());
    }
}



