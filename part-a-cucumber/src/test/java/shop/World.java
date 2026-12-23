package shop;

/**
 * Shared state for a single scenario, injected into every step class by
 * cucumber-picocontainer. Because PicoContainer builds a fresh object graph per
 * scenario, each scenario automatically gets its own cart and its own record of
 * the last caught exception - no manual reset between scenarios is required.
 *
 * Holding the caught exception here lets a "When" step attempt an invalid action
 * and a later "Then" step assert on the exact error message (task 2G).
 */
public class World {

    /** The cart under test for the current scenario. */
    public Cart cart = new Cart();

    /** The exception thrown by the most recent invalid action, if any. */
    public CartException lastError;
}
