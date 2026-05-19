package service;

import model.Student;
import model.HomeOwner;
import model.Listing;
import java.time.LocalDate;
import java.util.List;

/**
 * Facade pattern implementation - provides simplified interface to complex subsystem.
 * Coordinates multiple services for high-level operations.
 * This is the main entry point for business logic.
 */
public class RentalSystemFacade {
    private final UserFactory userFactory;
    private final AuthenticationService authService;
    private final ListingService listingService;
    private final BookingService bookingService;

    public RentalSystemFacade() {
        this.userFactory = new UserFactory();
        this.authService = new AuthenticationService();
        this.listingService = new ListingService();
        this.bookingService = new BookingService();
    }

    // User Management Operations
    public Student registerStudent(String firstName, String lastName, String userName, 
                                   String password, int age) {
        return userFactory.createStudent(firstName, lastName, userName, password, age);
    }

    public HomeOwner registerHomeOwner(String firstName, String lastName, String userName, 
                                       String password, int age) {
        return userFactory.createHomeOwner(firstName, lastName, userName, password, age);
    }

    public boolean authenticateUser(String userName, String password) {
        return authService.authenticateStudent(userName, password).isPresent() ||
               authService.authenticateHomeOwner(userName, password).isPresent();
    }

    // Listing Operations
    public Listing createListing(HomeOwner owner, String address, String postCode,
                                 int pricePerWeek, LocalDate startDate, LocalDate endDate,
                                 List<String> amenities) {
        return listingService.createListing(owner, address, postCode, pricePerWeek, 
                                           startDate, endDate, amenities);
    }

    public List<Listing> getAvailableListingsSortedByPrice() {
        return listingService.getAvailableListingsSortedByPrice();
    }

    public List<Listing> searchListingsByPostCode(String postCode) {
        return listingService.searchListingsByPostCode(postCode);
    }

    public List<Listing> getAllListings() {
        return listingService.getAllListings();
    }
}
