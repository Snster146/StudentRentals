package persistence;

import model.*;
import java.io.*;
import java.time.LocalDateTime;
import java.util.*;

/**
 * CSV-based repository implementation for Booking entities.
 * Demonstrates complex object relationship handling.
 */
public class BookingRepository implements Repository<Booking, Integer> {
    private static final String FILENAME = "Bookings.csv";
    private static BookingRepository instance;
    private final ListingRepository listingRepo;
    private final StudentRepository studentRepo;

    private BookingRepository() {
        this.listingRepo = ListingRepository.getInstance();
        this.studentRepo = StudentRepository.getInstance();
        ensureFileExists();
    }

    public static BookingRepository getInstance() {
        if (instance == null) {
            instance = new BookingRepository();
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
    public void save(Booking booking) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILENAME, true))) {
            writer.println(booking.toCSVFormat());
            writer.flush();
        } catch (IOException e) {
            throw new RuntimeException("Failed to save booking", e);
        }
    }

    @Override
    public Optional<Booking> findById(Integer id) {
        return findAll().stream()
                .filter(b -> b.getId() == id)
                .findFirst();
    }

    @Override
    public List<Booking> findAll() {
        List<Booking> bookings = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILENAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    bookings.add(parseBooking(line));
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + FILENAME);
        }
        return bookings;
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
            throw new RuntimeException("Failed to delete booking", e);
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
    public void update(Booking booking) {
        delete(booking.getId());
        save(booking);
    }

    @Override
    public Integer getNextId() {
        return findAll().stream()
                .mapToInt(Booking::getId)
                .max()
                .orElse(0) + 1;
    }

    /**
     * Find bookings by student - O(n) operation.
     */
    public List<Booking> findByStudent(Student student) {
        return findAll().stream()
                .filter(b -> b.getStudent().getId() == student.getId())
                .toList();
    }

    /**
     * Find pending bookings for home owner - O(n) operation.
     */
    public List<Booking> findPendingByHomeOwner(HomeOwner owner) {
        return findAll().stream()
                .filter(b -> b.getListing().getOwner().getId() == owner.getId())
                .filter(b -> b.getStatus() == BookingStatus.PENDING)
                .toList();
    }

    /**
     * Find bookings by status - O(n) operation.
     */
    public List<Booking> findByStatus(BookingStatus status) {
        return findAll().stream()
                .filter(b -> b.getStatus() == status)
                .toList();
    }

    private Booking parseBooking(String line) {
        // This is a simplified parser - actual implementation depends on CSV format
        String[] parts = line.split(",");
        int id = Integer.parseInt(parts[0]);
        // Additional parsing logic needed here based on CSV structure
        return null;
    }
}
