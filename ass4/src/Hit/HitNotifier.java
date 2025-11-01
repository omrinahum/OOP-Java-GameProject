// 211721477 Omri Nahum
package Hit;

/**
 * This interface represents objects that can have Hit.HitListener instances
 * that are notified about hit events.
 */
public interface HitNotifier {

    /**
     * Adds a Hit.HitListener to receive notifications about hit events.
     *
     * @param hl the Hit.HitListener to add
     */
    void addHitListener(HitListener hl);

    /**
     * Removes a Hit.HitListener so it no longer receives notifications about hit events.
     *
     * @param hl the Hit.HitListener to remove
     */
    void removeHitListener(HitListener hl);
}