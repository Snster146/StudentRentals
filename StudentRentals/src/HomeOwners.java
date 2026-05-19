import java.lang.reflect.AccessFlag.Location;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.concurrent.Flow.Subscriber;

public class HomeOwners extends Profile {
    Scanner scanner = new Scanner(System.in);

    public Listing CreateListing() {

        ArrayList<String> amenities = new ArrayList<>();
        String address;
        String postCode;
        int pricePerWeek;
        String amenity;
        LocalDate[] availableDates = new LocalDate[2];
        String startDateInput;
        String endDateInput;

        while (true) {
            System.out.println("Enter Listing Address ");
            address = scanner.nextLine();
            System.out.println("Enter Listing post code");
            postCode = scanner.nextLine().trim();

            System.out.println("Enter start date of listing (YYYY-MM-DD) ");
            startDateInput = scanner.nextLine().trim();

            System.out.println("Enter end date of listing (YYYY-MM-DD) ");
            endDateInput = scanner.nextLine().trim();
            startDateInput.replaceAll("", "-");
            System.out.println(
                    startDateInput);
            try {

                LocalDate startDate = LocalDate.parse(startDateInput, DateTimeFormatter.ISO_LOCAL_DATE);
                LocalDate endDate = LocalDate.parse(endDateInput, DateTimeFormatter.ISO_LOCAL_DATE);

                availableDates[0] = startDate;
                availableDates[1] = endDate;
            } catch (Exception e) {
                System.out.println("Date must follow format (YYYY-MM-DD) and must be a valid date");
                continue;
            }

            System.out.println("enter Price per week ");
            try {
                pricePerWeek = scanner.nextInt();
            } catch (Exception e) {
                System.out.println("Must enter price !");
                continue;
            }

            while (true) {
                System.out.println("Do you wish to enter an amenity (Y/N)");
                String enterAmenitiy = scanner.nextLine();
                if (enterAmenitiy.toUpperCase().equals("Y")) {
                    System.out.println("Enter amenity");
                    amenity = scanner.nextLine().trim();
                    amenities.add(amenity);
                } else if (enterAmenitiy.toUpperCase().equals("N")) {
                    break;
                } else {
                    continue;
                }
            }
            if (ValidateListing(address, postCode, pricePerWeek, amenities, availableDates)) {
                System.out.println("Listing created successfully");

                Listing listing = new Listing(address, postCode, pricePerWeek, availableDates, amenities, this);
                return listing;
            } else {
                CreateListing();
            }
        }
    }

    private boolean ValidateListing(String address, String postCode,
            int pricePerWeek, ArrayList<String> amenities,
            LocalDate[] availableDates) {
        boolean valid = true;
        boolean postCodeValid = true;
        while (valid) {
            // validate length of address and postcode
            if (address.length() > 100 || postCode.length() > 8) {
                valid = false;
            }
            // create substrings for starting and ending sections of postcode
            String areaCode = postCode.substring(0, 2);
            String unitCode = postCode.substring(postCode.length() - 2, postCode.length());
            // substring for district and sector code which must contain only digits
            String distAndSectorCode = postCode.substring(2, postCode.length() - 2);

            // ensure that area and unit sections of postcode dont contain digits
            for (char c : areaCode.toCharArray()) {
                if (Character.isDigit(c)) {
                    valid = false;
                }
            }
            for (char c : unitCode.toCharArray()) {
                if (Character.isDigit(c)) {
                    postCodeValid = false;
                }
            }
            for (char c : distAndSectorCode.toCharArray()) {
                if (Character.isAlphabetic(c)) {
                    postCodeValid = false;
                }
            }
            if (postCodeValid == false) {
                System.out.println("Post code must follow format 'YO23 1EX'");
                valid = false;
            }
            for (String amenity : amenities) {
                if (amenity.equals("") || amenity.length() > 100) {
                    amenities.remove(amenity);
                }
            }
            if (availableDates[0].compareTo(availableDates[1]) > 0) {
                System.out.println("Start date must be before end date");
                valid = false;
            }
            break;

        }
        return valid;
    }

    public void HomePage() {
        String answer;
        while (true) {
            System.out.println("Would you like to create a listing (Y/N)");
            answer = scanner.nextLine();
            if (answer.toUpperCase().equals("Y")) {
                CreateListing();
            } else if (!(answer.toUpperCase().equals("N"))) {
                System.out.println("Must enter either Y or N");
                continue;
            }
            System.out.println("Would you like to view your listings");
            answer = scanner.nextLine();
            if (answer.toUpperCase().equals("Y")) {
                Listing.displayHomeOwnerListings(this);
            } else if (!(answer.toUpperCase().endsWith("N"))) {
                System.out.println("Must enter either Y or N");
                continue;
            }
            System.out.println("Do you wish to edit your listings (Y/N)");
            answer = scanner.nextLine();
            if (answer.toUpperCase().equals("Y")) {
                ArrayList<Integer> availableIds = Listing.displayHomeOwnerListings(this);
                int chosenID;
                int chosenField;

                while (true) {
                    System.out.println("Enter Id of listing that you wish to edit");
                    try {
                        chosenID = scanner.nextInt();
                        if (!(availableIds.contains(chosenID))) {
                            System.out.println("Must enter a valid Id that exists");
                            continue;
                        }

                    } catch (InputMismatchException e) {
                        System.out.println("Must enter a valid id");
                        continue;
                    }
                    System.out.println("Enter number corresponding to the field you wish to alter");
                    System.out.println("address : 1, post code :2 , price per week :3");
                    try {
                        chosenField = scanner.nextInt();
                        if (chosenField != 0 && chosenField != 1 && chosenField != 2 && chosenField != 3) {
                            System.out.println("Must enter a number that corresponds to the field you wish to alter");
                            continue;
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Must enter a correct number corresponding to the field you wish to alter");
                        continue;
                    }
                    break;

                }

                System.out.println("Enter new value for chosen field");
                String newValue = "";
                while (newValue == "") {
                    newValue = scanner.nextLine();
                }

                Listing listing = new Listing();
                listing.alterListingAttribute(String.valueOf(chosenID), chosenField, newValue);
                listing.displayHomeOwnerListings(this);
            }

            System.out.println("Do you wish to view your listing requests (Y/N)");
            answer = scanner.nextLine();
            String homeOwnerDetails = this.getUserName() + " " + this.getPassword() + " " + this.getFirstName()
                    + " " + this.getLastName();
            if (answer.toUpperCase().equals("Y")) {
                Booking.displayListingRequests(homeOwnerDetails);
            }
            System.out.println("Do you wish to view the listings that you have rejected");
            answer = scanner.nextLine();
            if (answer.toUpperCase().equals("Y")) {
                Booking.displayListingRejections(homeOwnerDetails);
            }

            System.out.println("Do you wish to view your accepted listings");
            answer = scanner.nextLine();
            if (answer.toUpperCase().equals("Y")) {
                Booking.displayListingAccepted(homeOwnerDetails);
            }
            System.out.println("Do you wish to review your bookings");
            answer = scanner.nextLine();
            if (answer.toUpperCase().equals("Y")) {
                Booking.displayListingRequests(homeOwnerDetails);
                Booking.reviewListing(homeOwnerDetails);
            }

            System.out.println("Would you like to log out (Y/N)");
            answer = scanner.nextLine();
            if (answer.toUpperCase().equals("Y")) {

                System.out.println("Goodbye");
                UserLogin.menu();
            }

        }

    }

    public static void main(String[] args) {
        HomeOwners owner = new HomeOwners();

        HomeOwners owner2 = new HomeOwners();

        owner.createAccount();

        owner2.createAccount();

    }
}
