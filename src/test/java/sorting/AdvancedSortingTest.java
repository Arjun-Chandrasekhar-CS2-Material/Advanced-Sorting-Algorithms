package sorting;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Arrays;

/**
 * Unit tests for the AdvancedSorting class.
 */
public class AdvancedSortingTest {

    /**
     * Tests the quickSort method with various input cases.
     */
    @Test
    public void testQuickSort() {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        int[] expected = {11, 12, 22, 25, 34, 64, 90};

        AdvancedSorting.quickSort(arr);
        assertArrayEquals(expected, arr);

        int[] singleElement = {1};
        int[] singleElementExpected = {1};

        AdvancedSorting.quickSort(singleElement);
        assertArrayEquals(singleElementExpected, singleElement);

        int[] emptyArray = {};
        int[] emptyExpected = {};

        AdvancedSorting.quickSort(emptyArray);
        assertArrayEquals(emptyExpected, emptyArray);
    }

    /**
     * Tests the mergeSort method with various input cases.
     */
    @Test
    public void testMergeSort() {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        int[] expected = {11, 12, 22, 25, 34, 64, 90};

        AdvancedSorting.mergeSort(arr);
        assertArrayEquals(expected, arr);

        int[] singleElement = {1};
        int[] singleElementExpected = {1};

        AdvancedSorting.mergeSort(singleElement);
        assertArrayEquals(singleElementExpected, singleElement);

        int[] emptyArray = {};
        int[] emptyExpected = {};

        AdvancedSorting.mergeSort(emptyArray);
        assertArrayEquals(emptyExpected, emptyArray);
    }

    /**
     * Tests the radixSort method with various input cases.
     */
    @Test
    public void testRadixSort() {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        int[] expected = {11, 12, 22, 25, 34, 64, 90};

        AdvancedSorting.radixSort(arr);
        assertArrayEquals(expected, arr);

        int[] singleElement = {1};
        int[] singleElementExpected = {1};

        AdvancedSorting.radixSort(singleElement);
        assertArrayEquals(singleElementExpected, singleElement);

        int[] emptyArray = {};
        int[] emptyExpected = {};

        AdvancedSorting.radixSort(emptyArray);
        assertArrayEquals(emptyExpected, emptyArray);
    }

    /**
     * Utility test for already sorted arrays.
     */
    @Test
    public void testAlreadySorted() {
        int[] sortedArray = {1, 2, 3, 4, 5, 6, 7};
        int[] expected = {1, 2, 3, 4, 5, 6, 7};

        int[] arr1 = Arrays.copyOf(sortedArray, sortedArray.length);
        AdvancedSorting.quickSort(arr1);
        assertArrayEquals(expected, arr1);

        int[] arr2 = Arrays.copyOf(sortedArray, sortedArray.length);
        AdvancedSorting.mergeSort(arr2);
        assertArrayEquals(expected, arr2);

        int[] arr3 = Arrays.copyOf(sortedArray, sortedArray.length);
        AdvancedSorting.radixSort(arr3);
        assertArrayEquals(expected, arr3);
    }


    /**
     * Utility test for reverse sorted arrays.
     */
    @Test
    public void testReverseSorted() {
        int[] reverseSortedArray = {7, 6, 5, 4, 3, 2, 1};
        int[] expected = {1, 2, 3, 4, 5, 6, 7};

        int[] arr1 = Arrays.copyOf(reverseSortedArray, reverseSortedArray.length);
        AdvancedSorting.quickSort(arr1);
        assertArrayEquals(expected, arr1);

        int[] arr2 = Arrays.copyOf(reverseSortedArray, reverseSortedArray.length);
        AdvancedSorting.mergeSort(arr2);
        assertArrayEquals(expected, arr2);

        int[] arr3 = Arrays.copyOf(reverseSortedArray, reverseSortedArray.length);
        AdvancedSorting.radixSort(arr3);
        assertArrayEquals(expected, arr3);
    }

}
