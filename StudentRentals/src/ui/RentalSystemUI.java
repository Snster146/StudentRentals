package ui;

import service.*;
import model.*;
import persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/**
 * Main entry point for the Student Rentals System.
 * Implements console-based user interface.
 * 
 * Demonstrates proper layering:
 * UI -> Service Facade -> Services -> Repositories -> Models
 */
public class RentalSystemUI {
    private final RentalSystemFacade system;
    private final Scanner scanner;
    private User currentUser;

    public RentalSystemUI() {
        this.system = new RentalSystemFacade();
        this.scanner = new Scanner(System.in);
        this.currentUser = null;
    }

    public static void main(String[] args) {
        RentalSystemUI ui = new RentalSystemUI();
        ui.run();
    }

    private void run() {
        System.out.println("=== Student Rentals System ===");
        
        while (true) {
            if (currentUser == null) {
                showLoginMenu();
            } else if (currentUser instanceof Student) {
                showStudentMenu((Student) currentUser);
            } else if (currentUser instanceof HomeOwner) {
                showHomeOwnerMenu((HomeOwner) currentUser);
            }
        }
    }

    private void showLoginMenu() {
        System.out.println("\n=== Main Menu ===");
        System.out.println("1. Register as Student");
        System.out.println("2. Register as Home Owner");
        System.out.println("3. Login as Student");
        System.out.println("4. Login as Home Owner");
        System.out.println("5. Exit");
        System.out.print("Enter choice: ");

        String choice = scanner.nextLine();

        switch (choice) {
            case "1" -> registerStudent();
            case "2" -> registerHomeOwner();
            case "3" -> loginStudent();
            case "4" -> loginHomeOwner();
            case "5" -> {
                System.out.println("Goodbye!");
                System.exit(0);
            }
            default -> System.out.println("Invalid choice!");
        }
    }

    private void registerStudent() {
        System.out.println("\n=== Register Student ===");
        try {
            System.out.print("First Name: ");
            String firstName = scanner.nextLine();
            System.out.print("Last Name: ");
            String lastName = scanner.nextLine();
            System.out.print("Username: ");
            String userName = scanner.nextLine();
            System.out.print("Password (min 8 chars, 2 uppercase, 2 lowercase, 2 digits, 2 special): ");
            String password = scanner.nextLine();
            System.out.print("Age: ");
            int age = Integer.parseInt(scanner.nextLine());

            Student student = system.registerStudent(firstName, lastName, userName, password, age);
            System.out.println("Registration successful! Your ID: " + student.getId());
            currentUser = student;
        } catch (Exception e) {
            System.out.println("Registration failed: " + e.getMessage());
        }
    }

    private void registerHomeOwner() {
        System.out.println("\n=== Register Home Owner ===");
        try {
            System.out.print("First Name: ");
            String firstName = scanner.nextLine();
            System.out.print("Last Name: ");
            String lastName = scanner.nextLine();
            System.out.print("Username: ");
            String userName = scanner.nextLine();
            System.out.print("Password (min 8 chars, 2 uppercase, 2 lowercase, 2 digits, 2 special): ");
            String password = scanner.nextLine();
            System.out.print("Age: ");
            int age = Integer.parseInt(scanner.nextLine());

            HomeOwner owner = system.registerHomeOwner(firstName, lastName, userName, password, age);
            System.out.println("Registration successful! Your ID: " + owner.getId());
            currentUser = owner;
        } catch (Exception e) {
            System.out.println("Registration failed: " + e.getMessage());
        }
    }

    private void loginStudent() {
        System.out.println("\n=== Login as Student ===");
        System.out.print("Username: ");
        String userName = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        Optional<Student> student = StudentRepository.getInstance()
                .findByUserName(userName);
        
        if (student.isPresent() && student.get().getPassword().equals(password)) {
            currentUser = student.get();
            System.out.println("Login successful!");
        } else {
            System.out.println("Invalid credentials!");
        }
    }

    private void loginHomeOwner() {
        System.out.println("\n=== Login as Home Owner ===");
        System.out.print("Username: ");
        String userName = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        Optional<HomeOwner> owner = HomeOwnerRepository.getInstance()
                .findByUserName(userName);
        
        if (owner.isPresent() && owner.get().getPassword().equals(password)) {
            currentUser = owner.get();
            System.out.println("Login successful!");
        } else {
            System.out.println("Invalid credentials!");
        }
    }

    private void showStudentMenu(Student student) {
        System.out.println("\n=== Student Menu ===");
        System.out.println("1. View Available Listings");
        System.out.println("2. Search by Post Code");
        System.out.println("3. View Sorted Listings (by Price)");
        System.out.println("4. Book a Listing");
        System.out.println("5. View My Bookings");
        System.out.println("6. Logout");
        System.out.print("Enter choice: ");

        String choice = scanner.nextLine();

        switch (choice) {
            case "1" -> viewAllListings();
            case "2" -> searchByPostCode();
            case "3" -> viewSortedListings();
            case "4" -> bookListing(student);
            case "5" -> viewMyBookings(student);
            case "6" -> {
                currentUser = null;
                System.out.println("Logged out!");
            }
            default -> System.out.println("Invalid choice!");
        }
    }

    private void showHomeOwnerMenu(HomeOwner owner) {
        System.out.println("\n=== Home Owner Menu ===");
        System.out.println("1. Create Listing");
        System.out.println("2. View My Listings");
        System.out.println("3. View Pending Bookings");
        System.out.println("4. Logout");
        System.out.print("Enter choice: ");

        String choice = scanner.nextLine();

        switch (choice) {
            case "1" -> createListing(owner);
            case "2" -> viewMyListings(owner);
            case "3" -> viewPendingBookings(owner);
            case "4" -> {
                currentUser = null;
                System.out.println("Logged out!");
            }
            default -> System.out.println("Invalid choice!");
        }
    }

    private void viewAllListings() {
        List<Listing> listings = system.getAllListings();
        if (listings.isEmpty()) {
            System.out.println("No listings available.");
        } else {
            for (Listing listing : listings) {
                System.out.println(listing);
            }
        }
    }

    private void searchByPostCode() {
        System.out.print("Enter post code: ");
        String postCode = scanner.nextLine();
        List<Listing> results = system.searchListingsByPostCode(postCode);
        if (results.isEmpty()) {
            System.out.println("No listings found for post code: " + postCode);
        } else {
            for (Listing listing : results) {
                System.out.println(listing);
            }
        }
    }

    private void viewSortedListings() {
        List<Listing> sorted = system.getAvailableListingsSortedByPrice();
        System.out.println("\n=== Available Listings (sorted by price) ===");
        for (Listing listing : sorted) {
            System.out.println(listing);
        }
    }

    private void bookListing(Student student) {
        System.out.println("Booking feature - to be implemented");
    }

    private void viewMyBookings(Student student) {
        System.out.println("View bookings feature - to be implemented");
    }

    private void createListing(HomeOwner owner) {
        System.out.println("\n=== Create Listing ===");
        try {
            System.out.print("Address: ");
            String address = scanner.nextLine();
            System.out.print("Post Code (e.g., YO23 1EX): ");
            String postCode = scanner.nextLine();
            System.out.print("Price per week: £");
            int price = Integer.parseInt(scanner.nextLine());
            System.out.print("Start date (YYYY-MM-DD): ");
            LocalDate startDate = LocalDate.parse(scanner.nextLine());
            System.out.print("End date (YYYY-MM-DD): ");
            LocalDate endDate = LocalDate.parse(scanner.nextLine());

            List<String> amenities = new ArrayList<>();
            String addMore = "y";
            while (addMore.equalsIgnoreCase("y")) {
                System.out.print("Add amenity (or press Enter to skip): ");
                String amenity = scanner.nextLine();
                if (!amenity.isEmpty()) {
                    amenities.add(amenity);
                    System.out.print("Add another? (y/n): ");
                    addMore = scanner.nextLine();
                } else {
                    break;
                }
            }

            Listing listing = system.createListing(owner, address, postCode, price, startDate, endDate, amenities);
            System.out.println("Listing created successfully! ID: " + listing.getId());
        } catch (Exception e) {
            System.out.println("Failed to create listing: " + e.getMessage());
        }
    }

    private void viewMyListings(HomeOwner owner) {
        System.out.println("View my listings feature - to be implemented");
    }

    private void viewPendingBookings(HomeOwner owner) {
        System.out.println("View pending bookings feature - to be implemented");
    }
}
