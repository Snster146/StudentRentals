import java.lang.reflect.Array;
import java.util.ArrayList;

public class sortListings {
    // retreivs all unsorted listings
    ArrayList<String[]> listings = Listing.displayListings();

    public void mergeSort(ArrayList<String[]> listings) {
        // base case
        if (listings.size() <= 1) {
            return;
        }
        int midpoint = listings.size() / 2;
        ArrayList<String[]> left = new ArrayList<>(listings.subList(0, midpoint));
        ArrayList<String[]> right = new ArrayList<>(listings.subList(midpoint, listings.size()));

        mergeSort(left);
        mergeSort(right);
        merge(left, right, listings);

    }

    private void merge(ArrayList<String[]> left, ArrayList<String[]> right, ArrayList<String[]> originalListings) {
        originalListings.clear();
        while (!(left.isEmpty()) && !(right.isEmpty())) {
            String[] tempLeft = left.get(0);
            String[] tempRight = right.get(0);
            int tempLeftPpw = Integer.parseInt(tempLeft[3]);
            int tempRightPpw = Integer.parseInt(tempRight[3]);

            if (tempLeftPpw <= tempRightPpw) {
                originalListings.add(tempLeft);
                left.remove(0);
            } else {
                originalListings.add(tempRight);
                right.remove(0);
            }
        }
        originalListings.addAll(left);
        originalListings.addAll(right);
    }

    public static void main(String[] args) {

    }
}
