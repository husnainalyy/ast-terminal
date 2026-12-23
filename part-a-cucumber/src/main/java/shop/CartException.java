package shop;

/**
 * Thrown by {@link Cart} when the shopper attempts an invalid action, e.g.
 * adding a quantity below 1, exceeding the per-item limit, or applying an
 * unknown discount code. The message text is part of the business contract and
 * is asserted on directly in the Cucumber "Then" steps.
 */
public class CartException extends RuntimeException {
    public CartException(String message) {
        super(message);
    }
}
