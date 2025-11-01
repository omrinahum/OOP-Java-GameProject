//211721477 Omri Nahum
package Game;

import Collidables.Collidable;
import Collidables.CollisionInfo;
import Sprites.Ball;
import Geometry.Line;
import Geometry.Point;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents the environment in which the game objects (collidables) exist.
 * It manages a collection of collidable objects.
 */
public class GameEnvironment {
    private List<Collidable> cList;  // List of collidable objects in the game environment
    private List<Ball> bList;        // List of balls present in the game environment

    /**
     * Default constructor. Initializes an empty list of collidables and balls.
     */
    public GameEnvironment() {
        this.cList = new ArrayList<>();
        this.bList = new ArrayList<>();
    }

    /**
     * Adds the given collidable to the environment.
     *
     * @param c The collidable to add.
     */
    public void addCollidable(Collidable c) {
        this.cList.add(c);
    }

    /**
     * Removes the specified collidable object from the environment.
     *
     * @param c The `Collidables.Collidable` object to be removed from the environment.
     */
    public void removeCollidable(Collidable c) {
        this.cList.remove(c);
    }

    /**
     * Adds the given ball to the environment.
     *
     * @param b The Sprites.Ball to add.
     */
    public void addBall(Ball b) {
        this.bList.add(b);
    }

    /**
     * Removes the specified ball from the environment.
     *
     * @param b The `Sprites.Ball` object to be removed from the list.
     */
    public void removeBall(Ball b) {
        this.bList.remove(b);
    }

    /**
     * Retrieves a list of Sprites.Ball objects which are in the environment.
     *
     * @return a list of Sprites.Ball objects.
     */
    public List<Ball> getBalls() {
        return this.bList;
    }

    /**
     * Returns information about the closest collision that is going to occur if an object
     * moves along the given trajectory. If no collision is detected, returns null.
     *
     * @param trajectory The trajectory of the moving object.
     * @return The information about the closest collision, or null if no collision is detected.
     */
    public CollisionInfo getClosestCollision(Line trajectory) {
        CollisionInfo closestCollision = null;
        double minDistance = Double.POSITIVE_INFINITY;
        // Iterate through all collidables to find the closest collision point
        for (Collidable collidable : cList) {
            Point collisionPoint = trajectory.closestIntersectionToStartOfLine(collidable.getCollisionRectangle());
            if (collisionPoint != null) {
                double distance = trajectory.start().distance(collisionPoint);
                if (distance < minDistance) {
                    minDistance = distance;
                    closestCollision = new CollisionInfo(collisionPoint, collidable);
                }
            }
        }
        return closestCollision;
    }
}
