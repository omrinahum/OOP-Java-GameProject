//211721477 Omri Nahum

/**
 * The Collidable interface represents objects that can be collided with in the game.
 * It provides methods to get the collision shape of the object and to handle collisions.
 */
public interface Collidable {

    /**
     * Returns the "collision shape" of the object.
     * This method provides the rectangle that represents the bounds of the collidable object.
     *
     * @return the collision rectangle of the object
     */
    Rectangle getCollisionRectangle();

    /**
     * Notifies the object that it has been collided with at the specified collision point with the given velocity.
     * This method calculates and returns the new velocity expected after the hit, based on the force
     * the object inflicted during the collision.
     *
     * @param collisionPoint  the point at which the collision occurred
     * @param currentVelocity the velocity of the object before the collision
     * @return the new velocity expected after the collision
     */
    Velocity hit(Point collisionPoint, Velocity currentVelocity);
}
