// 211721477 Omri Nahum
package Geometry;

import Other.MathComp;

/**
 * Represents a point in 2D space with x and y coordinates.
 */
public class Point {
    private double x;  // X-coordinate of the point
    private double y;  // Y-coordinate of the point

    /**
     * Constructs a point with the specified x and y coordinates.
     *
     * @param x The x-coordinate of the point.
     * @param y The y-coordinate of the point.
     */
    public Point(double x, double y) {
        // Fields to store the x and y coordinate of the point
        this.x = x;
        this.y = y;
    }

    /**
     * Calculates the Euclidean distance between this point and another point.
     *
     * @param other The other point.
     * @return The distance between this point and the other point.
     */
    public double distance(Point other) {
        // Using the distance formula: sqrt((x2 - x1)^2 + (y2 - y1)^2)
        return Math.sqrt(Math.pow(this.x - other.x, 2) + Math.pow(this.y - other.y, 2));
    }

    /**
     * Checks if this point is equal to another point.
     *
     * @param other The other point to compare.
     * @return true if the points are equal, false otherwise.
     */
    public boolean equals(Point other) {
        // Comparing x and y coordinates with epsilon
        return (MathComp.compareDoubles(this.x, other.x) && MathComp.compareDoubles(this.y, other.y));
    }

    /**
     * Getter method to retrieve the x-coordinate of the point.
     *
     * @return The x-coordinate of the point.
     */
    public double getX() {
        return this.x;
    }

    /**
     * Getter method to retrieve the y-coordinate of the point.
     *
     * @return The y-coordinate of the point.
     */
    public double getY() {
        return this.y;
    }
}
