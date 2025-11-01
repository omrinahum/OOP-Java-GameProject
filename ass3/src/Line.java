// 211721477 Omri Nahum

import java.util.List;

/**
 * Represents a line segment defined by two points: start and end.
 */
public class Line {
    private Point start;  // The starting point of the line segment
    private Point end;    // The ending point of the line segment

    /**
     * Constructs a line segment with the specified start and end points.
     *
     * @param start The start point of the line.
     * @param end   The end point of the line.
     */
    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    /**
     * Constructs a line segment with the specified coordinates of start and end points.
     *
     * @param x1 The x-coordinate of the start point.
     * @param y1 The y-coordinate of the start point.
     * @param x2 The x-coordinate of the end point.
     * @param y2 The y-coordinate of the end point.
     */
    public Line(double x1, double y1, double x2, double y2) {
        this.start = new Point(x1, y1);
        this.end = new Point(x2, y2);
    }

    /**
     * Calculates the length of the line segment.
     *
     * @return The length of the line segment.
     */
    public double length() {
        return start.distance(end);
    }

    /**
     * Returns the middle point of the line segment.
     *
     * @return The middle point of the line segment.
     */
    public Point middle() {
        double x1 = (start.getX() + end.getX()) / 2;
        double y1 = (start.getY() + end.getY()) / 2;
        return new Point(x1, y1);
    }

    /**
     * Returns the start point of the line segment.
     *
     * @return The start point of the line segment.
     */
    public Point start() {
        return this.start;
    }

    /**
     * Returns the end point of the line segment.
     *
     * @return The end point of the line segment.
     */
    public Point end() {
        return this.end;
    }

    /**
     * Checks if this line segment intersects with another line segment.
     *
     * @param other The other line segment to check intersection with.
     * @return true if the line segments intersect, false otherwise.
     */
    public boolean isIntersecting(Line other) {
        double m1 = this.getSlope();
        double m2 = other.getSlope();
        // If the slopes are equal
        if (MathComp.compareDoubles(m1, m2)) {
            // If the lines overlap, they intersect
            if (this.isOverlapping(other)) {
                return true;
            }
            // If the lines are equal, they intersect
            if (this.equals(other)) {
                return true;
            }
        }
        // If the lines have different slopes, check if they intersect at a point
        return (this.intersectionWith(other) != null);
    }

    /**
     * Calculates the slope of the line.
     *
     * @return The slope of the line, or Double.POSITIVE_INFINITY if the line is vertical.
     */
    private double getSlope() {
        // If the line is vertical, return positive infinity
        if (MathComp.compareDoubles(this.end.getX(), this.start.getX())) {
            return Double.POSITIVE_INFINITY;
        }
        // Calculate and return the slope of the line
        return (this.end.getY() - this.start.getY()) / (this.end.getX() - this.start.getX());
    }

    /**
     * Calculates the y-intercept of the line.
     *
     * @return The y-intercept of the line.
     */
    private double getIntercept() {
        // Calculate and return the y-intercept of the line using the formula: y = mx + c
        return start.getY() - getSlope() * start.getX();
    }

    /**
     * Checks if a point lies on the line segment.
     *
     * @param x The x-coordinate of the point.
     * @param y The y-coordinate of the point.
     * @return true if the point lies on the line segment, false otherwise.
     */
    public boolean isOnLine(double x, double y) {
        // Check if the point's coordinates are within the range of the line segment
        return MathComp.isGreatOrEq(x, Math.min(this.start.getX(), this.end.getX()))
                && MathComp.isLessOrEq(x, Math.max(this.start.getX(), this.end.getX()))
                && MathComp.isGreatOrEq(y, Math.min(this.start.getY(), this.end.getY()))
                && MathComp.isLessOrEq(y, Math.max(this.start.getY(), this.end.getY()));
    }

    /**
     * Checks if the line segments overlap.
     *
     * @param other The other line segment to check for overlap.
     * @return true if the line segments overlap, false otherwise.
     */
    public boolean isOverlapping(Line other) {
        // Check if any end point or start point of either line segment lies on the other line segment
        if (isOnLine(other.start.getX(), other.start.getY())
                || isOnLine(other.end.getX(), other.end.getY())
                || other.isOnLine(this.start.getX(), this.start.getY())
                || other.isOnLine(this.end.getX(), this.end.getY())) {
            return true;
        }
        return false;
    }

    /**
     * Checks if one line segment continues the other line segment.
     *
     * @param other The other line segment to check continuity with.
     * @return The shared endpoint if the line segments continue, null otherwise.
     */
    public Point isContinuing(Line other) {
        /*
         Check if the start or end point of  one line segment matches a start or end point of the other
         line segment and that the other line's second point is not on the current line, and vice versa
         */
        if (this.start.equals(other.start) && !(this.isOnLine(other.end.getX(), other.end.getY()))
                && !(other.isOnLine(this.end.getX(), this.end.getY()))) {
            return this.start; // Return the shared start point if the current line's start matches the other line's
        }
        if (this.start.equals(other.end) && !(this.isOnLine(other.start.getX(), other.start.getY()))
                && !(other.isOnLine(this.end.getX(), this.end.getY()))) {
            return this.start;
        }
        if (this.end.equals(other.start) && !(this.isOnLine(other.end.getX(), other.end.getY()))
                && !(other.isOnLine(this.start.getX(), this.start.getY()))) {
            return this.end;
        }
        if (this.end.equals(other.end) && !(this.isOnLine(other.start.getX(), other.start.getY()))
                && !(other.isOnLine(this.start.getX(), this.start.getY()))) {
            return this.end;
        }
        return null;
    }

    /**
     * Checks if this line intersects with two other lines.
     *
     * @param other1 The first line to check for intersection.
     * @param other2 The second line to check for intersection.
     * @return True if this line intersects with both other lines, false otherwise.
     */
    public boolean isIntersecting(Line other1, Line other2) {
        // Return true if this line intersects with both other lines
        if (isIntersecting(other1) && isIntersecting(other2)) {
            return true;
        }
        return false;
    }

    /**
     * Returns the intersection point of two lines if they intersect at a single point,
     * and null if they have more than one intersection point, or if there is no intersection point.
     *
     * @param other The other line to intersect with.
     * @return The intersection point if the lines intersect at a single point, null otherwise.
     */
    public Point intersectionWith(Line other) {
        // Check if either line is a point and if the other line contains the point
        if (this.isItPoint()) {
            if (other.isOnLine(start.getX(), start.getY())) {
                return start;
            }
            return null;
        }
        if (other.isItPoint()) {
            if (isOnLine(other.start.getX(), other.start.getY())) {
                return other.start;
            }
            return null;
        }
        // Check if the lines are the same
        if (this.equals(other)) {
            return null;
        }
        // Calculate slopes and intercepts
        double m1 = getSlope();
        double c1 = getIntercept();
        double m2 = other.getSlope();
        double c2 = other.getIntercept();
        // Handle parallel lines
        if (MathComp.compareDoubles(m1, m2)) {
            // If this line continues from the other line
            if (this.isContinuing(other) != null) {
                return this.isContinuing(other);
            }
            // If the lines are overlapping
            if (isOverlapping(other)) {
                return null;
            }
            return null;
        }
        // Handle vertical lines
        if (m1 == Double.POSITIVE_INFINITY) {
            double x = start.getX();
            double y = m2 * x + c2;
            if (isOnLine(x, y) && other.isOnLine(x, y)) {
                return new Point(x, y);
            }
        } else if (m2 == Double.POSITIVE_INFINITY) {
            double x = other.start.getX();
            double y = m1 * x + c1;
            if (isOnLine(x, y) && other.isOnLine(x, y)) {

                return new Point(x, y);
            }
        }
        // Calculate intersection point
        double x1 = (c2 - c1) / (m1 - m2);
        double y1 = m1 * x1 + c1;
        // Check if the intersection point lies on both line segments
        if (isOnLine(x1, y1) && other.isOnLine(x1, y1)) {
            return new Point(x1, y1);
        }
        return null;
    }

    /**
     * Checks if two lines are equal.
     *
     * @param other The other line to compare with.
     * @return True if the lines are equal, false otherwise.
     */
    public boolean equals(Line other) {
        // Check if both lines have the same start and end points, or if their start and end points are reversed
        return ((this.start.equals(other.start) && this.end().equals(other.end))
                || (this.start.equals(other.end) && this.end().equals(other.start)));
    }

    /**
     * Checks if this line is actually a point (start and end points are the same).
     *
     * @return True if this line is a point, false otherwise.
     */
    public boolean isItPoint() {
        // Return true if the start and end points are the same
        if (start.equals(end)) {
            return true;
        }
        return false;
    }

    /**
     * Checks if the three lines form a triangle.
     *
     * @param other1 The first line.
     * @param other2 The second line.
     * @return True if the lines form a triangle, false otherwise.
     */
    public boolean isTriangle(Line other1, Line other2) {
        // Return true if all three lines intersect with each other
        if (isIntersecting(other1, other2) && other1.isIntersecting(other2)) {
            return true;
        }
        return false;
    }

    /**
     * Returns the closest intersection point between this line and the given rectangle,
     * or null if there are no intersection points.
     *
     * @param rect The rectangle to check for intersections with.
     * @return The closest intersection point to the start of the line, or null if there are no intersections.
     */
    public Point closestIntersectionToStartOfLine(Rectangle rect) {
        // Get all intersection points between this line and the rectangle
        List<Point> intersectionsList = rect.intersectionPoints(this);
        if (intersectionsList.isEmpty()) {
            return null;
        }
        // Initialize the closest intersection point to the first point of the list
        Point closestP = intersectionsList.get(0);
        double minDistance = this.start.distance(closestP);
        // Going through all intersection points to find the closest one
        for (Point currentP : intersectionsList) {
            double distance = this.start.distance(currentP);
            if (distance < minDistance) {
                closestP = currentP;
                minDistance = distance;
            }
        }
        return closestP;
    }
}

