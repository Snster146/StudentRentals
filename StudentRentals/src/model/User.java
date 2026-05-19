package model;

import java.util.Objects;

/**
 * Abstract base class for all user types in the system.
 * Demonstrates encapsulation and inheritance principles.
 */
public abstract class User {
    private final int id;
    private final String firstName;
    private final String lastName;
    private final String userName;
    private final String password;
    private final int age;

    /**
     * Protected constructor to enforce immutability for user records.
     */
    protected User(int id, String firstName, String lastName, String userName, String password, int age) {
        this.id = id;
        this.firstName = validateString(firstName, "First name");
        this.lastName = validateString(lastName, "Last name");
        this.userName = validateUserName(userName);
        this.password = validatePassword(password);
        this.age = validateAge(age);
    }

    /**
     * Validates string fields - demonstrates input validation best practice.
     */
    private String validateString(String value, String fieldName) {
        if (value == null || value.trim().isEmpty() || value.length() > 50) {
            throw new IllegalArgumentException(fieldName + " must be between 1 and 50 characters");
        }
        return value.trim();
    }

    /**
     * Validates username format - demonstrates specific validation logic.
     */
    private String validateUserName(String userName) {
        if (userName == null || userName.contains(" ") || userName.length() > 50) {
            throw new IllegalArgumentException("Username must not contain spaces and be <= 50 characters");
        }
        return userName;
    }

    /**
     * Validates password strength - demonstrates complex validation.
     */
    private String validatePassword(String password) {
        final int MIN_LENGTH = 8;
        final int MIN_UPPERCASE = 2;
        final int MIN_LOWERCASE = 2;
        final int MIN_DIGITS = 2;
        final int MIN_SPECIAL = 2;

        int uppercase = 0, lowercase = 0, digits = 0, special = 0;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) uppercase++;
            else if (Character.isLowerCase(c)) lowercase++;
            else if (Character.isDigit(c)) digits++;
            else if (isSpecialCharacter(c)) special++;
        }

        if (password.length() < MIN_LENGTH || uppercase < MIN_UPPERCASE || 
            lowercase < MIN_LOWERCASE || digits < MIN_DIGITS || special < MIN_SPECIAL) {
            throw new IllegalArgumentException(
                "Password must be at least 8 chars with 2+ uppercase, 2+ lowercase, 2+ digits, 2+ special chars"
            );
        }
        return password;
    }

    private boolean isSpecialCharacter(char c) {
        return (c >= 33 && c <= 46) || c == 64;
    }

    /**
     * Validates age is within reasonable bounds.
     */
    private int validateAge(int age) {
        if (age < 17 || age > 120) {
            throw new IllegalArgumentException("Age must be between 17 and 120");
        }
        return age;
    }

    // Getters - read-only access to immutable fields
    public int getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getUserName() { return userName; }
    public String getPassword() { return password; }
    public int getAge() { return age; }

    /**
     * Abstract method - forces subclasses to define their role-specific behavior.
     */
    public abstract String getUserRole();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User)) return false;
        User user = (User) o;
        return id == user.id && userName.equals(user.userName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, userName);
    }

    @Override
    public String toString() {
        return String.format("%s: %s %s (ID: %d)", getUserRole(), firstName, lastName, id);
    }
}
