/**
 * Represents a product available in the catalog.
 * Each product has a unique ID, name, description, and pricing information.
 */
public class Product {
    private final String productId;
    private final String name;
    private final String description;
    private final double regularPrice;
    private final double salePrice;

    /**
     * Constructs a new Product with the specified details.
     *
     * @param productId     unique identifier for the product
     * @param name          name of the product
     * @param description   detailed description of the product
     * @param regularPrice  regular price of the product
     * @param salePrice     sale/discounted price of the product
     */
    public Product(String productId, String name, String description, double regularPrice, double salePrice) {
        this.productId = productId;
        this.name = name;
        this.description = description;
        this.regularPrice = regularPrice;
        this.salePrice = salePrice;
    }

    /**
     * Gets the unique product ID.
     * @return the product ID
     */
    public String getProductId() { return productId; }
    
    /**
     * Gets the product name.
     * @return the product name
     */
    public String getName() { return name; }
    
    /**
     * Gets the product description.
     * @return the product description
     */
    public String getDescription() { return description; }
    
    /**
     * Gets the regular price.
     * @return the regular price
     */
    public double getRegularPrice() { return regularPrice; }
    
    /**
     * Gets the sale price.
     * @return the sale price
     */
    public double getSalePrice() { return salePrice; }

    /**
     * Returns a formatted string representation of the product.
     * @return formatted product information
     */
    @Override
    public String toString() {
        return String.format("%s: %s — %s (Reg: $%.2f, Sale: $%.2f)", productId, name, description, regularPrice, salePrice);
    }
}