package shop;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Shopping Cart — the System Under Test.
 *
 * Business rules (from the lab specification):
 *   Catalogue : Pen $2, Notebook $5, Backpack $40, Headphones $60. Max 10 of any one item.
 *   Adding    : quantity >= 1; re-adding an item increases its quantity; going over 10 is refused.
 *   Discounts : SAVE10 = 10% off any subtotal; SAVE20 = 20% off when the subtotal >= $100;
 *               any other code is rejected as "Invalid code".
 *   Shipping  : $5, free when the discounted subtotal is $50 or more.
 *
 * Every invalid action throws IllegalArgumentException with an exact message, so the step
 * definitions can catch it and assert on that message (Task 2G).
 */
public class Cart {

    /** Fixed catalogue: item name -> unit price in dollars. */
    private static final Map<String, Double> CATALOGUE = Map.of(
            "Pen", 2.0,
            "Notebook", 5.0,
            "Backpack", 40.0,
            "Headphones", 60.0
    );

    private static final int MAX_PER_ITEM = 10;
    private static final double SHIPPING_FEE = 5.0;
    private static final double FREE_SHIPPING_THRESHOLD = 50.0;
    private static final double SAVE20_MIN_SUBTOTAL = 100.0;

    /** Items in the cart, insertion-ordered so iteration is predictable. */
    private final Map<String, Integer> items = new LinkedHashMap<>();

    /** The currently applied discount code, or null when none is applied. */
    private String code;

    /** @return the catalogue price of an item, or throws when it is not sellable. */
    public static double priceOf(String name) {
        Double price = CATALOGUE.get(name);
        if (price == null) {
            throw new IllegalArgumentException("Unknown item: " + name);
        }
        return price;
    }

    /**
     * Add {@code quantity} of {@code name}. An item already in the cart has its quantity
     * increased. Quantities below 1 and totals above {@value #MAX_PER_ITEM} are refused.
     */
    public void addItem(String name, int quantity) {
        priceOf(name); // validates the item exists
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }
        int updated = items.getOrDefault(name, 0) + quantity;
        if (updated > MAX_PER_ITEM) {
            throw new IllegalArgumentException("Cannot have more than 10 of any item");
        }
        items.put(name, updated);
    }

    /** Remove an item entirely. Removing an item that is not present does nothing. */
    public void removeItem(String name) {
        items.remove(name);
    }

    public int quantityOf(String name) {
        return items.getOrDefault(name, 0);
    }

    public boolean contains(String name) {
        return items.containsKey(name);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    /** @return sum of price * quantity across the cart, before any discount. */
    public double subtotal() {
        double total = 0.0;
        for (Map.Entry<String, Integer> entry : items.entrySet()) {
            total += priceOf(entry.getKey()) * entry.getValue();
        }
        return total;
    }

    /**
     * Apply a discount code, validating it against the current subtotal.
     * SAVE20 is only valid once the subtotal reaches $100; unknown codes are rejected.
     */
    public void applyCode(String code) {
        switch (code) {
            case "SAVE10" -> this.code = code;
            case "SAVE20" -> {
                if (subtotal() < SAVE20_MIN_SUBTOTAL) {
                    throw new IllegalArgumentException("SAVE20 requires a subtotal of at least $100");
                }
                this.code = code;
            }
            default -> throw new IllegalArgumentException("Invalid code");
        }
    }

    /** @return the subtotal after the applied discount code, if any. */
    public double discountedSubtotal() {
        double subtotal = subtotal();
        if ("SAVE10".equals(code)) {
            return subtotal * 0.90;
        }
        if ("SAVE20".equals(code)) {
            return subtotal * 0.80;
        }
        return subtotal;
    }

    /** @return $5 shipping, or $0 when the discounted subtotal reaches the free threshold. */
    public double shipping() {
        return discountedSubtotal() >= FREE_SHIPPING_THRESHOLD ? 0.0 : SHIPPING_FEE;
    }

    /** @return the amount payable: discounted subtotal plus shipping. */
    public double total() {
        return discountedSubtotal() + shipping();
    }
}
