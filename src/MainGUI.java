// JavaFX core
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;

// Layouts
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

// Controls
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;

// Properties (for TableView cell values)
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;

// Styling
import javafx.scene.text.Font;

// Collections
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

// Java utilities
import java.util.List;
import java.util.Map;



/**
 * JavaFX GUI Application for the Customer Ordering System (COS).
 * Provides a graphical user interface for all system functionality.
 */
public class MainGUI extends Application {
    private static final COSSystem cos = new COSSystem();
    private static String currentUserId = null;
    private Stage primaryStage;

    /**
     * Main entry point for the JavaFX application.
     * @param args command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        primaryStage.setTitle("Customer Ordering System (COS)");

        // Initialize with sample products
        initializeSampleProducts();

        // Show login/registration scene
        showMainScene();

        primaryStage.setWidth(900);
        primaryStage.setHeight(700);
        primaryStage.setResizable(true);
        primaryStage.show();
    }

    /**
     * Initializes the catalog with sample products for demonstration.
     */
    private void initializeSampleProducts() {
        cos.addProductToCatalog(new Product("P001", "Laptop", "High-end gaming laptop with RTX 4080", 1500.00, 1299.99));
        cos.addProductToCatalog(new Product("P002", "Wireless Mouse", "Ergonomic wireless mouse", 50.00, 39.99));
        cos.addProductToCatalog(new Product("P003", "Mechanical Keyboard", "RGB mechanical keyboard", 120.00, 99.99));
        cos.addProductToCatalog(new Product("P004", "Monitor", "27-inch 4K monitor", 400.00, 349.99));
        cos.addProductToCatalog(new Product("P005", "USB-C Hub", "7-in-1 USB-C hub", 60.00, 49.99));
        cos.addProductToCatalog(new Product("P006", "Webcam", "1080p HD webcam", 80.00, 69.99));
        cos.addProductToCatalog(new Product("P007", "Headset", "Noise-canceling headset", 150.00, 129.99));
    }

    /**
     * Displays the main login/registration scene.
     */
    private void showMainScene() {
        VBox root = new VBox(20);
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f5f5f5;");

        Label titleLabel = new Label("Welcome to Customer Ordering System");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        Button createAccountBtn = new Button("Create Account");
        createAccountBtn.setPrefWidth(200);
        createAccountBtn.setPrefHeight(40);
        createAccountBtn.setStyle("-fx-font-size: 14px; -fx-background-color: #3498db; -fx-text-fill: white;");

        Button loginBtn = new Button("Login");
        loginBtn.setPrefWidth(200);
        loginBtn.setPrefHeight(40);
        loginBtn.setStyle("-fx-font-size: 14px; -fx-background-color: #27ae60; -fx-text-fill: white;");

        Button browseGuestBtn = new Button("Browse Catalog (Guest)");
        browseGuestBtn.setPrefWidth(200);
        browseGuestBtn.setPrefHeight(40);
        browseGuestBtn.setStyle("-fx-font-size: 14px; -fx-background-color: #95a5a6; -fx-text-fill: white;");

        Button exitBtn = new Button("Exit");
        exitBtn.setPrefWidth(200);
        exitBtn.setPrefHeight(40);
        exitBtn.setStyle("-fx-font-size: 14px; -fx-background-color: #e74c3c; -fx-text-fill: white;");

        createAccountBtn.setOnAction(e -> showCreateAccountScene());
        loginBtn.setOnAction(e -> showLoginScene());
        browseGuestBtn.setOnAction(e -> showCatalogScene(null));
        exitBtn.setOnAction(e -> primaryStage.close());

        root.getChildren().addAll(titleLabel, createAccountBtn, loginBtn, browseGuestBtn, exitBtn);

        Scene scene = new Scene(root, 900, 700);
        primaryStage.setScene(scene);
    }

    /**
     * Displays the account creation scene.
     */
    private void showCreateAccountScene() {
        VBox root = new VBox(15);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #f5f5f5;");

        Label titleLabel = new Label("Create Account");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        GridPane formGrid = new GridPane();
        formGrid.setHgap(10);
        formGrid.setVgap(10);
        formGrid.setPadding(new Insets(20));

        TextField userIdField = new TextField();
        PasswordField passwordField = new PasswordField();
        TextField nameField = new TextField();
        TextField addressField = new TextField();
        TextField creditCardField = new TextField();
        TextField securityQuestionField = new TextField();
        TextField securityAnswerField = new TextField();

        formGrid.add(new Label("User ID:"), 0, 0);
        formGrid.add(userIdField, 1, 0);
        formGrid.add(new Label("Password:"), 0, 1);
        formGrid.add(passwordField, 1, 1);
        formGrid.add(new Label("(min 6 chars, 1 uppercase, 1 digit, 1 special [@#$%&*])"), 1, 2);
        formGrid.add(new Label("Full Name:"), 0, 3);
        formGrid.add(nameField, 1, 3);
        formGrid.add(new Label("Address:"), 0, 4);
        formGrid.add(addressField, 1, 4);
        formGrid.add(new Label("Credit Card (16 digits):"), 0, 5);
        formGrid.add(creditCardField, 1, 5);
        formGrid.add(new Label("Security Question:"), 0, 6);
        formGrid.add(securityQuestionField, 1, 6);
        formGrid.add(new Label("Security Answer:"), 0, 7);
        formGrid.add(securityAnswerField, 1, 7);

        Label messageLabel = new Label();
        messageLabel.setWrapText(true);

        Button createBtn = new Button("Create Account");
        createBtn.setPrefWidth(150);
        createBtn.setStyle("-fx-background-color: #3498db; -fx-text-fill: white;");

        Button backBtn = new Button("Back");
        backBtn.setPrefWidth(150);
        backBtn.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white;");

        HBox buttonBox = new HBox(10);
        buttonBox.getChildren().addAll(createBtn, backBtn);

        createBtn.setOnAction(e -> {
            String id = userIdField.getText().trim();
            String password = passwordField.getText().trim();
            String name = nameField.getText().trim();
            String address = addressField.getText().trim();
            String creditCard = creditCardField.getText().trim();
            String securityQuestion = securityQuestionField.getText().trim();
            String securityAnswer = securityAnswerField.getText().trim();

            boolean success = cos.createAccount(id, password, name, address, creditCard, securityQuestion, securityAnswer);

            if (success) {
                messageLabel.setText("✓ Account created successfully! You can now login.");
                messageLabel.setStyle("-fx-text-fill: green;");
                userIdField.clear();
                passwordField.clear();
                nameField.clear();
                addressField.clear();
                creditCardField.clear();
                securityQuestionField.clear();
                securityAnswerField.clear();
            } else {
                messageLabel.setText("✗ Account creation failed! Possible reasons:\n" +
                        "- User ID already exists\n" +
                        "- Password doesn't meet requirements\n" +
                        "- Missing required information");
                messageLabel.setStyle("-fx-text-fill: red;");
            }
        });

        backBtn.setOnAction(e -> showMainScene());

        root.getChildren().addAll(titleLabel, formGrid, messageLabel, buttonBox);

        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);

        Scene scene = new Scene(scrollPane, 900, 700);
        primaryStage.setScene(scene);
    }

    /**
     * Displays the login scene.
     */
    private void showLoginScene() {
        VBox root = new VBox(20);
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f5f5f5;");

        Label titleLabel = new Label("Login");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        GridPane formGrid = new GridPane();
        formGrid.setHgap(10);
        formGrid.setVgap(10);
        formGrid.setAlignment(Pos.CENTER);

        TextField userIdField = new TextField();
        userIdField.setPrefWidth(250);
        PasswordField passwordField = new PasswordField();
        passwordField.setPrefWidth(250);
        TextField securityAnswerField = new TextField();
        securityAnswerField.setPrefWidth(250);

        Label securityQuestionLabel = new Label("Security Question: ");
        securityQuestionLabel.setWrapText(true);
        Label securityQuestionTextLabel = new Label("(Enter User ID to see security question)");
        securityQuestionTextLabel.setWrapText(true);
        securityQuestionTextLabel.setStyle("-fx-text-fill: #7f8c8d; -fx-font-style: italic;");
        Label securityAnswerLabel = new Label("Security Answer: ");

        formGrid.add(new Label("User ID:"), 0, 0);
        formGrid.add(userIdField, 1, 0);
        formGrid.add(new Label("Password:"), 0, 1);
        formGrid.add(passwordField, 1, 1);
        formGrid.add(securityQuestionLabel, 0, 2);
        formGrid.add(securityQuestionTextLabel, 1, 2);
        formGrid.add(securityAnswerLabel, 0, 3);
        formGrid.add(securityAnswerField, 1, 3);

        Label messageLabel = new Label();
        messageLabel.setWrapText(true);

        Button loginBtn = new Button("Login");
        loginBtn.setPrefWidth(150);
        loginBtn.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white;");

        Button backBtn = new Button("Back");
        backBtn.setPrefWidth(150);
        backBtn.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white;");

        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.getChildren().addAll(loginBtn, backBtn);

        userIdField.setOnAction(e -> {
            String id = userIdField.getText().trim();
            Customer customer = cos.getCustomer(id);
            if (customer != null) {
                securityQuestionTextLabel.setText(customer.getSecurityQuestion());
                securityQuestionTextLabel.setStyle("-fx-text-fill: #2c3e50; -fx-font-style: normal; -fx-font-weight: bold;");
                securityAnswerField.setDisable(false);
            } else {
                securityQuestionTextLabel.setText("User not found");
                securityQuestionTextLabel.setStyle("-fx-text-fill: red; -fx-font-style: normal;");
                securityAnswerField.setDisable(true);
            }
        });

        loginBtn.setOnAction(e -> {
            String id = userIdField.getText().trim();
            String password = passwordField.getText().trim();
            String securityAnswer = securityAnswerField.getText().trim();

            Customer customer = cos.getCustomer(id);
            if (customer != null) {
                boolean success = cos.login(id, password, securityAnswer);
                if (success) {
                    currentUserId = id;
                    messageLabel.setText("✓ Login successful! Welcome, " + customer.getName() + "!");
                    messageLabel.setStyle("-fx-text-fill: green;");
                    showCustomerDashboard();
                } else {
                    messageLabel.setText("✗ Login failed! Invalid credentials.");
                    messageLabel.setStyle("-fx-text-fill: red;");
                }
            } else {
                messageLabel.setText("✗ User not found!");
                messageLabel.setStyle("-fx-text-fill: red;");
            }
        });

        backBtn.setOnAction(e -> showMainScene());

        root.getChildren().addAll(titleLabel, formGrid, messageLabel, buttonBox);

        Scene scene = new Scene(root, 900, 700);
        primaryStage.setScene(scene);
    }

    /**
     * Displays the customer dashboard with navigation options.
     */
    private void showCustomerDashboard() {
        VBox root = new VBox(20);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #f5f5f5;");

        Customer customer = cos.getCustomer(currentUserId);
        Label welcomeLabel = new Label("Welcome, " + customer.getName() + "!");
        welcomeLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        Label userIdLabel = new Label("Logged in as: " + currentUserId);
        userIdLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #7f8c8d;");

        GridPane buttonGrid = new GridPane();
        buttonGrid.setHgap(15);
        buttonGrid.setVgap(15);
        buttonGrid.setAlignment(Pos.CENTER);
        buttonGrid.setPadding(new Insets(20));

        Button browseCatalogBtn = createMenuButton("Browse Catalog", "#3498db");
        Button addToCartBtn = createMenuButton("Add Product to Cart", "#9b59b6");
        Button viewCartBtn = createMenuButton("View Cart", "#f39c12");
        Button placeOrderBtn = createMenuButton("Place Order", "#e67e22");
        Button viewOrdersBtn = createMenuButton("View My Orders", "#16a085");
        Button logoutBtn = createMenuButton("Logout", "#95a5a6");
        Button exitBtn = createMenuButton("Exit", "#e74c3c");

        browseCatalogBtn.setOnAction(e -> showCatalogScene(currentUserId));
        addToCartBtn.setOnAction(e -> showAddToCartScene());
        viewCartBtn.setOnAction(e -> showCartScene());
        placeOrderBtn.setOnAction(e -> showPlaceOrderScene());
        viewOrdersBtn.setOnAction(e -> showOrdersScene());
        logoutBtn.setOnAction(e -> {
            currentUserId = null;
            showMainScene();
        });
        exitBtn.setOnAction(e -> primaryStage.close());

        buttonGrid.add(browseCatalogBtn, 0, 0);
        buttonGrid.add(addToCartBtn, 1, 0);
        buttonGrid.add(viewCartBtn, 0, 1);
        buttonGrid.add(placeOrderBtn, 1, 1);
        buttonGrid.add(viewOrdersBtn, 0, 2);
        buttonGrid.add(logoutBtn, 1, 2);
        buttonGrid.add(exitBtn, 0, 3, 2, 1);

        root.getChildren().addAll(welcomeLabel, userIdLabel, buttonGrid);

        Scene scene = new Scene(root, 900, 700);
        primaryStage.setScene(scene);
    }

    /**
     * Creates a styled menu button.
     */
    private Button createMenuButton(String text, String color) {
        Button btn = new Button(text);
        btn.setPrefWidth(200);
        btn.setPrefHeight(50);
        btn.setStyle("-fx-font-size: 14px; -fx-background-color: " + color + "; -fx-text-fill: white;");
        return btn;
    }

    /**
     * Displays the catalog browsing scene.
     */
    private void showCatalogScene(String userId) {
        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #f5f5f5;");

        Label titleLabel = new Label("Product Catalog");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        java.util.List<Product> products = cos.browseCatalog();

        TableView<Product> tableView = new TableView<>();

        TableColumn<Product, String> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getProductId()));
        idColumn.setPrefWidth(80);

        TableColumn<Product, String> nameColumn = new TableColumn<>("Name");
        nameColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getName()));
        nameColumn.setPrefWidth(200);

        TableColumn<Product, String> descColumn = new TableColumn<>("Description");
        descColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getDescription()));
        descColumn.setPrefWidth(300);

        TableColumn<Product, String> regPriceColumn = new TableColumn<>("Regular Price");
        regPriceColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(String.format("$%.2f", data.getValue().getRegularPrice())));
        regPriceColumn.setPrefWidth(120);

        TableColumn<Product, String> salePriceColumn = new TableColumn<>("Sale Price");
        salePriceColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(String.format("$%.2f", data.getValue().getSalePrice())));
        salePriceColumn.setPrefWidth(120);

        tableView.getColumns().addAll(idColumn, nameColumn, descColumn, regPriceColumn, salePriceColumn);
        tableView.getItems().addAll(products);

        Button backBtn = new Button("Back");
        backBtn.setPrefWidth(150);
        backBtn.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white;");

        if (userId != null) {
            backBtn.setOnAction(e -> showCustomerDashboard());
        } else {
            backBtn.setOnAction(e -> showMainScene());
        }

        root.getChildren().addAll(titleLabel, tableView, backBtn);

        Scene scene = new Scene(root, 900, 700);
        primaryStage.setScene(scene);
    }

    /**
     * Displays the add to cart scene.
     */
    private void showAddToCartScene() {
        VBox root = new VBox(15);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #f5f5f5;");

        Label titleLabel = new Label("Add Product to Cart");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        GridPane formGrid = new GridPane();
        formGrid.setHgap(10);
        formGrid.setVgap(10);
        formGrid.setAlignment(Pos.CENTER);

        TextField productIdField = new TextField();
        productIdField.setPrefWidth(200);
        TextField quantityField = new TextField();
        quantityField.setPrefWidth(200);

        formGrid.add(new Label("Product ID:"), 0, 0);
        formGrid.add(productIdField, 1, 0);
        formGrid.add(new Label("Quantity:"), 0, 1);
        formGrid.add(quantityField, 1, 1);

        Label messageLabel = new Label();
        messageLabel.setWrapText(true);

        Button addBtn = new Button("Add to Cart");
        addBtn.setPrefWidth(150);
        addBtn.setStyle("-fx-background-color: #9b59b6; -fx-text-fill: white;");

        Button backBtn = new Button("Back");
        backBtn.setPrefWidth(150);
        backBtn.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white;");

        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.getChildren().addAll(addBtn, backBtn);

        addBtn.setOnAction(e -> {
            String productId = productIdField.getText().trim();
            String qtyStr = quantityField.getText().trim();

            try {
                int qty = Integer.parseInt(qtyStr);
                if (qty <= 0) {
                    messageLabel.setText("✗ Quantity must be positive!");
                    messageLabel.setStyle("-fx-text-fill: red;");
                    return;
                }

                boolean success = cos.addToCart(currentUserId, productId, qty);
                if (success) {
                    messageLabel.setText("✓ Product added to cart successfully!");
                    messageLabel.setStyle("-fx-text-fill: green;");
                    productIdField.clear();
                    quantityField.clear();
                } else {
                    messageLabel.setText("✗ Failed to add product. Please check the Product ID.");
                    messageLabel.setStyle("-fx-text-fill: red;");
                }
            } catch (NumberFormatException ex) {
                messageLabel.setText("✗ Invalid quantity. Please enter a number.");
                messageLabel.setStyle("-fx-text-fill: red;");
            }
        });

        backBtn.setOnAction(e -> showCustomerDashboard());

        root.getChildren().addAll(titleLabel, formGrid, messageLabel, buttonBox);

        Scene scene = new Scene(root, 900, 700);
        primaryStage.setScene(scene);
    }

    /**
     * Displays the cart view scene.
     */
    private void showCartScene() {
        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #f5f5f5;");

        Label titleLabel = new Label("Your Cart");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        Customer customer = cos.getCustomer(currentUserId);
        Cart cart = customer.getCart();
        java.util.Map<Product, Integer> items = cart.getItems();

        TableView<java.util.Map.Entry<Product, Integer>> tableView = new TableView<>();

        TableColumn<java.util.Map.Entry<Product, Integer>, String> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getKey().getProductId()));
        idColumn.setPrefWidth(80);

        TableColumn<java.util.Map.Entry<Product, Integer>, String> nameColumn = new TableColumn<>("Product");
        nameColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getKey().getName()));
        nameColumn.setPrefWidth(200);

        TableColumn<java.util.Map.Entry<Product, Integer>, String> qtyColumn = new TableColumn<>("Quantity");
        qtyColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(String.valueOf(data.getValue().getValue())));
        qtyColumn.setPrefWidth(100);

        TableColumn<java.util.Map.Entry<Product, Integer>, String> unitPriceColumn = new TableColumn<>("Unit Price");
        unitPriceColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(String.format("$%.2f", data.getValue().getKey().getSalePrice())));
        unitPriceColumn.setPrefWidth(120);

        TableColumn<java.util.Map.Entry<Product, Integer>, String> subtotalColumn = new TableColumn<>("Subtotal");
        subtotalColumn.setCellValueFactory(data -> {
            Product p = data.getValue().getKey();
            int qty = data.getValue().getValue();
            return new javafx.beans.property.SimpleStringProperty(String.format("$%.2f", p.getSalePrice() * qty));
        });
        subtotalColumn.setPrefWidth(120);

        tableView.getColumns().addAll(idColumn, nameColumn, qtyColumn, unitPriceColumn, subtotalColumn);
        tableView.getItems().addAll(items.entrySet());

        Label totalLabel = new Label("Cart Total: $" + String.format("%.2f", cart.getSubtotal()));
        totalLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        Button backBtn = new Button("Back");
        backBtn.setPrefWidth(150);
        backBtn.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white;");
        backBtn.setOnAction(e -> showCustomerDashboard());

        if (items.isEmpty()) {
            Label emptyLabel = new Label("Your cart is empty.");
            emptyLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #7f8c8d;");
            root.getChildren().addAll(titleLabel, emptyLabel, backBtn);
        } else {
            root.getChildren().addAll(titleLabel, tableView, totalLabel, backBtn);
        }

        Scene scene = new Scene(root, 900, 700);
        primaryStage.setScene(scene);
    }

    /**
     * Displays the place order scene.
     */
    private void showPlaceOrderScene() {
        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #f5f5f5;");

        Label titleLabel = new Label("Place Order");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        Customer customer = cos.getCustomer(currentUserId);
        Cart cart = customer.getCart();

        if (cart.getItems().isEmpty()) {
            Label emptyLabel = new Label("✗ Your cart is empty. Add products before placing an order.");
            emptyLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: red;");

            Button backBtn = new Button("Back");
            backBtn.setPrefWidth(150);
            backBtn.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white;");
            backBtn.setOnAction(e -> showCustomerDashboard());

            root.getChildren().addAll(titleLabel, emptyLabel, backBtn);
        } else {
            // Order summary
            Label summaryLabel = new Label("Order Summary:");
            summaryLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

            double subtotal = cart.getSubtotal();
            Label subtotalLabel = new Label("Subtotal: $" + String.format("%.2f", subtotal));

            // Delivery method selection
            Label deliveryLabel = new Label("Choose Delivery Method:");
            deliveryLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

            ToggleGroup deliveryGroup = new ToggleGroup();
            RadioButton pickupRadio = new RadioButton("PICKUP (No additional charge)");
            pickupRadio.setToggleGroup(deliveryGroup);
            pickupRadio.setSelected(true);
            RadioButton mailRadio = new RadioButton("MAIL (+$3.00)");
            mailRadio.setToggleGroup(deliveryGroup);

            VBox deliveryBox = new VBox(5);
            deliveryBox.getChildren().addAll(deliveryLabel, pickupRadio, mailRadio);

            Label deliveryFeeLabel = new Label("Delivery Fee: $0.00");
            Label totalLabel = new Label("Total: $" + String.format("%.2f", subtotal));
            totalLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

            pickupRadio.setOnAction(e -> {
                deliveryFeeLabel.setText("Delivery Fee: $0.00");
                totalLabel.setText("Total: $" + String.format("%.2f", subtotal));
            });

            mailRadio.setOnAction(e -> {
                deliveryFeeLabel.setText("Delivery Fee: $3.00");
                totalLabel.setText("Total: $" + String.format("%.2f", subtotal + 3.00));
            });

            Label messageLabel = new Label();
            messageLabel.setWrapText(true);

            Button confirmBtn = new Button("Confirm Order");
            confirmBtn.setPrefWidth(150);
            confirmBtn.setStyle("-fx-background-color: #e67e22; -fx-text-fill: white;");

            Button backBtn = new Button("Back");
            backBtn.setPrefWidth(150);
            backBtn.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white;");

            HBox buttonBox = new HBox(10);
            buttonBox.getChildren().addAll(confirmBtn, backBtn);

            confirmBtn.setOnAction(e -> {
                DeliveryMethod deliveryMethod = mailRadio.isSelected() ? DeliveryMethod.MAIL : DeliveryMethod.PICKUP;
                Order order = cos.makeOrder(currentUserId, deliveryMethod);

                if (order != null) {
                    VBox confirmationRoot = new VBox(15);
                    confirmationRoot.setPadding(new Insets(30));
                    confirmationRoot.setStyle("-fx-background-color: #f5f5f5;");
                    confirmationRoot.setAlignment(Pos.CENTER);

                    Label successLabel = new Label("✓ Order placed successfully!");
                    successLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: green;");

                    Label orderTitleLabel = new Label("ORDER CONFIRMATION");
                    orderTitleLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

                    Label orderIdLabel = new Label("Order ID: " + order.getOrderId());
                    Label orderDateLabel = new Label("Order Date: " + order.getOrderDate());
                    Label authCodeLabel = new Label("Authorization Code: " + order.getAuthCode());
                    Label totalAmountLabel = new Label("Total Amount: $" + String.format("%.2f", order.getTotal()));
                    Label deliveryMethodLabel = new Label("Delivery Method: " + order.getDeliveryMethod());

                    Label thankYouLabel = new Label("Thank you for your order!");
                    thankYouLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

                    Button okBtn = new Button("OK");
                    okBtn.setPrefWidth(150);
                    okBtn.setStyle("-fx-background-color: #3498db; -fx-text-fill: white;");
                    okBtn.setOnAction(event -> showCustomerDashboard());

                    confirmationRoot.getChildren().addAll(successLabel, orderTitleLabel, orderIdLabel,
                            orderDateLabel, authCodeLabel, totalAmountLabel, deliveryMethodLabel,
                            thankYouLabel, okBtn);

                    Scene confirmationScene = new Scene(confirmationRoot, 900, 700);
                    primaryStage.setScene(confirmationScene);
                } else {
                    messageLabel.setText("✗ Order failed!\nPossible reasons:\n" +
                            "- Payment declined by bank\n" +
                            "- Invalid credit card\n" +
                            "Please try again or contact support.");
                    messageLabel.setStyle("-fx-text-fill: red;");
                }
            });

            backBtn.setOnAction(e -> showCustomerDashboard());

            root.getChildren().addAll(titleLabel, summaryLabel, subtotalLabel, deliveryBox,
                    deliveryFeeLabel, totalLabel, messageLabel, buttonBox);
        }

        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);

        Scene scene = new Scene(scrollPane, 900, 700);
        primaryStage.setScene(scene);
    }

    /**
     * Displays the order history scene.
     */
    private void showOrdersScene() {
        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #f5f5f5;");

        Label titleLabel = new Label("Your Orders");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        java.util.List<Order> orders = cos.viewOrders(currentUserId);

        if (orders.isEmpty()) {
            Label emptyLabel = new Label("You have no orders yet.");
            emptyLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #7f8c8d;");

            Button backBtn = new Button("Back");
            backBtn.setPrefWidth(150);
            backBtn.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white;");
            backBtn.setOnAction(e -> showCustomerDashboard());

            root.getChildren().addAll(titleLabel, emptyLabel, backBtn);
        } else {
            VBox ordersBox = new VBox(20);

            for (int i = 0; i < orders.size(); i++) {
                Order order = orders.get(i);

                VBox orderBox = new VBox(10);
                orderBox.setPadding(new Insets(15));
                orderBox.setStyle("-fx-background-color: white; -fx-border-color: #bdc3c7; -fx-border-width: 1; -fx-border-radius: 5;");

                Label orderNumLabel = new Label("Order #" + (i + 1));
                orderNumLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

                Label orderIdLabel = new Label("Order ID: " + order.getOrderId());
                Label dateLabel = new Label("Date: " + order.getOrderDate());
                Label authLabel = new Label("Authorization: " + order.getAuthCode());
                Label deliveryLabel = new Label("Delivery: " + order.getDeliveryMethod());
                Label totalLabel = new Label("Total: $" + String.format("%.2f", order.getTotal()));
                totalLabel.setStyle("-fx-font-weight: bold;");

                Label itemsLabel = new Label("Items:");
                itemsLabel.setStyle("-fx-font-weight: bold;");

                VBox itemsBox = new VBox(5);
                for (java.util.Map.Entry<Product, Integer> entry : order.getItems().entrySet()) {
                    Product p = entry.getKey();
                    int qty = entry.getValue();
                    Label itemLabel = new Label(String.format("  - %s x%d @ $%.2f = $%.2f",
                            p.getName(), qty, p.getSalePrice(), p.getSalePrice() * qty));
                    itemsBox.getChildren().add(itemLabel);
                }

                orderBox.getChildren().addAll(orderNumLabel, orderIdLabel, dateLabel, authLabel,
                        deliveryLabel, totalLabel, itemsLabel, itemsBox);

                ordersBox.getChildren().add(orderBox);
            }

            ScrollPane scrollPane = new ScrollPane(ordersBox);
            scrollPane.setFitToWidth(true);
            scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

            Button backBtn = new Button("Back");
            backBtn.setPrefWidth(150);
            backBtn.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white;");
            backBtn.setOnAction(e -> showCustomerDashboard());

            root.getChildren().addAll(titleLabel, scrollPane, backBtn);
        }

        Scene scene = new Scene(root, 900, 700);
        primaryStage.setScene(scene);
    }
}

