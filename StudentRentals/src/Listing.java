import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Array;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;

public class Listing extends HomeOwners {
    private String address;
    private String postCode;
    private int pricePerWeek;
    private LocalDate[] availableDates;
    private List<String> amenities;
    private HomeOwners owner;
    private Students student;

    static String filename = "Listings.csv";

    public Listing() {
    }

    public Listing(String address, String postCode, int pricePerWeek, LocalDate[] availableDates,
            List<String> amenities, HomeOwners homeOwner) {
        this.address = address;
        this.postCode = postCode;
        this.pricePerWeek = pricePerWeek;
        this.availableDates = availableDates;
        this.amenities = amenities;
        this.owner = homeOwner;
        this.student = null;

        addListing(this);
    }

    private void addListing(Listing listing) {
        int id = ProfileEditor.getInstance().getID(filename);
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename, true))) {
            pw.println(id + "," + listing.getAddress() + "," + listing.getPostCode() + "," +
                    listing.getPricePerWeek() + "," + listing.getAvailableDates()[0] + " "
                    + listing.getAvailableDates()[1] +
                    "," + listing.getAmenities().stream().collect(Collectors.joining("|")) + ","
                    + listing.getOwner().getFirstName() + " "
                    + listing.getOwner().getLastName() + "," + listing.getOwner().getUserName() + " "
                    + listing.getOwner().getPassword() + "," + listing.getStudent() + ",");
            pw.flush();
            System.out.println("Added User");
        } catch (IOException e) {
            System.out.println("Error writing to file");
            e.printStackTrace();
        }
    }

    public static ArrayList<String[]> displayListings() {
        ArrayList<String[]> allListings = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] singleListing = line.split(",");

                allListings.add(singleListing);
            }
        } catch (IOException e) {
            e.printStackTrace();

        }
        return allListings;
    }

    public static void showListings() {

        ArrayList<String[]> allListings = displayListings();
        showListings(allListings);

    }

    public static void showListings(ArrayList<String[]> allListings) {
        for (String[] listing : allListings) {
            // used to display all available listings

            showListingsHelper(listing);
        }
    }

    public static void showListingsHelper(String[] listing) {
        System.out.println("Listing " + listing[0]);
        System.out.println("Address : " + listing[1] + ", Post Code : " + listing[2]);
        System.out.println("Price per week : " + listing[3]);
        System.out.println("Start Date--End Date");
        System.out.println(listing[4]);
        System.out.println("Amenities :" + listing[5]);
        System.out.println("Owners name : " + listing[6]);
        System.out.println("");
    }

    public static ArrayList<Integer> displayHomeOwnerListings(Profile profile) {
        ArrayList<String[]> allListings = new ArrayList<>();
        ArrayList<Integer> allIds = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] singleListing = line.split(",");
                // only add if
                if (singleListing[7].equals(profile.getUserName() + " " + profile.getPassword())) {
                    allListings.add(singleListing);
                    allIds.add(Integer.parseInt(singleListing[0]));
                }

            }
        } catch (IOException e) {
            e.printStackTrace();

        }
        if (allListings.size() > 0) {
            System.out.println("Your listings");
            showListings(allListings);
        }
        return allIds;
    }

    public static ArrayList<Integer> getAllIds() {
        ArrayList<String[]> allListings = displayListings();
        ArrayList<Integer> allIds = new ArrayList<>();
        for (String[] listing : allListings) {
            int id = Integer.parseInt(listing[0]);
            allIds.add(id);
        }
        return allIds;
    }

    protected void alterListingAttribute(String id, int fieldToEdit, String newValue) {
        ArrayList<String[]> allListings = displayListings();
        ArrayList<String> updatedLines = new ArrayList<>();
        for (String[] listing : allListings) {
            if (listing[0].equals(id)) {
                System.out.println("Here");
                listing[fieldToEdit] = newValue;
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

    public static ArrayList<String[]> searchByPostCode(String postCode) {
        ArrayList<String[]> allListings = displayListings();
        ArrayList<String[]> matchingListings = new ArrayList<>();
        for (String[] listing : allListings) {
            if (listing[2].equals(postCode)) {
                matchingListings.add(listing);
            }
        }
        return matchingListings;
    }

    public static void showListingsByPostCode(String postCode) {
        ArrayList<String[]> matchingListings = searchByPostCode(postCode);
        if (matchingListings.isEmpty()) {
            System.out.println("No listings found matching post code : " + postCode);
            return;
        }
        System.out.println("Listings found for post code : " + postCode);
        showListings(matchingListings);

    }

    public String getAddress() {
        return this.address;
    }

    public String getPostCode() {
        return this.postCode;
    }

    public int getPricePerWeek() {
        return this.pricePerWeek;
    }

    public LocalDate[] getAvailableDates() {
        return this.availableDates;
    }

    public List<String> getAmenities() {
        return this.amenities;
    }

    public HomeOwners getOwner() {
        return this.owner;
    }

    public Students getStudent() {
        return this.student;
    }

}
