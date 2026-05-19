package util;

/**
 * Input validation utility - demonstrates defensive programming.
 * Centralizes validation logic to avoid duplication.
 */
public class ValidationUtils {

    public static void validateNotNull(Object value, String fieldName) {
        if (value == null) {
            throw new IllegalArgumentException(fieldName + " cannot be null");
        }
    }

    public static void validateNotEmpty(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty");
        }
    }

    public static void validateStringLength(String value, int maxLength, String fieldName) {
        validateNotEmpty(value, fieldName);
        if (value.length() > maxLength) {
            throw new IllegalArgumentException(
                fieldName + " must not exceed " + maxLength + " characters"
            );
        }
    }

    public static void validateRange(int value, int min, int max, String fieldName) {
        if (value < min || value > max) {
            throw new IllegalArgumentException(
                fieldName + " must be between " + min + " and " + max
            );
        }
    }

    public static boolean isValidPostCode(String postCode) {
        if (postCode == null || postCode.length() != 8 || !postCode.contains(" ")) {
            return false;
        }

        String[] parts = postCode.split(" ");
        if (parts.length != 2) {
            return false;
        }

        String outward = parts[0];
        String inward = parts[1];

        if (outward.length() != 4 || inward.length() != 3) {
            return false;
        }

        return true;
    }
}
