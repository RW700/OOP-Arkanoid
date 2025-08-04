package game.listener;

/**
 * The HitNotifier interface should be implemented by objects that want to notify
 * HitListener objects when they are hit.
 */
public interface HitNotifier {
    /**
     * Adds a HitListener to the list of listeners to hit events.
     *
     * @param hl the HitListener to be added
     */
    void addHitListener(HitListener hl);
    /**
     * Removes a HitListener from the list of listeners to hit events.
     *
     * @param hl the HitListener to be removed
     */
    void removeHitListener(HitListener hl);
}