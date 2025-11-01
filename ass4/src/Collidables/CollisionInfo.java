//211721477 Omri Nahum
package Collidables;

import Geometry.Point;

/**
 * Represents information about a collision between two objects.
 */
public class CollisionInfo {
    private Point collisionPoint;      // The point where the collision occurred
    private Collidable collisionObject; // The object involved in the collision

    /**
     * Constructs a Collidables.CollisionInfo object with the specified collision point
     * and collidable object.
     *
     * @param collisionPoint  The point at which the collision occurs.
     * @param collisionObject The collidable object involved in the collision.
     */
    public CollisionInfo(Point collisionPoint, Collidable collisionObject) {
        this.collisionPoint = collisionPoint;
        this.collisionObject = collisionObject;
    }

    /**
     * Returns the point at which the collision occurs.
     *
     * @return The collision point.
     */
    public Point collisionPoint() {
        return this.collisionPoint;
    }

    /**
     * Returns the collidable object involved in the collision.
     *
     * @return The collidable object.
     */
    public Collidable collisionObject() {
        return this.collisionObject;
    }
}