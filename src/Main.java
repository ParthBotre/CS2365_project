import java.util.*;

/**
 * Main console application for the Customer Ordering System (COS).
 */
public class Main {
    private static final COSSystem cos = new COSSystem();
    private static final Scanner scanner = new Scanner(System.in);
    private static String currentUserId = null;

    /**
     * Main entry point for the application.
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {

        System.out.println("  Welcome to Customer Ordering System (COS)");


        // Initialize with sample products
        initializeSampleProducts();
        
        boolean running = true;
        while (running) {
            if (currentUserId == null) {
                running = showMainMenu();
            } else {
                running = showCustomerMenu();
            }
        }
        
        scanner.close();
        System.out.println("\nThank you for using COS. Goodbye!");
    }

    /**
     * Initializes the catalog with sample products for demonstration.
     */
    private static void initializeSampleProducts() {
        cos.addProductToCatalog(new Product("P001", "Laptop", "High-end gaming laptop with RTX 4080", 1500.00, 1299.99));
        cos.addProductToCatalog(new Product("P002", "Wireless Mouse", "Ergonomic wireless mouse", 50.00, 39.99));
        cos.addProductToCatalog(new Product("P003", "Mechanical Keyboard", "RGB mechanical keyboard", 120.00, 99.99));
        cos.addProductToCatalog(new Product("P004", "Monitor", "27-inch 4K monitor", 400.00, 349.99));
        cos.addProductToCatalog(new Product("P005", "USB-C Hub", "7-in-1 USB-C hub", 60.00, 49.99));
        cos.addProductToCatalog(new Product("P006", "Webcam", "1080p HD webcam", 80.00, 69.99));
        cos.addProductToCatalog(new Product("P007", "Headset", "Noise-canceling headset", 150.00, 129.99));
        System.out.println("✓ Catalog initialized with 7 sample products.\n");
    }

    /**
     * Displays the main menu for non-authenticated users.
     * @return true to continue running, false to exit
     */
    private static boolean showMainMenu() {

        System.out.println("║           MAIN MENU               ║");

        System.out.println("1. Create Account");
        System.out.println("2. Login");
        System.out.println("3. Browse Catalog (Guest)");
        System.out.println("4. Exit");
        System.out.print("\nEnter your choice (1-4): ");

        String choice = scanner.nextLine().trim();
        System.out.println();

        switch (choice) {
            case "1":
                createAccount();
                break;
            case "2":
                login();
                break;
            case "3":
                browseCatalog();
                break;
            case "4":
                return false;
            default:
                System.out.println("Invalid choice. Please enter 1-4.");
        }
        return true;
    }

    /**
     * Displays the menu for authenticated customers.
     * @return true to continue running, false to exit
     */
    private static boolean showCustomerMenu() {
        System.out.println("║        CUSTOMER MENU              ║");
        System.out.println("Logged in as: " + currentUserId);
        System.out.println("\n1. Browse Catalog");
        System.out.println("2. Add Product to Cart");
        System.out.println("3. View Cart");
        System.out.println("4. Place Order");
        System.out.println("5. View My Orders");
        System.out.println("6. Logout");
        System.out.println("7. Exit");
        System.out.print("\nEnter your choice (1-7): ");

        String choice = scanner.nextLine().trim();
        System.out.println();

        switch (choice) {
            case "1":
                browseCatalog();
                break;
            case "2":
                addToCart();
                break;
            case "3":
                viewCart();
                break;
            case "4":
                placeOrder();
                break;
            case "5":
                viewOrders();
                break;
            case "6":
                logout();
                break;
            case "7":
                return false;
            default:
                System.out.println("⚠ Invalid choice. Please enter 1-7.");
        }
        return true;
    }

    /**
     * Handles account creation with input validation.
     */
    private static void createAccount() {
        System.out.println("║        CREATE ACCOUNT             ║");

        System.out.print("Enter User ID: ");
        String id = scanner.nextLine().trim();

        System.out.print("Enter Password (min 6 chars, 1 uppercase, 1 digit, 1 special [@#$%&*]): ");
        String password = scanner.nextLine().trim();

        System.out.print("Enter Full Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Address: ");
        String address = scanner.nextLine().trim();

        System.out.print("Enter Credit Card Number (16 digits): ");
        String creditCard = scanner.nextLine().trim();

        System.out.print("Enter Security Question: ");
        String securityQuestion = scanner.nextLine().trim();

        System.out.print("Enter Security Answer: ");
        String securityAnswer = scanner.nextLine().trim();

        boolean success = cos.createAccount(id, password, name, address, creditCard, securityQuestion, securityAnswer);

        if (success) {
            System.out.println("\n✓ Account created successfully!");
            System.out.println("You can now login with your credentials.");
        } else {
            System.out.println("\n✗ Account creation failed!");
            System.out.println("Possible reasons:");
            System.out.println("  - User ID already exists");
            System.out.println("  - Password doesn't meet requirements");
            System.out.println("  - Missing required information");
        }
    }

    /**
     * Handles user login with validation.
     */
    private static void login() {
        System.out.println("║            LOGIN                  ║");

        System.out.print("Enter User ID: ");
        String id = scanner.nextLine().trim();

        System.out.print("Enter Password: ");
        String password = scanner.nextLine().trim();

        Customer customer = cos.getCustomer(id);
        if (customer != null) {
            System.out.print("Security Question: " + customer.getSecurityQuestion() + "\nYour Answer: ");
            String securityAnswer = scanner.nextLine().trim();

            boolean success = cos.login(id, password, securityAnswer);
            if (success) {
                currentUserId = id;
                System.out.println("\n✓ Login successful! Welcome, " + customer.getName() + "!");
            } else {
                System.out.println("\n✗ Login failed! Invalid credentials.");
            }
        } else {
            System.out.println("\n✗ User not found!");
        }
    }

    /**
     * Displays all products in the catalog.
     */
    private static void browseCatalog() {
        System.out.println("║                            PRODUCT CATALOG                                 ║");

        List<Product> products = cos.browseCatalog();
        if (products.isEmpty()) {
            System.out.println("No products available.");
        } else {
            System.out.printf("%-8s %-25s %-35s %12s %12s%n", "ID", "Name", "Description", "Reg. Price", "Sale Price");
            System.out.println("─".repeat(100));
            for (Product p : products) {
                System.out.printf("%-8s %-25s %-35s $%11.2f $%11.2f%n",
                        p.getProductId(),
                        p.getName(),
                        p.getDescription(),
                        p.getRegularPrice(),
                        p.getSalePrice());
            }
        }
    }

    /**
     * Adds a product to the current user's cart.
     */
    private static void addToCart() {
        System.out.println("║        ADD TO CART                ║");

        System.out.print("Enter Product ID: ");
        String productId = scanner.nextLine().trim();

        System.out.print("Enter Quantity: ");
        String qtyStr = scanner.nextLine().trim();

        try {
            int qty = Integer.parseInt(qtyStr);
            if (qty <= 0) {
                System.out.println("\n✗ Quantity must be positive!");
                return;
            }

            boolean success = cos.addToCart(currentUserId, productId, qty);
            if (success) {
                System.out.println("\n✓ Product added to cart successfully!");
            } else {
                System.out.println("\n✗ Failed to add product. Please check the Product ID.");
            }
        } catch (NumberFormatException e) {
            System.out.println("\n✗ Invalid quantity. Please enter a number.");
        }
    }

    /**
     * Displays the current user's cart contents.
     */
    private static void viewCart() {
        System.out.println("║                              YOUR CART                                     ║");

        Customer customer = cos.getCustomer(currentUserId);
        Cart cart = customer.getCart();
        Map<Product, Integer> items = cart.getItems();

        if (items.isEmpty()) {
            System.out.println("Your cart is empty.");
        } else {
            System.out.printf("%-8s %-25s %10s %12s %12s%n", "ID", "Product", "Quantity", "Unit Price", "Subtotal");
            System.out.println("─".repeat(80));
            
            for (Map.Entry<Product, Integer> entry : items.entrySet()) {
                Product p = entry.getKey();
                int qty = entry.getValue();
                double subtotal = p.getSalePrice() * qty;
                System.out.printf("%-8s %-25s %10d $%11.2f $%11.2f%n",
                        p.getProductId(),
                        p.getName(),
                        qty,
                        p.getSalePrice(),
                        subtotal);
            }
            System.out.println("─".repeat(80));
            System.out.printf("%56s $%11.2f%n", "Cart Total:", cart.getSubtotal());
        }
    }

    /**
     * Processes order placement with delivery method selection.
     */
    private static void placeOrder() {
        System.out.println("║         PLACE ORDER               ║");

        Customer customer = cos.getCustomer(currentUserId);
        Cart cart = customer.getCart();

        if (cart.getItems().isEmpty()) {
            System.out.println("✗ Your cart is empty. Add products before placing an order.");
            return;
        }

        // Show cart summary
        System.out.println("\nOrder Summary:");
        System.out.println("─".repeat(50));
        double subtotal = cart.getSubtotal();
        System.out.printf("Subtotal: $%.2f%n", subtotal);

        // Choose delivery method
        System.out.println("\nChoose Delivery Method:");
        System.out.println("1. PICKUP (No additional charge)");
        System.out.println("2. MAIL (+$3.00)");
        System.out.print("Enter choice (1-2): ");
        
        String deliveryChoice = scanner.nextLine().trim();
        DeliveryMethod deliveryMethod;
        double deliveryFee;

        if (deliveryChoice.equals("2")) {
            deliveryMethod = DeliveryMethod.MAIL;
            deliveryFee = 3.00;
        } else {
            deliveryMethod = DeliveryMethod.PICKUP;
            deliveryFee = 0.00;
        }

        double total = subtotal + deliveryFee;
        System.out.printf("Delivery Fee: $%.2f%n", deliveryFee);
        System.out.printf("Total: $%.2f%n", total);
        System.out.println("─".repeat(50));

        System.out.print("\nConfirm order? (yes/no): ");
        String confirm = scanner.nextLine().trim().toLowerCase();

        if (confirm.equals("yes") || confirm.equals("y")) {
            Order order = cos.makeOrder(currentUserId, deliveryMethod);

            if (order != null) {
                System.out.println("\n✓ Order placed successfully!");
                System.out.println("║      ORDER CONFIRMATION           ║");
                System.out.println("Order ID: " + order.getOrderId());
                System.out.println("Order Date: " + order.getOrderDate());
                System.out.println("Authorization Code: " + order.getAuthCode());
                System.out.println("Total Amount: $" + String.format("%.2f", order.getTotal()));
                System.out.println("Delivery Method: " + order.getDeliveryMethod());
                System.out.println("\nThank you for your order!");
            } else {
                System.out.println("\n✗ Order failed!");
                System.out.println("Possible reasons:");
                System.out.println("  - Payment declined by bank");
                System.out.println("  - Invalid credit card");
                System.out.println("Please try again or contact support.");
            }
        } else {
            System.out.println("\n⚠ Order cancelled.");
        }
    }

    /**
     * Displays all orders for the current user.
     */
    private static void viewOrders() {
        System.out.println("║                            YOUR ORDERS                                     ║");

        List<Order> orders = cos.viewOrders(currentUserId);

        if (orders.isEmpty()) {
            System.out.println("You have no orders yet.");
        } else {
            for (int i = 0; i < orders.size(); i++) {
                Order order = orders.get(i);
                System.out.println("\n[Order #" + (i + 1) + "]");
                System.out.println("Order ID: " + order.getOrderId());
                System.out.println("Date: " + order.getOrderDate());
                System.out.println("Authorization: " + order.getAuthCode());
                System.out.println("Delivery: " + order.getDeliveryMethod());
                System.out.println("Total: $" + String.format("%.2f", order.getTotal()));
                System.out.println("\nItems:");
                for (Map.Entry<Product, Integer> entry : order.getItems().entrySet()) {
                    Product p = entry.getKey();
                    int qty = entry.getValue();
                    System.out.printf("  - %s x%d @ $%.2f = $%.2f%n",
                            p.getName(), qty, p.getSalePrice(), p.getSalePrice() * qty);
                }
                System.out.println("─".repeat(80));
            }
        }
    }

    /**
     * Logs out the current user.
     */
    private static void logout() {
        System.out.println("✓ Logged out successfully. Goodbye, " + currentUserId + "!");
        currentUserId = null;
    }
}
