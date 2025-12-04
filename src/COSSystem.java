import java.util.*;

/**
 * Main system class for the Customer Ordering System (COS).
 * Manages customers, catalog, orders, and coordinates all business operations.
 */
public class COSSystem {
    private final Map<String, Customer> customers = new HashMap<>();
    private final Catalog catalog = new Catalog();
    private final List<Order> orders = new ArrayList<>();
    private final PaymentProcessor paymentProcessor = new PaymentProcessor();

    /**
     * new customer account with validation.
     * password requirements and checks for duplicate IDs.
     *
     * @param id               unique customer ID
     * @param password         password (must meet security requirements)
     * @param name             customer name
     * @param address          customer address
     * @param creditCard       credit card number
     * @param securityQuestion security question for account recovery
     * @param securityAnswer   answer to security question
     * @return true if account created successfully, false otherwise
     */
    public boolean createAccount(String id, String password, String name, String address,
                                 String creditCard, String securityQuestion, String securityAnswer) {
        if (id == null || id.isBlank()) return false;
        if (customers.containsKey(id)) return false;
        if (!PasswordUtil.isValid(password)) return false;
        if (name == null || name.isBlank() || address == null || address.isBlank()
                || creditCard == null || creditCard.isBlank()) return false;

        Customer c = new Customer(id, password);
        c.setName(name);
        c.setAddress(address);
        c.setCreditCard(creditCard);
        c.setSecurityQA(securityQuestion, securityAnswer);
        customers.put(id, c);
        return true;
    }

    /**
     * Verifies customer login credentials.
     *
     * @param id             customer ID
     * @param password       password to verify
     * @param securityAnswer security answer to verify
     * @return true if login successful, false otherwise
     */
    public boolean login(String id, String password, String securityAnswer) {
        Customer c = customers.get(id);
        if (c == null) return false;
        if (!c.validatePassword(password)) return false;
        if (!c.validateSecurityAnswer(securityAnswer)) return false;
        return true;
    }

    /**
     * Adds a product to the catalog.
     *
     * @param p the product to add
     */
    public void addProductToCatalog(Product p) {
        catalog.addProduct(p);
    }

    /**
     * Returns all products in the catalog.
     *
     * @return list of all products
     */
    public List<Product> browseCatalog() {
        return catalog.listProducts();
    }

    /**
     * Adds a product to a customer's cart.
     *
     * @param customerId customer ID
     * @param productId  product ID to add
     * @param qty        quantity to add
     * @return true if added successfully, false otherwise
     */
    public boolean addToCart(String customerId, String productId, int qty) {
        Customer c = customers.get(customerId);
        if (c == null) return false;
        Product p = catalog.getProduct(productId);
        if (p == null) return false;
        c.getCart().addProduct(p, qty);
        return true;
    }

    /**
     * Creates an order for a customer from their cart.
     * Processes payment and clears cart on success.
     *
     * @param customerId     customer placing the order
     * @param deliveryMethod chosen delivery method
     * @return the created Order, or null if order fails
     */
    public Order makeOrder(String customerId, DeliveryMethod deliveryMethod) {
        Customer c = customers.get(customerId);
        if (c == null) return null;

        Cart cart = c.getCart();
        if (cart.getItems().isEmpty()) return null;

        double subtotal = cart.getSubtotal();
        double mailFee = (deliveryMethod == DeliveryMethod.MAIL) ? 3.00 : 0.0;
        double total = subtotal + mailFee;

        String auth = paymentProcessor.charge(c.getCreditCard(), total);
        if (auth == null) return null; // Bank denial

        String orderId = UUID.randomUUID().toString();
        Order order = new Order(orderId, customerId, cart.getItems(), total, auth, deliveryMethod);
        orders.add(order);

        cart.clear(); // clear cart after successful order
        return order;
    }

    /**
     * Retrieves all orders for a specific customer.
     *
     * @param customerId the customer ID to search for
     * @return list of orders for the customer
     */
    public List<Order> viewOrders(String customerId) {
        List<Order> result = new ArrayList<>();
        for (Order o : orders) {
            if (o.getCustomerId().equals(customerId)) {
                result.add(o);
            }
        }
        return result;
    }
    
    /**
     * Gets a customer by ID.
     *
     * @param customerId the customer ID
     * @return the Customer object, or null if not found
     */
    public Customer getCustomer(String customerId) {
        return customers.get(customerId);
    }
}
