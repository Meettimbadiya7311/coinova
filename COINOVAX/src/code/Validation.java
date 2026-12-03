
package code;

import exception.ValidationException;
import java.math.BigDecimal;
import java.util.regex.Pattern;

public class Validation {

    // Email regex pattern
    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);


    // username velidation
    public static void validateUsername(String username) throws ValidationException {
        if (username == null || username.trim().isEmpty()) {
            throw new ValidationException("Username cannot be empty!");
        }
        if (username.length() < 3 || username.length() > 50) {
            throw new ValidationException("Username must be between 3 and 50 characters!");
        }
    }


     //Validate password
    public static void validatePassword(String password) throws ValidationException {
        if (password == null || password.trim().isEmpty()) {
            throw new ValidationException("Password cannot be empty!");
        }
        if (password.length() < 6) {
            throw new ValidationException("Password must be at least 6 characters long!");
        }
    }


     // Validate email

    public static void validateEmail(String email) throws ValidationException {
        if (email == null || email.trim().isEmpty()) {
            throw new ValidationException("Email cannot be empty!");
        }
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new ValidationException("Invalid email format!");
        }
    }

    // Validate full name

    public static void validateFullName(String fullName) throws ValidationException {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new ValidationException("Full name cannot be empty!");
        }
        if (fullName.length() < 2 || fullName.length() > 100) {
            throw new ValidationException("Full name must be between 2 and 100 characters!");
        }
    }


     // Validate amount

    public static void validateAmount(BigDecimal amount) throws ValidationException {
        if (amount == null) {
            throw new ValidationException("Amount cannot be empty!");
        }
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValidationException("Amount must be greater than zero!");
        }
    }


     // Validate month (1-12)

    public static void validateMonth(int month) throws ValidationException {
        if (month < 1 || month > 12) {
            throw new ValidationException("Month must be between 1 and 12!");
        }
    }


     // Validate year (reasonable range)

    public static void validateYear(int year) throws ValidationException {
        int currentYear = java.time.Year.now().getValue();
        if (year < 2000 || year > currentYear + 10) {
            throw new ValidationException("Year must be between 2000 and " + (currentYear + 10) + "!");
        }
    }
}
