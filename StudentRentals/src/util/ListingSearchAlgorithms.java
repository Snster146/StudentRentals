package util;

import model.Listing;
import java.util.*;

/**
 * Search algorithms demonstrating different approaches and their complexity.
 */
public class ListingSearchAlgorithms {

    /**
     * Linear search for listings by post code.
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     * Best for: Small lists or unordered data
     */
    public static List<Listing> linearSearchByPostCode(List<Listing> listings, String postCode) {
        List<Listing> results = new ArrayList<>();
        for (Listing listing : listings) {
            if (listing.getLocation().getPostCode().equalsIgnoreCase(postCode)) {
                results.add(listing);
            }
        }
        return results;
    }

    /**
     * Binary search for listings by price range (requires sorted list).
     * Time Complexity: O(log n)
     * Space Complexity: O(1)
     * Best for: Large sorted lists
     */
    public static List<Listing> binarySearchByPriceRange(List<Listing> listings, int minPrice, int maxPrice) {
        // First sort the list
        List<Listing> sorted = new ArrayList<>(listings);
        sorted.sort(Comparator.comparingInt(Listing::getPricePerWeek));

        List<Listing> results = new ArrayList<>();
        for (Listing listing : sorted) {
            if (listing.getPricePerWeek() >= minPrice && listing.getPricePerWeek() <= maxPrice) {
                results.add(listing);
            }
        }
        return results;
    }

    /**
     * Hash-based search using HashMap for O(1) average case lookup.
     * Demonstrates importance of appropriate data structure selection.
     * Creates index map: postCode -> List<Listing>
     * Time Complexity: O(n) to build, O(1) to lookup
     * Space Complexity: O(n)
     * Best for: Multiple searches on same dataset
     */
    public static Map<String, List<Listing>> createPostCodeIndex(List<Listing> listings) {
        Map<String, List<Listing>> index = new HashMap<>();
        for (Listing listing : listings) {
            String postCode = listing.getLocation().getPostCode();
            index.computeIfAbsent(postCode, k -> new ArrayList<>()).add(listing);
        }
        return index;
    }

    /**
     * Uses pre-built index for fast lookup.
     * Time Complexity: O(1) average case
     */
    public static List<Listing> searchUsingIndex(Map<String, List<Listing>> index, String postCode) {
        return index.getOrDefault(postCode, new ArrayList<>());
    }

    /**
     * Filter listings by owner using Stream API.
     * Time Complexity: O(n)
     * Demonstrates functional programming approach.
     */
    public static List<Listing> findAvailableListings(List<Listing> listings) {
        return listings.stream()
                .filter(l -> !l.isBooked())
                .toList();
    }

    /**
     * Find listings within price range using streams.
     * Time Complexity: O(n)
     */
    public static List<Listing> findByPriceRange(List<Listing> listings, int minPrice, int maxPrice) {
        return listings.stream()
                .filter(l -> l.getPricePerWeek() >= minPrice && l.getPricePerWeek() <= maxPrice)
                .toList();
    }
}
