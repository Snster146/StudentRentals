import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Students extends Profile {

    Scanner scanner = new Scanner(System.in);
    String answer;

    public void HomePage() {
        while (true) {
            System.out.println("Would you like to view available listings (Y/N) ");
            answer = scanner.nextLine();

            if (answer.toUpperCase().equals("Y")) {
                Listing.showListings();
            }
            if (!answer.toUpperCase().equals("Y") && !answer.toUpperCase().equals("N")) {
                System.out.println("Must enter either Y or N");
                continue;
            }
            System.out.println("Would you like to sort listings by price per week (Y/N)");
            String sortByPrice = scanner.nextLine();
            // if user would llik eto view listings sorted by price per week
            if (sortByPrice.toUpperCase().trim().equals("Y")) {
                sortListings sortedListingsHelper = new sortListings();
                // calls merge sort to modify array list of listings sort it recursively
                sortedListingsHelper.mergeSort(sortedListingsHelper.listings);
                // retreive new sorted arrat
                ArrayList<String[]> sortedListings = sortedListingsHelper.listings;
                // show new sorted array to the console
                Listing.showListings(sortedListings);
            }
            System.out.println("Would you like to search listings by post code");
            String sortpostCode = scanner.nextLine();
            // if user would like to search listing by post code
            if (sortpostCode.toUpperCase().equals("Y")) {
                System.out.println("Enter post code to find matching listings");
                String postCode = scanner.nextLine();
                // call mehod to show listings that match the entered post code
                Listing.showListingsByPostCode(postCode);
            }

            System.out.println("Would you like to request to book a room ");
            answer = scanner.nextLine();
            if (answer.toUpperCase().equals("Y")) {
                // display all available listings that student can book
                Listing.showListings();
                // retreive all ids associated with all available listings
                ArrayList<Integer> allIds = Listing.getAllIds();
                System.out.println("Enter the number of the listing you wish to book : " + allIds);
                int chosenListing = 0;
                // uses try and catch as if user doesnt enter integer value will result in a
                // InputMismatchException
                try {
                    chosenListing = scanner.nextInt();
                } catch (InputMismatchException e) {
                    System.out.println("Must enter number of listing ");
                    // }create new instance of booknig class with the id of the listing connecting
                    // to a listing object
                    BookingManager bookingManager = new BookingManager(chosenListing);
                    // retreivs all listings
                    String bookingListing = bookingManager.getListing();
                    // retreivs home oweners details to be added to Booking obkect
                    String bookingHomeOwner = bookingManager.getHomeOwnerDetails();
                    // foramts students details to be placed in csv file
                    String bookingStudent = this.getUserName() + " " + this.getPassword() + " " + this.getFirstName()
                            + " "
                            + this.getLastName();
                    // new instance of booking class with all values that will be in the csv file
                    Booking booking = new Booking(bookingListing, bookingStudent, bookingHomeOwner);
                }

                System.out.println("Would you like to view the status of your booking requests");
                answer = scanner.nextLine();
                if (answer.toUpperCase().equals("Y")) {
                    // formatds current students details to be compared to with student fields in
                    // the booking csv file
                    String studentDetails = this.getUserName() + " " + this.getPassword() + " " + this.getFirstName()
                            + " "
                            + this.getLastName();
                    BookingManager bookingManager = new BookingManager();
                    // retreivs all booking requests of given student
                    bookingManager.getBookingsFromStudent(studentDetails);
                }

                System.out.println("Would you like to log out (Y/N)");
                answer = scanner.nextLine();
                if (answer.toUpperCase().equals("Y")) {
                    System.out.println("Goodbye");
                    UserLogin.menu();
                }

            }
        }

    }

    public static void main(String[] args) {
        Students student = new Students();
        student.HomePage();
    }
}
