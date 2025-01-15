package sorting;

/**
 * BasicSorting class provides method signatures for implementing different sorting algorithms.
 */
public class BasicSorting {

    /**
     * Sorts the input array using the selection sort algorithm.
     *
     * @param arr the array to be sorted
     */
    public static void selectionSort(int[] arr) {
        // TODO: Implement selection sort algorithm
    }

    /**
     * Sorts the input array using the insertion sort algorithm.
     *
     * @param arr the array to be sorted
     */
    public static void insertionSort(int[] arr) {
        // TODO: Implement insertion sort algorithm
    }

    /**
     * Sorts the input array using the shell sort algorithm.
     *
     * @param arr the array to be sorted
     */
    public static void shellSort(int[] arr) {
        // TODO: Implement shell sort algorithm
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
        // selectionSort(sampleArray);
        // insertionSort(sampleArray);
        // shellSort(sampleArray);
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
