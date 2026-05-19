import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class BookingManager {
    private int chosenListing;
    ArrayList<String[]> allListings = Listing.displayListings();

    public BookingManager() {
    }

    public BookingManager(int chosenListing) {
        this.chosenListing = chosenListing;
    }

    public String getListing() {

        for (String[] singleListing : allListings) {
            int id = Integer.parseInt(singleListing[0]);
            // compares id field of each listing within array of every listing to the
            // instance variable chosenListing which represents the id asscoiated with the
            // listing that a student choose to book
            if (id == chosenListing) {
                // formats the csv to be displayed to the user by converting it to a reabale
                // strign
                String returnedListing = singleListing[0] + " " + singleListing[1] + " " + singleListing[2] + " "
                        + singleListing[3] + singleListing[3] + " " + singleListing[4];
                return returnedListing;
            }

        }
        return "";
    }

    public String getHomeOwnerDetails() {
        // loops through every listing
        for (String[] singleListing : allListings) {
            // retreivs data in home owener field of listings
            String[] usernamePassword = singleListing[7].split(" ");
            // retreivs username from home owner field
            String username = usernamePassword[0];
            // retreivs password from home owner field
            String password = usernamePassword[1];

            ArrayList<String[]> allHomeOwners = ProfileEditor.readCsvFile("homeOwnersProfiles.csv");

            for (String[] user : allHomeOwners) {
                if (user[1].equals(username) && user[2].equals(password)) {
                    String homeOwnerDetails = user[1] + " " + user[2] + " " + user[3] + " " + user[4];
                    return homeOwnerDetails;

                }
            }

        }
        return "";
    }

    public String[] getBookingFromId(String bookingId) {
        ArrayList<String[]> allBookings = ProfileEditor.getInstance().readCsvFile("Bookings.csv");
        // simple linear search to retreive booking from the paramter variable bookingId
        for (String[] booking : allBookings) {
            if (booking[0].equals(bookingId)) {
                return booking;
            }
        }

        return new String[] { "" };
    }

    public void getBookingsFromStudent(String studentDetails) {
        ArrayList<String[]> allBookings = ProfileEditor.getInstance().readCsvFile("Bookings.csv");

        ArrayList<String[]> studentsBookings = new ArrayList<>();
        // simple linear seatch to get bookings that belong to a certain student by
        // comparing the student field of each booking with the studentdetails passed in
        // the parameter
        for (String[] booking : allBookings) {
            if (booking[2].equals(studentDetails)) {
                studentsBookings.add(booking);
            }
        }
        formatBooking(studentsBookings);

    }

    // method that displays booking in a readable output
    public void formatBooking(ArrayList<String[]> bookings) {
        if (bookings.isEmpty()) {
            System.out.println("No entries");
        }
        for (String[] booking : bookings) {

            System.out.println("Listing : " + booking[0] + " is " + booking[4]);
            System.out.println("Listing :" + booking[0] + " details -");
            String[] homeOwner = booking[3].split(" ");
            System.out.println("Home owner : " + homeOwner[2] + " " + homeOwner[3]);
            String[] listingDetails = booking[1].split(" ");
            System.out.println("Start - end date : " + listingDetails[listingDetails.length - 1] + " "
                    + listingDetails[listingDetails.length - 2]);
            System.out.println("post code : " + listingDetails[listingDetails.length - 4]
                    + " " + listingDetails[listingDetails.length - 5]);

            System.out.println("address " + listingDetails[1] + " " + listingDetails[listingDetails.length - 7] + " "
                    + listingDetails[listingDetails.length - 6]);

            System.out.println("");

        }
    }

    public void alterBooking(String bookingID, String newStatus) {
        ArrayList<String[]> allBookings = ProfileEditor.getInstance().readCsvFile("Bookings.csv");
        ArrayList<String> updatedLines = new ArrayList<>();

        for (String[] booking : allBookings) {
            // if found booking entry that the user selected based on it id field
            if (booking[0].equals(bookingID)) {
                // updates the appropriate field with its new status which is accepted ,
                // rejected
                booking[4] = newStatus;
                if (newStatus.equals("accepted")) {
                    // setListing as Booked if its accepted so students can no longer request tp
                    // book the listing
                    setListingAsBooked(booking);
                }
            }
            updatedLines.add(String.join(",", booking));

        }
        try (PrintWriter pw = new PrintWriter(new FileWriter("Bookings.csv"))) {
            for (String line : updatedLines) {
                pw.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public void setListingAsBooked(String[] booking) {
        String[] studentDetails = booking[2].split(" ");
        String[] addressDetails = booking[1].split(" ");
        String[] homeOwnerDetails = booking[3].split(" ");

        String studentUserNamePass = studentDetails[0] + " " + studentDetails[1];
        String address = addressDetails[1] + " " + addressDetails[addressDetails.length - 7] + " "
                + addressDetails[addressDetails.length - 6];
        String postCode = addressDetails[addressDetails.length - 5] + " " + addressDetails[addressDetails.length - 4];
        String homeOwnerUserNamePass = homeOwnerDetails[0] + " " + homeOwnerDetails[1];
        String homeOwnerFullName = homeOwnerDetails[2] + " " + homeOwnerDetails[3];

        addStudentToListing(address, postCode, homeOwnerUserNamePass, homeOwnerFullName, studentUserNamePass);
    }

    public void addStudentToListing(String address, String postCode, String homeOwnerUserNamePass,
            String homeOwnerFullName, String studentUserNamePass) {
        Listing listingHelper = new Listing();
        ArrayList<String[]> allListings = listingHelper.displayListings();
        ArrayList<String> updatedLines = new ArrayList<>();

        for (String[] listing : allListings) {

            // should be address
            if (listing[1].equals(address) && listing[2].equals(postCode)
                    && listing[7].equals(homeOwnerUserNamePass)
                    && listing[6].equals(homeOwnerFullName)) {
                listing[8] = studentUserNamePass;
            }
            updatedLines.add(String.join(",", listing));
        }
        try (PrintWriter pw = new PrintWriter(new FileWriter("Listings.csv"))) {
            for (String line : updatedLines) {
                pw.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public static void main(String[] args) {
        BookingManager bookingManager = new BookingManager();
        String[] x = bookingManager.getBookingFromId("1");
        for (String i : x) {
            System.out.println(i);
        }
    }
}
