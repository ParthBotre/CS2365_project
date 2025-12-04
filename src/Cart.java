import java.util.*;

/**
 * Represents a shopping cart containing products and their quantities.
 * The cart maintains a collection of products with their respective quantities.
 */
public class Cart {
    private final Map<Product, Integer> items = new LinkedHashMap<>();

    /**
     * Adds a product to the cart with the specified quantity.
     * If the product already exists, the quantity is increased.
     *
     * @param p   the product to add
     * @param qty the quantity to add (must be positive)
     */
    public void addProduct(Product p, int qty) {
        if (p == null || qty <= 0) return;
        items.put(p, items.getOrDefault(p, 0) + qty);
    }

    /**
     * Gets an unmodifiable view of the cart items.
     *
     * @return map of products to their quantities
     */
    public Map<Product, Integer> getItems() {
        return Collections.unmodifiableMap(items);
    }

    /**
     * Calculates the subtotal of all items in the cart.
     * Uses the sale price for each product.
     *
     * @return the subtotal amount
     */
    public double getSubtotal() {
        double total = 0.0;
        for (Map.Entry<Product,Integer> e : items.entrySet()) {
            double price = e.getKey().getSalePrice();
            total += price * e.getValue();
        }
        return total;
    }

    /**
     * Clears all items from the cart.
     */
    public void clear() { items.clear(); }
}