import java.util.*;

/**
 * Represents the product catalog containing all available products.
 * Provides functionality to add, retrieve, and list products.
 */
public class Catalog {
    private final Map<String, Product> products = new HashMap<>();

    /**
     * Adds a product to the catalog.
     * @param p the product to add
     */
    public void addProduct(Product p) {
        products.put(p.getProductId(), p);
    }

    /**
     * Retrieves a product by its ID.
     *
     * @param productId the product ID to search for
     * @return the product, or null if not found
     */
    public Product getProduct(String productId) {
        return products.get(productId);
    }

    /**
     * Returns a list of all products in the catalog.
     *
     * @return list of all products
     */
    public List<Product> listProducts() {
        return new ArrayList<>(products.values());
    }
}