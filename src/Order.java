import java.util.*;

/**
 * Represents a customer order with all associated details.
 * Contains order items, payment information, and delivery method.
 */
public class Order {
    private final String orderId;
    private final Date orderDate;
    private final String customerId;
    private final Map<Product,Integer> items;
    private final double total;
    private final String authCode; // four-digit authorization
    private final DeliveryMethod deliveryMethod;

    /**
     * Constructs a new Order with the specified details.
     *
     * @param orderId        unique order identifier
     * @param customerId     customer who placed the order
     * @param items          map of products and quantities
     * @param total          total order amount
     * @param authCode       payment authorization code
     * @param deliveryMethod delivery method chosen
     */
    public Order(String orderId, String customerId, Map<Product,Integer> items, double total, String authCode, DeliveryMethod deliveryMethod) {
        this.orderId = orderId;
        this.orderDate = new Date();
        this.customerId = customerId;
        this.items = new LinkedHashMap<>(items);
        this.total = total;
        this.authCode = authCode;
        this.deliveryMethod = deliveryMethod;
    }

    /**
     * Gets the order ID.
     * @return the order ID
     */
    public String getOrderId() { return orderId; }
    
    /**
     * Gets the order date.
     * @return a copy of the order date
     */
    public Date getOrderDate() { return new Date(orderDate.getTime()); }
    
    /**
     * Gets the customer ID.
     * @return the customer ID
     */
    public String getCustomerId() { return customerId; }
    
    /**
     * Gets the order items.
     * @return unmodifiable map of products and quantities
     */
    public Map<Product,Integer> getItems() { return Collections.unmodifiableMap(items); }
    
    /**
     * Gets the order total.
     * @return the total amount
     */
    public double getTotal() { return total; }
    
    /**
     * Gets the payment authorization code.
     * @return the authorization code
     */
    public String getAuthCode() { return authCode; }
    
    /**
     * Gets the delivery method.
     * @return the delivery method
     */
    public DeliveryMethod getDeliveryMethod() { return deliveryMethod; }
}