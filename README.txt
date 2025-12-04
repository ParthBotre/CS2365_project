
CUSTOMER ORDERING SYSTEM (COS)
CS2365 Project - Part 3

PROJECT INFORMATION

Course:      CS2365 - Object-Oriented Programming
Project:     Customer Ordering System (COS)
Version:     3.0 (Part 3 - Console and GUI Applications)
Authors:     CS2365 Group
Date:        November 22, 2025


TABLE OF CONTENTS

1. Project Overview
2. How to Compile and Run
   A. Console Application
   B. GUI Application (JavaFX)
3. Program Features and Use Cases
   A. Console Application Features
   B. GUI Application Features
4. UML Diagram Information
5. Testing Instructions
6. Known Limitations
7. Additional Notes


1. PROJECT OVERVIEW


The Customer Ordering System (COS) is a comprehensive Java-based application 
that simulates an online shopping system. It provides functionality for:

  - Customer account creation and authentication
  - Product catalog browsing
  - Shopping cart management
  - Order placement and processing
  - Payment processing simulation
  - Order history tracking

This Part 3 submission includes:
  - A fully functional console application with an interactive menu-driven interface
  - A complete JavaFX GUI application with all functionality
  - Complete Javadoc documentation
  - Comprehensive error handling
  - UML diagram of all classes


2. HOW TO COMPILE AND RUN


IMPORTANT: This project includes TWO separate applications:
  1. Console Application (Main.java)
  2. GUI Application (MainGUI.java)

Both applications use the same underlying business logic classes and provide
the same functionality through different user interfaces.


A. CONSOLE APPLICATION


METHOD 1: Using Command Line

Step 1: Navigate to the project directory
  cd /path/to/CS2365_COS-2

Step 2: Compile all Java files
  cd src
  javac *.java

Step 3: Run the console application
  java Main

The console application will start with a text-based menu interface.


METHOD 2: Using IntelliJ IDEA

Step 1: Open the project
  - Launch IntelliJ IDEA
  - Select "Open" from the welcome screen
  - Navigate to the CS2365_COS-2 folder and select it
  - Click "OK"

Step 2: Run the console application
  - Locate Main.java in the src folder
  - Right-click on Main.java
  - Select "Run 'Main.main()'"
  - The program will start in the built-in terminal


B. GUI APPLICATION (JavaFX)


PREREQUISITES:
  - JavaFX SDK 21.0.10 is included in this project (javafx-sdk-21.0.10 folder)
  - The project is already configured with JavaFX libraries


IMPORTANT: DO NOT CHANGE THE IMPORTS IN MainGUI.java
  The imports at the top of MainGUI.java must be:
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

METHOD 1: Using IntelliJ IDEA (Recommended)

Step 1: Open the project in IntelliJ IDEA
  - Launch IntelliJ IDEA
  - Select "Open" from the welcome screen
  - Navigate to the CS2365_COS-2 folder and select it
  - Click "OK"

Step 2: Verify JavaFX is configured
  - The project already has JavaFX SDK configured in .idea/libraries/javafx_sdk_21_0.xml
  - If you see errors, go to File → Invalidate Caches... → Invalidate and Restart

Step 3: Use the existing run configuration
  - Look for the "Main" run configuration in the top right of IntelliJ
  - This configuration is already set up with:
    - Main class: MainGUI
    - VM parameters: --module-path $PROJECT_DIR$/javafx-sdk-21.0.10/lib --add-modules javafx.controls,javafx.fxml,javafx.base,javafx.graphics
  - Click the green Run button (or press Shift+F10)
  - The GUI window should open

Step 4: Alternative - Create new run configuration (if needed)
  - Go to Run → Edit Configurations
  - Click "+" and select "Application"
  - Name: MainGUI
  - Main class: MainGUI
  - Module: CS2365_COS
  - VM options: --module-path $PROJECT_DIR$/javafx-sdk-21.0.10/lib --add-modules javafx.controls,javafx.fxml,javafx.base,javafx.graphics
  - Click "OK" and run


TROUBLESHOOTING:

If you get compilation errors:
  1. Make sure the imports in MainGUI.java are correct (see IMPORTANT section above)
  2. In IntelliJ: File → Invalidate Caches... → Invalidate and Restart
  3. Make sure you're using the correct run configuration with VM parameters

If the GUI doesn't open:
  1. Check that JavaFX SDK is in the javafx-sdk-21.0.10 folder
  2. Verify the VM parameters in the run configuration
  3. Try running from command line to see error messages
  - Search for "JavaFX" and install the plugin
  - Restart IntelliJ IDEA

Step 2: Run the GUI application
  - Locate MainGUI.java in the src folder
  - Right-click on MainGUI.java
  - Select "Run 'MainGUI.main()'"
  - The plugin will handle JavaFX configuration automatically


GUI APPLICATION FEATURES:

The GUI application provides a modern graphical interface with:
  - Welcome screen with navigation buttons
  - Account creation form
  - Login form with security question verification
  - Customer dashboard with menu buttons
  - Product catalog table view
  - Shopping cart display
  - Order placement with delivery method selection
  - Order history with detailed information
  - Color-coded buttons and clear visual feedback
  - Scrollable content areas for long lists


3. PROGRAM FEATURES AND USE CASES


A. CONSOLE APPLICATION FEATURES


The console application provides a menu-driven interface with the following
features:

MAIN MENU (Non-Authenticated Users)

  1. Create Account
     - Validates user ID uniqueness
     - Enforces password requirements:
       * Minimum 6 characters
       * At least one uppercase letter
       * At least one digit
       * At least one special character (@#$%&*)
     - Collects customer information (name, address, credit card)
     - Sets up security question/answer for account recovery
     
  2. Login
     - Validates credentials (user ID, password)
     - Requires security answer for additional verification
     - Provides error messages for invalid attempts
     
  3. Browse Catalog (Guest)
     - Displays all available products
     - Shows product details (ID, name, description, prices)
     - No authentication required
     
  4. Exit
     - Safely exits the application

CUSTOMER MENU (Authenticated Users)

  1. Browse Catalog
     - Displays all products with detailed information
     - Shows regular price vs. sale price
     
  2. Add Product to Cart
     - Prompts for Product ID and quantity
     - Validates product existence
     - Validates quantity (must be positive)
     - Provides immediate feedback
     
  3. View Cart
     - Displays all items in the cart
     - Shows quantity, unit price, and subtotal for each item
     - Calculates and displays cart total
     
  4. Place Order
     - Shows order summary with all items
     - Allows selection of delivery method:
       * PICKUP: No additional charge
       * MAIL: +$3.00 shipping fee
     - Displays total cost including delivery
     - Requires order confirmation
     - Processes payment through simulated payment processor
     - Generates authorization code on success
     - Provides detailed order confirmation
     - Clears cart after successful order
     
  5. View My Orders
     - Displays complete order history
     - Shows order details:
       * Order ID
       * Order date
       * Authorization code
       * Delivery method
       * Total amount
       * Individual items with quantities and prices
     
  6. Logout
     - Safely logs out the current user
     - Returns to main menu
     
  7. Exit
     - Safely exits the application


B. GUI APPLICATION FEATURES


The GUI application provides the same functionality as the console application
through a modern graphical user interface:

WELCOME SCREEN

  - Create Account Button
    Opens a form with fields for:
      * User ID
      * Password (with requirements displayed)
      * Full Name
      * Address
      * Credit Card Number
      * Security Question
      * Security Answer
    Provides immediate feedback on success or failure
    
  - Login Button
    Opens a login form with:
      * User ID field
      * Password field
      * Security question (displayed after entering User ID)
      * Security answer field
    Shows personalized welcome message on successful login
    
  - Browse Catalog (Guest) Button
    Opens a table view of all products
    No login required
    Can navigate back to welcome screen
    
  - Exit Button
    Closes the application

CUSTOMER DASHBOARD (After Login)

  - Welcome message with customer name
  - Navigation buttons for all customer functions:
    
    1. Browse Catalog
       - Table view of all products
       - Columns: ID, Name, Description, Regular Price, Sale Price
       - Scrollable if many products
       
    2. Add Product to Cart
       - Form with Product ID and Quantity fields
       - Immediate validation and feedback
       - Success/error messages displayed
       
    3. View Cart
       - Table view of cart items
       - Columns: ID, Product, Quantity, Unit Price, Subtotal
       - Total amount displayed at bottom
       - Shows "empty cart" message if no items
       
    4. Place Order
       - Order summary display
       - Radio buttons for delivery method selection:
         * PICKUP (No additional charge)
         * MAIL (+$3.00)
       - Dynamic total calculation based on delivery method
       - Confirm Order button
       - Order confirmation screen with:
         * Order ID
         * Order Date
         * Authorization Code
         * Total Amount
         * Delivery Method
       - Returns to dashboard after confirmation
       
    5. View My Orders
       - Scrollable list of all orders
       - Each order shows:
         * Order number
         * Order ID
         * Date
         * Authorization code
         * Delivery method
         * Total amount
         * List of items with quantities and prices
       - Shows "no orders yet" message if empty
       
    6. Logout
       - Returns to welcome screen
       - Clears current session
       
    7. Exit
       - Closes the application


C. SAMPLE PRODUCTS

Both applications are pre-loaded with 7 sample products:
  - P001: Laptop ($1299.99)
  - P002: Wireless Mouse ($39.99)
  - P003: Mechanical Keyboard ($99.99)
  - P004: Monitor ($349.99)
  - P005: USB-C Hub ($49.99)
  - P006: Webcam ($69.99)
  - P007: Headset ($129.99)


4. UML DIAGRAM INFORMATION


The project includes a UML diagram (COS_UML.puml) that represents all classes
and their relationships:

CLASSES INCLUDED:
  - COSSystem: Main system controller
  - Customer: Represents a customer account
  - Product: Represents a product in the catalog
  - Cart: Shopping cart for customers
  - Catalog: Product catalog manager
  - Order: Represents a customer order
  - PaymentProcessor: Simulates payment processing
  - DeliveryMethod: Enum for delivery options
  - PasswordUtil: Utility for password validation
  - Main: Console application entry point
  - MainGUI: GUI application entry point

RELATIONSHIPS:
  - COSSystem manages Customers, Catalog, and Orders
  - Customer has a Cart
  - Cart contains Products with quantities
  - Order contains Products with quantities
  - PaymentProcessor is used by COSSystem
  - DeliveryMethod is used by Order

The UML diagram uses standard UML notation and clearly illustrates:
  - Class attributes (fields)
  - Class methods
  - Relationships (association, composition, dependency)
  - Visibility modifiers (public, private)


5. TESTING INSTRUCTIONS


Both applications support the same use cases and can be tested similarly.
The following test cases apply to both console and GUI applications:


A. TEST CASE 1: Account Creation

Purpose: Verify account creation with validation

Steps (Console):
1. Run the application
2. Select option 1 (Create Account) from the Main Menu
3. Enter test data

Steps (GUI):
1. Run MainGUI
2. Click "Create Account" button
3. Fill in the form with test data

Test Data:
   User ID: testuser1
   Password: Test@123
   Full Name: John Doe
   Address: 123 Main St, Lubbock, TX
   Credit Card: 1234567812345678
   Security Question: What is your pet's name?
   Security Answer: Buddy

Expected Result: 
  "Account created successfully!" message appears

Test Variations:
  a) Duplicate User ID → Should fail with error message
  b) Invalid Password → Should fail with error message
  c) Missing Information → Should fail with error message


B. TEST CASE 2: Login

Purpose: Verify authentication system

Steps (Console):
1. Select option 2 (Login) from the Main Menu
2. Enter credentials

Steps (GUI):
1. Click "Login" button
2. Enter User ID (security question appears)
3. Enter password and security answer
4. Click "Login" button

Test Data:
   User ID: testuser1
   Password: Test@123
   Security Answer: Buddy

Expected Result: 
  "Login successful!" message with personalized greeting
  Customer Menu/Dashboard appears

Test Variations:
  a) Wrong password → Should fail with "Invalid credentials"
  b) Wrong security answer → Should fail with "Invalid credentials"
  c) Non-existent user ID → Should fail with "User not found"


C. TEST CASE 3: Browse Catalog

Purpose: Verify catalog display functionality

Steps (Console):
1. From Main Menu, select option 3 (Browse Catalog - Guest)
   OR
   Login and select option 1 (Browse Catalog) from Customer Menu

Steps (GUI):
1. Click "Browse Catalog (Guest)" from welcome screen
   OR
   Login and click "Browse Catalog" from dashboard

Expected Result:
   All 7 products displayed
   Columns: ID, Name, Description, Regular Price, Sale Price
   All prices formatted correctly with $ symbol


D. TEST CASE 4: Shopping Cart Operations

Purpose: Verify cart management

Steps (Console):
1. Login to an account
2. Select option 2 (Add Product to Cart)
3. Add multiple products
4. Select option 3 (View Cart)

Steps (GUI):
1. Login to an account
2. Click "Add Product to Cart"
3. Enter Product ID and Quantity, click "Add to Cart"
4. Repeat for multiple products
5. Click "View Cart"

Test Data:
   - Product ID: P001, Quantity: 1
   - Product ID: P002, Quantity: 2

Expected Result:
   Cart displays all added items with correct quantities
   Unit prices match catalog prices
   Subtotals calculated correctly
   Cart total is accurate

Test Variations:
  a) Invalid Product ID → Should show error message
  b) Invalid quantity (0 or negative) → Should show error message
  c) Non-numeric quantity → Should show error message


E. TEST CASE 5: Order Placement

Purpose: Verify end-to-end order processing

Steps (Console):
1. Login and add items to cart
2. Select option 4 (Place Order)
3. Review order summary
4. Choose delivery method
5. Confirm order

Steps (GUI):
1. Login and add items to cart
2. Click "Place Order"
3. Review order summary
4. Select delivery method (radio button)
5. Click "Confirm Order"

Expected Result:
   Order summary shows correct subtotal
   Delivery fee ($3.00) added for MAIL option
   Total calculated correctly
   Payment processed successfully (90% success rate)
   Order confirmation displayed with:
    - Order ID (UUID format)
    - Order date and time
    - 4-digit authorization code
    - Total amount
    - Delivery method
   Cart is emptied after successful order

Test Variations:
  a) Empty cart → Should display "cart is empty" message
  b) Choose PICKUP → Should have $0.00 delivery fee
  c) Payment denial → Should show error message (10% chance)


F. TEST CASE 6: View Order History

Purpose: Verify order history display

Steps (Console):
1. Login to account that has placed orders
2. Select option 5 (View My Orders)

Steps (GUI):
1. Login to account that has placed orders
2. Click "View My Orders"

Expected Result:
   All orders displayed with complete details
   Each order shows:
    - Order number
    - Order ID
    - Date
    - Authorization code
    - Delivery method
    - Total amount
    - List of items with quantities and prices

Test Variations:
  a) New account with no orders → Should display "no orders yet"


G. TEST CASE 7: Logout

Purpose: Verify logout functionality

Steps (Console):
1. Login to an account
2. Select option 6 (Logout)

Steps (GUI):
1. Login to an account
2. Click "Logout" button

Expected Result:
   "Logged out successfully" message (console) or return to welcome screen (GUI)
   Cannot access Customer Menu/Dashboard without logging in again


6. KNOWN LIMITATIONS


1. Payment Processing:
   - Simulated only - no real payment gateway integration
   - No actual credit card validation beyond null/empty check

2. Data Persistence:
   - No database integration
   - All data is lost when application exits
   - Data stored in memory only during runtime
   - Data is NOT shared between console and GUI applications
     (each runs in its own process with separate data)

3. Security:
   - Passwords stored in plain text (not hashed)
   - No encryption for sensitive data
   - Security answers case-sensitive and stored in plain text

4. Cart Functionality:
   - Cannot remove individual items from cart
   - Cannot modify quantities after adding
   - Cart cleared only after successful order

5. Input Validation:
   - Credit card number format not validated (only checked for non-empty)
   - No verification of address format
   - No email validation (email field not included)

6. Concurrency:
   - Single-user application
   - No multi-threading support
   - No concurrent transaction handling

7. JavaFX Requirements:
   - GUI application requires JavaFX SDK to be installed
   - JavaFX not included in Java 11+ by default
   - Must configure JavaFX separately for GUI application


7. ADDITIONAL NOTES


A. PASSWORD REQUIREMENTS

All passwords must contain:
   Minimum 6 characters
   At least one uppercase letter (A-Z)
   At least one digit (0-9)
   At least one special character from: @ # $ % & *

Valid example: "Pass@123"
Invalid examples: "pass123", "PASSWORD", "Pass1234"


B. PAYMENT PROCESSING SIMULATION

The PaymentProcessor class simulates real payment processing with:
  - Generates 4-digit authorization codes (1000-9999)
  - Validates credit card is not null/empty
  - Randomly denies approximately 10% of transactions

To test payment denial scenarios, place multiple orders - approximately 1 in 10
will fail due to simulated bank denial.


C. DELIVERY OPTIONS

  PICKUP: Customer picks up order at store location
          - No additional charge
          - Immediate availability
  
  MAIL:   Order shipped to customer address
          - Fixed $3.00 shipping fee
          - Uses address from customer profile


D. CODE QUALITY

All Java files include:
   Comprehensive Javadoc comments
   Proper exception handling
   Input validation
   Clear variable and method names
   Consistent formatting and indentation
   No compiler warnings or errors


E. APPLICATION SEPARATION

The console application (Main.java) and GUI application (MainGUI.java) are
separate entry points that use the same business logic classes:
  - COSSystem
  - Customer
  - Product
  - Cart
  - Catalog
  - Order
  - PaymentProcessor
  - DeliveryMethod
  - PasswordUtil

Both applications provide identical functionality through different user
interfaces. They do NOT share data between instances (each runs independently).


F. JAVA VERSION COMPATIBILITY

  - Console Application: Works with Java 8 or higher
  - GUI Application: Requires Java 8 or higher with JavaFX SDK

For best results, use Java 11 or higher with JavaFX 11+ SDK.


END OF DOCUMENTATION

