import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Booking {

    private String bookingID;

    private String listingDetails;

    private String studentDetails;

    private String homeOwnerDetails;

    public String status;
    private String filename = "StudentRentals_main/Bookings.csv";
    private ProfileEditor helper = ProfileEditor.getInstance();

    // constructor
    public Booking(String listingDetails, String studentDetails, String homeOwnerDetails) {
        this.bookingID = getId();
        this.listingDetails = listingDetails;
        this.studentDetails = studentDetails;
        this.homeOwnerDetails = homeOwnerDetails;
        this.status = "pending";
        bookingToCsv();
    }

    private String getId() {
        // uses helper class ProfileEditor to get id of all bookings
        return String.valueOf(ProfileEditor.getID(filename));
    }

    // method used to convert booking object into a line in the csv file
    // Booknings.csv
    private void bookingToCsv() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename, true))) {
            // writes details of booking object into the csv file
            pw.println(this.bookingID + "," + this.listingDetails + "," + this.studentDetails + ","
                    + this.homeOwnerDetails + "," + this.status);
            pw.flush();
            System.out.println("added booking");
        } catch (IOException e) {
            System.out.println("Error writing to file");
            e.printStackTrace();
        }
        // displays all bookings
        readBookings();
    }

    private void readBookings() {

        ArrayList<String[]> allBookings = helper.readCsvFile(filename);
        for (String[] booking : allBookings) {
            for (int i = 0; i < booking.length; i++) {
                System.out.println(booking[i]);
            }
        }
    }

    public static void displayListingConditions(String homeOwner, String condtion) {
        // helper class
        BookingManager bookingManager = new BookingManager();
        // retreivs all bookigns with method from PorfileEditor class
        ArrayList<String[]> allBookings = ProfileEditor.getInstance().readCsvFile("Bookings.csv");
        ArrayList<String[]> bookingRequests = new ArrayList<>();
        for (String[] booking : allBookings) {
            // adds booking to the array storing bookings that have a certain status
            // (pendign , accepted , rejected)
            if (booking[3].equals(homeOwner) && booking[4].equals(condtion)) {
                bookingRequests.add(booking);
            }
        }

        bookingManager.formatBooking(bookingRequests);

    }

    public static void displayListingRequests(String homeOwner) {
        displayListingConditions(homeOwner, "pending");
    }

    public static void displayListingRejections(String homeOwner) {
        displayListingConditions(homeOwner, "rejected");
    }

    public static void displayListingAccepted(String homeOwner) {
        displayListingConditions(homeOwner, "accepted");
    }

    private static ArrayList<Integer> getValidIds(String homeOwner) {
        ArrayList<String[]> allBookings = ProfileEditor.getInstance().readCsvFile("Bookings.csv");
        ArrayList<Integer> validIds = new ArrayList<>();
        for (String[] booking : allBookings) {
            if (booking[3].equals(homeOwner) && booking[4].equals("pending")) {
                validIds.add(Integer.parseInt(booking[0]));
            }

        }
        return validIds;
    }

    public static void reviewListing(String homeOwner) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> validIds = getValidIds(homeOwner);
        if (validIds.isEmpty()) {
            return;
        }
        int chosenID;
        String answer;
        while (true) {
            System.out.println("Enter Id of Booking you wish to review");
            try {
                chosenID = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Must enter a valid id");
                continue;
            }

            if (!(validIds.contains(chosenID))) {
                System.out.println("Must enter a valid id");
                continue;
            } else {
                break;
            }
        }
        while (true) {
            BookingManager bookingManager = new BookingManager();
            System.out.println("Do you wish to accept this booking (Y/N) ");
            String accepted = scanner.nextLine();
            if (accepted.toUpperCase().equals("Y")) {
                bookingManager.alterBooking(String.valueOf(chosenID), "accepted");
            }

            System.out.println("Do you wish to reject this booking (Y/N)");
            String rejected = scanner.nextLine();
            if (rejected.toUpperCase().equals("Y")) {
                bookingManager.alterBooking(String.valueOf(chosenID), "rejected");
            }

            System.out.println("Do you wish to exit (Y/N)");
            String exit = scanner.nextLine();
            if (exit.toUpperCase().equals("Y")) {
                return;
            }
        }

    }

}
