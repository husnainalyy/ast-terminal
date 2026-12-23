package shop;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Shopping Cart - the System Under Test.
 *
 * Business rules (from the lab specification):
 *   Catalogue     : Pen $2, Notebook $5, Backpack $40, Headphones $60.
 *   Max quantity  : at most 10 of any one item.
 *   Adding items  : quantity must be >= 1; adding an item already present
 *                   increases its quantity; going over 10 is an error.
 *   Discount codes: SAVE10 -> 10% off any subtotal.
 *                   SAVE20 -> 20% off, but only when the subtotal is >= $100.
 *                   Any other non-blank code -> "Invalid code".
 *   Shipping      : $5, but free when the discounted subtotal is >= $50.
 *
 * All business logic lives here; the Cucumber step classes only drive this API.
 */
public class Cart {

    /** Fixed price list. Unknown items cannot be added. */
    public static final Map<String, Double> CATALOGUE = Map.of(
            "Pen", 2.0,
            "Notebook", 5.0,
            "Backpack", 40.0,
            "Headphones", 60.0
    );

    public static final int MAX_PER_ITEM = 10;
    public static final double FLAT_SHIPPING = 5.0;
    public static final double FREE_SHIPPING_THRESHOLD = 50.0;
    public static final double SAVE20_MIN_SUBTOTAL = 100.0;

    /** Insertion order kept so "mixed items" scenarios read naturally. */
    private final Map<String, Integer> items = new LinkedHashMap<>();
    private String discountCode = null;

    /** Add {@code quantity} of {@code item}; merges with any existing quantity. */
    public void add(String item, int quantity) {
        if (!CATALOGUE.containsKey(item)) {
            throw new CartException("Unknown item: " + item);
        }
        if (quantity < 1) {
            throw new CartException("Quantity must be at least 1");
        }
        int newQuantity = items.getOrDefault(item, 0) + quantity;
        if (newQuantity > MAX_PER_ITEM) {
            throw new CartException("Cannot have more than 10 of any item");
        }
        items.put(item, newQuantity);
    }

    /** Remove an item entirely (no error if it was not present). */
    public void remove(String item) {
        items.remove(item);
    }

    public int quantityOf(String item) {
        return items.getOrDefault(item, 0);
    }

    public boolean contains(String item) {
        return items.containsKey(item);
    }

    /** Number of distinct line items. */
    public int lineItemCount() {
        return items.size();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    /** Apply a discount code. Validates the code; the effect is computed later. */
    public void applyCode(String code) {
        if (code == null || code.isBlank()) {
            this.discountCode = null;
            return;
        }
        if (!code.equals("SAVE10") && !code.equals("SAVE20")) {
            throw new CartException("Invalid code");
        }
        this.discountCode = code;
    }

    /** Sum of price * quantity across all line items, before any discount. */
    public double subtotal() {
        double sum = 0.0;
        for (Map.Entry<String, Integer> e : items.entrySet()) {
            sum += CATALOGUE.get(e.getKey()) * e.getValue();
        }
        return round(sum);
    }

    /**
     * Subtotal after the active discount code is applied.
     * SAVE20 only reduces the price when the subtotal reaches $100; below that
     * threshold the known code simply has no effect (it is not an error).
     */
    public double discountedSubtotal() {
        double sub = subtotal();
        if ("SAVE10".equals(discountCode)) {
            return round(sub * 0.90);
        }
        if ("SAVE20".equals(discountCode) && sub >= SAVE20_MIN_SUBTOTAL) {
            return round(sub * 0.80);
        }
        return sub;
    }

    /** Shipping cost: free for an empty cart, free at/above the threshold, else flat. */
    public double shipping() {
        if (isEmpty()) {
            return 0.0;
        }
        return discountedSubtotal() >= FREE_SHIPPING_THRESHOLD ? 0.0 : FLAT_SHIPPING;
    }

    /** Grand total the shopper pays: discounted subtotal + shipping. */
    public double total() {
        if (isEmpty()) {
            return 0.0;
        }
        return round(discountedSubtotal() + shipping());
    }

    private static double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
