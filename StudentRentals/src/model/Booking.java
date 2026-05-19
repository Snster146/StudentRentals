package model;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Represents a booking with immutable properties and state management.
 * Demonstrates encapsulation and single responsibility principle.
 */
public class Booking {
    private final int id;
    private final Listing listing;
    private final Student student;
    private BookingStatus status;
    private final LocalDateTime createdAt;

    /**
     * Constructor creates a new booking in PENDING state.
     */
    public Booking(int id, Listing listing, Student student) {
        this.id = id;
        this.listing = Objects.requireNonNull(listing, "Listing cannot be null");
        this.student = Objects.requireNonNull(student, "Student cannot be null");
        this.status = BookingStatus.PENDING;
        this.createdAt = LocalDateTime.now();
    }

    public int getId() { return id; }
    public Listing getListing() { return listing; }
    public Student getStudent() { return student; }
    public BookingStatus getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    /**
     * Accepts the booking - demonstrates state transition.
     */
    public void accept() {
        if (status != BookingStatus.PENDING) {
            throw new IllegalStateException("Only pending bookings can be accepted");
        }
        this.status = BookingStatus.ACCEPTED;
        listing.bookForStudent(student);
    }

    /**
     * Rejects the booking - demonstrates state transition.
     */
    public void reject() {
        if (status != BookingStatus.PENDING) {
            throw new IllegalStateException("Only pending bookings can be rejected");
        }
        this.status = BookingStatus.REJECTED;
    }

    public String toCSVFormat() {
        return String.format("%d,%s,%s %s,%s %s,%s",
            id,
            listing.toCSVFormat(),
            student.getUserName(),
            student.getPassword(),
            student.getFirstName(),
            student.getLastName(),
            status.getValue());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Booking)) return false;
        Booking booking = (Booking) o;
        return id == booking.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("Booking #%d: %s for %s (Status: %s)", 
            id, listing, student.getFirstName() + " " + student.getLastName(), status);
    }
}
