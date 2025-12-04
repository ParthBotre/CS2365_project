/**
 * Utility class for password validation.
 * Ensures passwords meet security requirements.
 */
public class PasswordUtil {
    /**
     * Validates a password against security requirements.
     * Requirements:
     * - At least 6 characters long
     * - Contains at least one digit
     * - Contains at least one uppercase letter
     * - Contains at least one special character (@#$%&*)
     *
     * @param pwd the password to validate
     * @return true if password meets all requirements, false otherwise
     */
    public static boolean isValid(String pwd) {
        if (pwd == null || pwd.length() < 6) return false;
        boolean hasDigit = false, hasSpecial = false, hasUpper = false;
        String specials = "@#$%&*";
        for (char c : pwd.toCharArray()) {
            if (Character.isDigit(c)) hasDigit = true;
            if (Character.isUpperCase(c)) hasUpper = true;
            if (specials.indexOf(c) >= 0) hasSpecial = true;
        }
        return hasDigit && hasSpecial && hasUpper;
    }
}