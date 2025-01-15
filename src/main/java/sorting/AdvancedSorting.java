package sorting;

/**
 * AdvancedSorting class provides method signatures for implementing advanced sorting algorithms.
 * Students are expected to complete the implementations for quicksort, mergesort, and radix sort.
 */
public class AdvancedSorting {

    /**
     * Sorts the input array using the quicksort algorithm.
     *
     * @param arr the array to be sorted
     */
    public static void quickSort(int[] arr) {
        // TODO: Implement quicksort algorithm
    }

    /**
     * Sorts the input array using the mergesort algorithm.
     *
     * @param arr the array to be sorted
     */
    public static void mergeSort(int[] arr) {
        // TODO: Implement mergesort algorithm
    }

    /**
     * Sorts the input array using the radix sort algorithm.
     *
     * @param arr the array to be sorted
     */
    public static void radixSort(int[] arr) {
        // TODO: Implement radix sort algorithm
    }

    /**
     * Main method to test the sorting algorithms.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        // Example usage
        int[] sampleArray = {64, 34, 25, 12, 22, 11, 90};

        System.out.println("Original Array:");
        printArray(sampleArray);

        // TODO: Uncomment and test each sorting algorithm after implementation
        // quickSort(sampleArray);
        // mergeSort(sampleArray);
        // radixSort(sampleArray);
    }

    /**
     * Utility method to print the elements of an array.
     *
     * @param arr the array to be printed
     */
    private static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
