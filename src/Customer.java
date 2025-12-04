import java.util.Objects;

/**
 * Represents a customer in the ordering system.
 * Contains customer information, authentication details, and shopping cart.
 */
public class Customer {
    private final String id;
    private String password;
    private String name;
    private String address;
    private String creditCard;
    private String securityQuestion;
    private String securityAnswer;
    private final Cart cart = new Cart();

    /**
     * Constructs a new Customer with the specified ID and password.
     *
     * @param id       unique customer ID
     * @param password customer password
     */
    public Customer(String id, String password) {
        this.id = id;
        this.password = password;
    }

    /**
     * Gets the customer ID.
     * @return the customer ID
     */
    public String getId() { return id; }
    
    /**
     * Gets the customer name.
     * @return the customer name
     */
    public String getName() { return name; }
    
    /**
     * Sets the customer name.
     * @param name the name to set
     */
    public void setName(String name) { this.name = name; }
    
    /**
     * Gets the customer address.
     * @return the customer address
     */
    public String getAddress() { return address; }
    
    /**
     * Sets the customer address.
     * @param address the address to set
     */
    public void setAddress(String address) { this.address = address; }
    
    /**
     * Gets the customer credit card number.
     * @return the credit card number
     */
    public String getCreditCard() { return creditCard; }
    
    /**
     * Sets the customer credit card number.
     * @param creditCard the credit card number to set
     */
    public void setCreditCard(String creditCard) { this.creditCard = creditCard; }
    
    /**
     * Gets the customer's shopping cart.
     * @return the shopping cart
     */
    public Cart getCart() { return cart; }
    
    /**
     * Sets the security question and answer for account recovery.
     * @param question the security question
     * @param answer   the security answer
     */
    public void setSecurityQA(String question, String answer) { 
        this.securityQuestion = question; 
        this.securityAnswer = answer; 
    }
    
    /**
     * Gets the security question.
     * @return the security question
     */
    public String getSecurityQuestion() { return securityQuestion; }

    /**
     * Validates a password attempt against the stored password.
     *
     * @param attempt the password to validate
     * @return true if password matches, false otherwise
     */
    public boolean validatePassword(String attempt) {
        return Objects.equals(password, attempt);
    }

    /**
     * Validates a security answer attempt.
     *
     * @param attempt the answer to validate
     * @return true if answer matches, false otherwise
     */
    public boolean validateSecurityAnswer(String attempt) {
        return securityAnswer != null && securityAnswer.equals(attempt);
    }

    /**
     * Sets a new password if it meets validation requirements.
     *
     * @param newPassword the new password to set
     * @return true if password was changed, false if invalid
     */
    public boolean setPasswordIfValid(String newPassword) {
        if (PasswordUtil.isValid(newPassword)) {
            this.password = newPassword;
            return true;
        }
        return false;
    }
}