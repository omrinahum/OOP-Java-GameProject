//211721477 Omri Nahum
package Geometry;

import java.util.ArrayList;
import java.util.List;

/**
 * The Geometry.Rectangle class represents a rectangle defined by its upper-left point,
 * width, and height.
 */
public class Rectangle {
    private Point upperLeft;  // The upper-left corner of the rectangle
    private double width;     // The width of the rectangle
    private double height;    // The height of the rectangle

    /**
     * Constructs a new rectangle with specified location, width, and height.
     *
     * @param upperLeft the upper-left point of the rectangle.
     * @param width     the width of the rectangle.
     * @param height    the height of the rectangle.
     */
    public Rectangle(Point upperLeft, double width, double height) {
        this.upperLeft = upperLeft;
        this.width = width;
        this.height = height;
    }

    /**
     * Returns the width of the rectangle.
     *
     * @return the width of the rectangle.
     */
    public double getWidth() {
        return width;
    }

    /**
     * Returns the height of the rectangle.
     *
     * @return the height of the rectangle.
     */
    public double getHeight() {
        return height;
    }


    /**
     * Returns the upper-left point of the rectangle.
     *
     * @return the upper-left point of the rectangle.
     */
    public Point getUpperLeft() {
        return upperLeft;
    }

    /**
     * Returns the top edge of the rectangle as a Geometry.Line.
     *
     * @return the top edge of the rectangle.
     */
    public Line getTopEdge() {
        return new Line(upperLeft, new Point(upperLeft.getX() + width, upperLeft.getY()));
    }

    /**
     * Returns the bottom edge of the rectangle as a Geometry.Line.
     *
     * @return the bottom edge of the rectangle.
     */
    public Line getBottomEdge() {
        return new Line(new Point(upperLeft.getX(), upperLeft.getY() + height),
                new Point(upperLeft.getX() + width, upperLeft.getY() + height));
    }

    /**
     * Returns the left edge of the rectangle as a Geometry.Line.
     *
     * @return the left edge of the rectangle.
     */
    public Line getLeftEdge() {
        return new Line(upperLeft, new Point(upperLeft.getX(), upperLeft.getY() + height));
    }

    /**
     * Returns the right edge of the rectangle as a Geometry.Line.
     *
     * @return the right edge of the rectangle.
     */
    public Line getRightEdge() {
        return new Line(new Point(upperLeft.getX() + width, upperLeft.getY()),
                new Point(upperLeft.getX() + width, upperLeft.getY() + height));
    }

    /**
     * Returns a list of all edges of the rectangle.
     *
     * @return a list of all edges of the rectangle.
     */
    public List<Line> getEdges() {
        List<Line> edges = new ArrayList<>();
        edges.add(getTopEdge());
        edges.add(getBottomEdge());
        edges.add(getLeftEdge());
        edges.add(getRightEdge());
        return edges;
    }


    /**
     * Returns a (possibly empty) list of intersection points with the specified line.
     *
     * @param line the line to check for intersections with.
     * @return a list of intersection points with the specified line.
     */
    public List<Point> intersectionPoints(Line line) {
        List<Point> intPoints = new ArrayList<>();
        // Check each edge of the rectangle for intersection with the given line
        for (Line edge : getEdges()) {
            Point intersection = line.intersectionWith(edge);
            if (intersection != null) {
                intPoints.add(intersection);
            }
        }
        return intPoints;
    }
}



