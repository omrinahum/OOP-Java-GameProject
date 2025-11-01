// 211721477 Omri Nahum
package Sprites;

import Geometry.Point;

/**
 * The Sprites.Velocity class specifies the change in position on the `x` and `y` axes.
 */
public class Velocity {
    static final double DEFAULT_DX = 0;   // Default velocity component along the x-axis
    static final double DEFAULT_DY = 0;   // Default velocity component along the y-axis

    private double dx;   // Sprites.Velocity component along the x-axis
    private double dy;   // Sprites.Velocity component along the y-axis

    /**
     * Constructs a Sprites.Velocity object with specified dx and dy.
     *
     * @param dx The change in position on the x-axis.
     * @param dy The change in position on the y-axis.
     */
    public Velocity(double dx, double dy) {
        this.dx = dx;
        this.dy = dy;
    }

    /**
     * Constructs a Sprites.Velocity object with default dx and dy values.
     */
    public Velocity() {
        this.dx = DEFAULT_DX;
        this.dy = DEFAULT_DY;
    }

    /**
     * Creates a Sprites.Velocity object from an angle and speed.
     *
     * @param angle The angle of movement in degrees.
     * @param speed The speed of movement.
     * @return A new Sprites.Velocity object with calculated dx and dy.
     */
    public static Velocity fromAngleAndSpeed(double angle, double speed) {
        // Calculate the change in x,y (dx,dy) based on the angle and speed
        double dx = speed * Math.sin(Math.toRadians(angle));
        double dy = -speed * Math.cos(Math.toRadians(angle));
        return new Velocity(dx, dy);
    }

    /**
     * Gets the change in position on the x-axis.
     *
     * @return The dx value.
     */
    public double getDx() {
        return this.dx;
    }

    /**
     * Gets the change in position on the y-axis.
     *
     * @return The dy value.
     */
    public double getDy() {
        return this.dy;
    }


    /**
     * Calculates the speed magnitude from the current dx and dy components of the velocity.
     *
     * @return The speed magnitude calculated as the square root of (dx^2 + dy^2).
     */
    public double getSpeed() {
        return Math.sqrt(dx * dx + dy * dy);
    }

    /**
     * Applies the velocity to a given point and returns a new point.
     *
     * @param p The point to which the velocity is applied.
     * @return A new point with updated position (x+dx, y+dy).
     */
    public Point applyToPoint(Point p) {
        int newX = (int) (p.getX() + dx);
        int newY = (int) (p.getY() + dy);
        return new Point(newX, newY);
    }
}




