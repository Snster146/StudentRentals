package persistence;

import model.*;
import java.io.*;
import java.time.LocalDate;
import java.util.*;

/**
 * CSV-based repository implementation for Listing entities.
 * Demonstrates use of composite objects and complex parsing.
 */
public class ListingRepository implements Repository<Listing, Integer> {
    private static final String FILENAME = "Listings.csv";
    private static ListingRepository instance;
    private final HomeOwnerRepository homeOwnerRepo;

    private ListingRepository() {
        this.homeOwnerRepo = HomeOwnerRepository.getInstance();
        ensureFileExists();
    }

    public static ListingRepository getInstance() {
        if (instance == null) {
            instance = new ListingRepository();
        }
        return instance;
    }

    private void ensureFileExists() {
        File file = new File(FILENAME);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                System.err.println("Failed to create file: " + FILENAME);
            }
        }
    }

    @Override
    public void save(Listing listing) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILENAME, true))) {
            writer.println(listing.toCSVFormat());
            writer.flush();
        } catch (IOException e) {
            throw new RuntimeException("Failed to save listing", e);
        }
    }

    @Override
    public Optional<Listing> findById(Integer id) {
        return findAll().stream()
                .filter(l -> l.getId() == id)
                .findFirst();
    }

    @Override
    public List<Listing> findAll() {
        List<Listing> listings = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILENAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    listings.add(parseListing(line));
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + FILENAME);
        }
        return listings;
    }

    @Override
    public void delete(Integer id) {
        List<String> lines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILENAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (!parts[0].equals(String.valueOf(id))) {
                    lines.add(line);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to delete listing", e);
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(FILENAME))) {
            for (String line : lines) {
                writer.println(line);
            }
            writer.flush();
        } catch (IOException e) {
            throw new RuntimeException("Failed to write file", e);
        }
    }

    @Override
    public void update(Listing listing) {
        delete(listing.getId());
        save(listing);
    }

    @Override
    public Integer getNextId() {
        return findAll().stream()
                .mapToInt(Listing::getId)
                .max()
                .orElse(0) + 1;
    }

    /**
     * Find listings by home owner - O(n) operation.
     */
    public List<Listing> findByOwner(HomeOwner owner) {
        return findAll().stream()
                .filter(l -> l.getOwner().getId() == owner.getId())
                .toList();
    }

    /**
     * Find available listings sorted by price - O(n log n) using Collections.sort.
     */
    public List<Listing> findAvailableListingsSortedByPrice() {
        List<Listing> available = findAll().stream()
                .filter(l -> !l.isBooked())
                .toList();
        List<Listing> sorted = new ArrayList<>(available);
        sorted.sort(Comparator.comparingInt(Listing::getPricePerWeek));
        return sorted;
    }

    /**
     * Find listings by post code - O(n) operation.
     */
    public List<Listing> findByPostCode(String postCode) {
        return findAll().stream()
                .filter(l -> l.getLocation().getPostCode().equalsIgnoreCase(postCode))
                .toList();
    }

    private Listing parseListing(String line) {
        String[] parts = line.split(",");
        int id = Integer.parseInt(parts[0]);
        String address = parts[1];
        String postCode = parts[2];
        int price = Integer.parseInt(parts[3]);
        String[] dates = parts[4].split(" ");
        LocalDate startDate = LocalDate.parse(dates[0]);
        LocalDate endDate = LocalDate.parse(dates[1]);
        List<String> amenities = parts[5].isEmpty() ? new ArrayList<>() : 
            Arrays.asList(parts[5].split("\\|"));
        String ownerName = parts[6] + " " + parts[7];
        String ownerUsername = parts[8];
        String ownerPassword = parts[9];

        Optional<HomeOwner> owner = homeOwnerRepo.findByUserName(ownerUsername);
        if (owner.isEmpty()) {
            throw new RuntimeException("Home owner not found: " + ownerUsername);
        }

        return new Listing(id, new Location(address, postCode), price, 
                          startDate, endDate, amenities, owner.get());
    }
}
