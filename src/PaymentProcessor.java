import java.util.Random;

/**
 * Simulates a payment processing system for credit card transactions.
 * Provides basic validation and authorization code generation.
 */
public class PaymentProcessor {
    private final Random rng = new Random();

    /**
     * Attempts to charge a credit card for the specified amount.
     * This is a simulation that validates the card and randomly generates
     * success or denial scenarios.
     *
     * @param creditCard the credit card number to charge
     * @param amount     the amount to charge
     * @return a 4-digit authorization code if approved, null if denied
     */
    public String charge(String creditCard, double amount) {
        // Very simple simulation: fail if credit card is null/empty, or randomly fail at 10% rate.
        if (creditCard == null || creditCard.trim().isEmpty()) return null;
        if (rng.nextDouble() < 0.10) return null; // simulate denial
        int code = 1000 + rng.nextInt(9000);
        return String.valueOf(code);
    }
}