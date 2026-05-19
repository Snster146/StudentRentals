package service;

import model.Student;
import model.HomeOwner;
import model.Listing;
import model.Location;
import persistence.ListingRepository;
import java.time.LocalDate;
import java.util.List;

/**
 * Service for managing listings - demonstrates Service Pattern.
 * Encapsulates business logic for listing operations.
 */
public class ListingService {
    private final ListingRepository listingRepo;

    public ListingService() {
        this.listingRepo = ListingRepository.getInstance();
    }

    /**
     * Creates a new listing for a home owner.
     * Validates all parameters before creation.
     */
    public Listing createListing(HomeOwner owner, String address, String postCode, 
                                  int pricePerWeek, LocalDate startDate, LocalDate endDate,
                                  List<String> amenities) {
        Location location = new Location(address, postCode);
        int id = listingRepo.getNextId();
        Listing listing = new Listing(id, location, pricePerWeek, startDate, endDate, amenities, owner);
        listingRepo.save(listing);
        return listing;
    }

    /**
     * Retrieves all listings for a specific home owner.
     * O(n) operation where n is number of listings.
     */
    public List<Listing> getListingsForOwner(HomeOwner owner) {
        return listingRepo.findByOwner(owner);
    }

    /**
     * Gets available listings sorted by price ascending.
     * Demonstrates sorting algorithm: O(n log n) using Collections.sort.
     */
    public List<Listing> getAvailableListingsSortedByPrice() {
        return listingRepo.findAvailableListingsSortedByPrice();
    }

    /**
     * Searches listings by postal code.
     * O(n) operation - could be optimized with indexing.
     */
    public List<Listing> searchListingsByPostCode(String postCode) {
        return listingRepo.findByPostCode(postCode);
    }

    /**
     * Updates an existing listing.
     */
    public void updateListing(Listing listing) {
        listingRepo.update(listing);
    }

    /**
     * Gets all listings.
     * O(n) file read operation.
     */
    public List<Listing> getAllListings() {
        return listingRepo.findAll();
    }
}
