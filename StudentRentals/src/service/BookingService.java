package service;

import model.Booking;
import model.Student;
import model.HomeOwner;
import model.Listing;
import model.BookingStatus;
import persistence.BookingRepository;
import persistence.ListingRepository;
import java.util.List;

/**
 * Service for managing bookings - demonstrates Service Pattern and Observer-like pattern.
 * Encapsulates business logic for booking operations.
 */
public class BookingService {
    private final BookingRepository bookingRepo;
    private final ListingRepository listingRepo;

    public BookingService() {
        this.bookingRepo = BookingRepository.getInstance();
        this.listingRepo = ListingRepository.getInstance();
    }

    /**
     * Creates a new booking request.
     * Validates that listing is available before creating booking.
     */
    public Booking createBooking(Listing listing, Student student) {
        if (listing.isBooked()) {
            throw new IllegalStateException("Listing is already booked");
        }

        int id = bookingRepo.getNextId();
        Booking booking = new Booking(id, listing, student);
        bookingRepo.save(booking);
        return booking;
    }

    /**
     * Accepts a booking request.
     * Updates both booking status and listing availability.
     */
    public void acceptBooking(Booking booking) {
        booking.accept();
        bookingRepo.update(booking);
        listingRepo.update(booking.getListing());
    }

    /**
     * Rejects a booking request.
     */
    public void rejectBooking(Booking booking) {
        booking.reject();
        bookingRepo.update(booking);
    }

    /**
     * Gets pending booking requests for a home owner.
     * O(n) operation where n is number of bookings.
     */
    public List<Booking> getPendingBookingsForOwner(HomeOwner owner) {
        return bookingRepo.findPendingByHomeOwner(owner);
    }

    /**
     * Gets all bookings for a student.
     * O(n) operation.
     */
    public List<Booking> getBookingsForStudent(Student student) {
        return bookingRepo.findByStudent(student);
    }

    /**
     * Gets bookings by status.
     * O(n) operation.
     */
    public List<Booking> getBookingsByStatus(BookingStatus status) {
        return bookingRepo.findByStatus(status);
    }
}
