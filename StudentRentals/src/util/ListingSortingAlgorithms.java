package util;

import model.Listing;
import java.util.*;
import java.util.Comparator;

/**
 * Sorting algorithms demonstration for listings.
 * Analyzes complexity of different sorting approaches.
 */
public class ListingSortingAlgorithms {

    /**
     * Merge Sort - O(n log n) time complexity, O(n) space complexity.
     * Demonstrates divide-and-conquer algorithm technique.
     * Stable sort - preserves relative order of equal elements.
     */
    public static List<Listing> mergeSortByPrice(List<Listing> listings) {
        if (listings.size() <= 1) {
            return new ArrayList<>(listings);
        }

        List<Listing> copy = new ArrayList<>(listings);
        mergeSort(copy, 0, copy.size() - 1);
        return copy;
    }

    private static void mergeSort(List<Listing> list, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(list, left, mid);
            mergeSort(list, mid + 1, right);
            merge(list, left, mid, right);
        }
    }

    private static void merge(List<Listing> list, int left, int mid, int right) {
        List<Listing> temp = new ArrayList<>();

        int i = left;
        int j = mid + 1;

        while (i <= mid && j <= right) {
            if (list.get(i).getPricePerWeek() <= list.get(j).getPricePerWeek()) {
                temp.add(list.get(i++));
            } else {
                temp.add(list.get(j++));
            }
        }

        while (i <= mid) {
            temp.add(list.get(i++));
        }

        while (j <= right) {
            temp.add(list.get(j++));
        }

        for (int k = 0; k < temp.size(); k++) {
            list.set(left + k, temp.get(k));
        }
    }

    /**
     * Quick Sort - Average O(n log n), Worst O(n²) time complexity.
     * Demonstrates in-place sorting with better cache locality.
     */
    public static List<Listing> quickSortByPrice(List<Listing> listings) {
        if (listings.size() <= 1) {
            return new ArrayList<>(listings);
        }

        List<Listing> copy = new ArrayList<>(listings);
        quickSort(copy, 0, copy.size() - 1);
        return copy;
    }

    private static void quickSort(List<Listing> list, int low, int high) {
        if (low < high) {
            int pi = partition(list, low, high);
            quickSort(list, low, pi - 1);
            quickSort(list, pi + 1, high);
        }
    }

    private static int partition(List<Listing> list, int low, int high) {
        Listing pivot = list.get(high);
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (list.get(j).getPricePerWeek() < pivot.getPricePerWeek()) {
                i++;
                Collections.swap(list, i, j);
            }
        }

        Collections.swap(list, i + 1, high);
        return i + 1;
    }

    /**
     * Comparator-based sorting using built-in Collections.sort.
     * O(n log n) - uses optimized Tim Sort algorithm.
     * Recommended approach for production code.
     */
    public static List<Listing> sortByPrice(List<Listing> listings) {
        List<Listing> sorted = new ArrayList<>(listings);
        sorted.sort(Comparator.comparingInt(Listing::getPricePerWeek));
        return sorted;
    }

    public static List<Listing> sortByPriceDescending(List<Listing> listings) {
        List<Listing> sorted = new ArrayList<>(listings);
        sorted.sort(Comparator.comparingInt(Listing::getPricePerWeek).reversed());
        return sorted;
    }

    public static List<Listing> sortByStartDate(List<Listing> listings) {
        List<Listing> sorted = new ArrayList<>(listings);
        sorted.sort(Comparator.comparing(Listing::getStartDate));
        return sorted;
    }
}
