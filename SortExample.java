import java.util.Arrays;

/**
 * This class demonstrates sorting using Quick Sort and Merge Sort algorithms.
 */
public class SortExample {

    /**
     * Main method to test sorting algorithms.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {

        // Unsorted arrays
        Integer[] array1 = {12, 13, 24, 10, 3, 6, 90, 70};
        int[] array2 = {2, 6, 3, 5, 1};

        // Quick Sort
        quickSort(array1, 0, array1.length - 1);
        System.out.println("Quick Sort Result: " + Arrays.toString(array1));

        // Merge Sort
        mergeSort(array2, array2.length);
        System.out.println("Merge Sort Result: " + Arrays.toString(array2));

        // Check if sorted
        System.out.println("Is array2 sorted? " + isSorted(array2));
    }

    /**
     * Quick Sort algorithm.
     */
    public static void quickSort(Integer[] arr, int low, int high) {

        if (arr == null || arr.length == 0) {
            return;
        }

        if (low >= high) {
            return;
        }

        int middle = low + (high - low) / 2;
        int pivot = arr[middle];

        int i = low;
        int j = high;

        while (i <= j) {

            while (arr[i] < pivot) {
                i++;
            }

            while (arr[j] > pivot) {
                j--;
            }

            if (i <= j) {
                swap(arr, i, j);
                i++;
                j--;
            }
        }

        if (low < j) {
            quickSort(arr, low, j);
        }

        if (high > i) {
            quickSort(arr, i, high);
        }
    }

    /**
     * Swaps two elements in an array.
     */
    public static void swap(Integer[] array, int x, int y) {
        int temp = array[x];
        array[x] = array[y];
        array[y] = temp;
    }

    /**
     * Merge Sort algorithm.
     */
    public static void mergeSort(int[] a, int n) {

        if (n < 2) {
            return;
        }

        int mid = n / 2;
        int[] left = new int[mid];
        int[] right = new int[n - mid];

        for (int i = 0; i < mid; i++) {
            left[i] = a[i];
        }

        for (int i = mid; i < n; i++) {
            right[i - mid] = a[i];
        }

        mergeSort(left, mid);
        mergeSort(right, n - mid);
        merge(a, left, right, mid, n - mid);
    }

    /**
     * Merges two sorted arrays.
     */
    public static void merge(int[] a, int[] left, int[] right, int leftSize, int rightSize) {

        int i = 0, j = 0, k = 0;

        while (i < leftSize && j < rightSize) {

            if (left[i] <= right[j]) {
                a[k++] = left[i++];
            } else {
                a[k++] = right[j++];
            }
        }

        while (i < leftSize) {
            a[k++] = left[i++];
        }

        while (j < rightSize) {
            a[k++] = right[j++];
        }
    }

    /**
     * Checks if array is sorted.
     */
    private static boolean isSorted(int[] x) {

        for (int i = 0; i < x.length - 1; i++) {
            if (x[i] > x[i + 1]) {
                return false;
            }
        }

        return true;
    }
}