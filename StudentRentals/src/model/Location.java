package model;

import java.util.Objects;

/**
 * Value object representing a location with validation.
 * Demonstrates abstraction and encapsulation of related data.
 */
public class Location {
    private final String address;
    private final String postCode;

    public Location(String address, String postCode) {
        this.address = validateAddress(address);
        this.postCode = validatePostCode(postCode);
    }

    private String validateAddress(String address) {
        if (address == null || address.trim().isEmpty() || address.length() > 100) {
            throw new IllegalArgumentException("Address must be between 1 and 100 characters");
        }
        return address.trim();
    }

    /**
     * Validates UK postcode format (e.g., YO23 1EX).
     */
    private String validatePostCode(String postCode) {
        if (postCode == null || postCode.length() != 8 || !postCode.contains(" ")) {
            throw new IllegalArgumentException("Postcode must be in format: YO23 1EX");
        }

        String[] parts = postCode.split(" ");
        if (parts.length != 2 || parts[0].length() != 4 || parts[1].length() != 3) {
            throw new IllegalArgumentException("Invalid postcode format");
        }

        String outward = parts[0];
        String inward = parts[1];

        // Outward code validation
        for (int i = 0; i < 2; i++) {
            if (!Character.isLetter(outward.charAt(i))) {
                throw new IllegalArgumentException("Postcode area must start with letters");
            }
        }

        // Inward code validation
        if (!Character.isDigit(inward.charAt(0)) || !Character.isLetter(inward.charAt(1)) || 
            !Character.isLetter(inward.charAt(2))) {
            throw new IllegalArgumentException("Invalid postcode inward code");
        }

        return postCode.trim();
    }

    public String getAddress() { return address; }
    public String getPostCode() { return postCode; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Location)) return false;
        Location location = (Location) o;
        return address.equalsIgnoreCase(location.address) && postCode.equalsIgnoreCase(location.postCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(address.toLowerCase(), postCode.toLowerCase());
    }

    @Override
    public String toString() {
        return String.format("%s, %s", address, postCode);
    }
}
