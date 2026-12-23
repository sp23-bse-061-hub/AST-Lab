package shop;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Shopping cart business logic (Task 1D).
 * All rules (prices, max 10, discounts, shipping) live here, NOT in the step class.
 */
public class Cart {

    // Catalogue: Pen $2, Notebook $5, Backpack $40, Headphones $60
    private static final Map<String, Integer> CATALOGUE = Map.of(
            "Pen", 2,
            "Notebook", 5,
            "Backpack", 40,
            "Headphones", 60);

    private static final int MAX_PER_ITEM = 10;

    private final Map<String, Integer> items = new LinkedHashMap<>();

    public void add(String item, int qty) {
        if (qty < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }
        if (!CATALOGUE.containsKey(item)) {
            throw new IllegalArgumentException("Unknown item");
        }
        int current = items.getOrDefault(item, 0);
        if (current + qty > MAX_PER_ITEM) {
            throw new IllegalArgumentException("Maximum 10 of any one item");
        }
        items.put(item, current + qty);
    }

    public void remove(String item) {
        items.remove(item);
    }

    public int quantityOf(String item) {
        return items.getOrDefault(item, 0);
    }

    public int subtotal() {
        int total = 0;
        for (Map.Entry<String, Integer> e : items.entrySet()) {
            total += CATALOGUE.get(e.getKey()) * e.getValue();
        }
        return total;
    }

    /** SAVE10 = 10% off; SAVE20 = 20% off only when subtotal >= $100; anything else is invalid. */
    public double discountedSubtotal(String code) {
        int sub = subtotal();
        if (code == null || code.isBlank()) {
            return sub;
        }
        switch (code) {
            case "SAVE10":
                return sub * 0.90;
            case "SAVE20":
                return sub >= 100 ? sub * 0.80 : sub;
            default:
                throw new IllegalArgumentException("Invalid code");
        }
    }

    /** $5 shipping, free when the discounted subtotal is $50 or more. */
    public double shipping(String code) {
        return discountedSubtotal(code) >= 50 ? 0 : 5;
    }

    public double shipping() {
        return shipping(null);
    }

    public double total(String code) {
        return discountedSubtotal(code) + shipping(code);
    }
}
