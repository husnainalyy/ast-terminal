package shop;

/**
 * Shared scenario state, injected into the step class by cucumber-picocontainer (Task 2G).
 * It holds the cart under test and the most recently caught exception, so a When step can
 * record a refused action and a later Then step can assert on the exact error message.
 * PicoContainer builds a fresh instance per scenario, so scenarios never leak into each other.
 */
public class World {
    public Cart cart = new Cart();
    public RuntimeException caughtException;
}
