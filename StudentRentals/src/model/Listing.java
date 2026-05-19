package model;

import java.time.LocalDate;
import java.util.*;

/**
 * Represents a rental listing with immutable properties and encapsulation.
 * Demonstrates proper data structure usage and validation.
 */
public class Listing {
    private final int id;
    private final Location location;
    private final int pricePerWeek;
    private final LocalDate startDate;
    private final LocalDate endDate;
    private final List<String> amenities;
    private final HomeOwner owner;
    private Student bookedStudent;

    /**
     * Constructor validates all parameters before creating instance.
     */
    public Listing(int id, Location location, int pricePerWeek, LocalDate startDate, 
                   LocalDate endDate, List<String> amenities, HomeOwner owner) {
        this.id = id;
        this.location = Objects.requireNonNull(location, "Location cannot be null");
        this.pricePerWeek = validatePrice(pricePerWeek);
        this.startDate = validateStartDate(startDate);
        this.endDate = validateEndDate(endDate);
        this.amenities = new ArrayList<>(validateAmenities(amenities));
        this.owner = Objects.requireNonNull(owner, "Owner cannot be null");
        this.bookedStudent = null;
    }

    private int validatePrice(int price) {
        if (price <= 0 || price > 10000) {
            throw new IllegalArgumentException("Price must be between 1 and 10000");
        }
        return price;
    }

    private LocalDate validateStartDate(LocalDate date) {
        if (date == null || date.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Start date must be in the future");
        }
        return date;
    }

    private LocalDate validateEndDate(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("End date cannot be null");
        }
        if (date.isBefore(startDate)) {
            throw new IllegalArgumentException("End date must be after start date");
        }
        return date;
    }

    private List<String> validateAmenities(List<String> amenities) {
        if (amenities == null) {
            return new ArrayList<>();
        }
        List<String> validated = new ArrayList<>();
        for (String amenity : amenities) {
            if (amenity != null && !amenity.trim().isEmpty() && amenity.length() <= 100) {
                validated.add(amenity.trim());
            }
        }
        return validated;
    }

    public int getId() { return id; }
    public Location getLocation() { return location; }
    public int getPricePerWeek() { return pricePerWeek; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public List<String> getAmenities() { return new ArrayList<>(amenities); }
    public HomeOwner getOwner() { return owner; }
    public Student getBookedStudent() { return bookedStudent; }
    public boolean isBooked() { return bookedStudent != null; }

    /**
     * Books the listing for a student - demonstrates state management.
     */
    public void bookForStudent(Student student) {
        if (isBooked()) {
            throw new IllegalStateException("Listing is already booked");
        }
        this.bookedStudent = student;
    }

    /**
     * Cancels booking - demonstrates state management.
     */
    public void cancelBooking() {
        this.bookedStudent = null;
    }

    public String toCSVFormat() {
        String amenitiesStr = String.join("|", amenities);
        String studentStr = bookedStudent != null ? bookedStudent.getUserName() + " " + bookedStudent.getPassword() : "";
        
        return String.format("%d,%s,%s,%d,%s %s,%s,%s %s,%s %s,%s",
            id,
            location.getAddress(),
            location.getPostCode(),
            pricePerWeek,
            startDate,
            endDate,
            amenitiesStr,
            owner.getFirstName(),
            owner.getLastName(),
            owner.getUserName(),
            owner.getPassword(),
            studentStr);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Listing)) return false;
        Listing listing = (Listing) o;
        return id == listing.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("Listing #%d: %s - £%d/week (Owner: %s)", 
            id, location, pricePerWeek, owner.getFirstName() + " " + owner.getLastName());
    }
}
