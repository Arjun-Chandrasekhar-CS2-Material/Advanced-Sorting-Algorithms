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

    /**
     * Utility test for two-element arrays.
     */
    @Test
    public void testTwoLengthArrays() {
        int[] twoElementArray = {2, 1};
        int[] expected = {1, 2};

        int[] arr1 = Arrays.copyOf(twoElementArray, twoElementArray.length);
        AdvancedSorting.quickSort(arr1);
        assertArrayEquals(expected, arr1);

        int[] arr2 = Arrays.copyOf(twoElementArray, twoElementArray.length);
        AdvancedSorting.mergeSort(arr2);
        assertArrayEquals(expected, arr2);

        int[] arr3 = Arrays.copyOf(twoElementArray, twoElementArray.length);
        AdvancedSorting.radixSort(arr3);
        assertArrayEquals(expected, arr3);

        int[] duplicateArray = {5, 5};
        int[] duplicateExpected = {5, 5};

        int[] arr4 = Arrays.copyOf(duplicateArray, duplicateArray.length);
        AdvancedSorting.quickSort(arr4);
        assertArrayEquals(duplicateExpected, arr4);

        int[] arr5 = Arrays.copyOf(duplicateArray, duplicateArray.length);
        AdvancedSorting.mergeSort(arr5);
        assertArrayEquals(duplicateExpected, arr5);

        int[] arr6 = Arrays.copyOf(duplicateArray, duplicateArray.length);
        AdvancedSorting.radixSort(arr6);
        assertArrayEquals(duplicateExpected, arr6);
    }

    /**
     * Utility test for three-element arrays.
     */
    @Test
    public void testThreeLengthArrays() {
        int[] threeElementArray = {3, 1, 2};
        int[] expected = {1, 2, 3};

        int[] arr1 = Arrays.copyOf(threeElementArray, threeElementArray.length);
        AdvancedSorting.quickSort(arr1);
        assertArrayEquals(expected, arr1);

        int[] arr2 = Arrays.copyOf(threeElementArray, threeElementArray.length);
        AdvancedSorting.mergeSort(arr2);
        assertArrayEquals(expected, arr2);

        int[] arr3 = Arrays.copyOf(threeElementArray, threeElementArray.length);
        AdvancedSorting.radixSort(arr3);
        assertArrayEquals(expected, arr3);

        int[] secondArray = {2, 3, 1};
        int[] secondExpected = {1, 2, 3};

        int[] arr4 = Arrays.copyOf(secondArray, secondArray.length);
        AdvancedSorting.quickSort(arr4);
        assertArrayEquals(secondExpected, arr4);

        int[] arr5 = Arrays.copyOf(secondArray, secondArray.length);
        AdvancedSorting.mergeSort(arr5);
        assertArrayEquals(secondExpected, arr5);

        int[] arr6 = Arrays.copyOf(secondArray, secondArray.length);
        AdvancedSorting.radixSort(arr6);
        assertArrayEquals(secondExpected, arr6);
    }

    /**
     * Utility test for nearly sorted arrays.
     */
    @Test
    public void testNearlySorted() {
        int[] nearlySortedArray = {1, 2, 4, 3, 5, 6};
        int[] expected = {1, 2, 3, 4, 5, 6};

        int[] arr1 = Arrays.copyOf(nearlySortedArray, nearlySortedArray.length);
        AdvancedSorting.quickSort(arr1);
        assertArrayEquals(expected, arr1);

        int[] arr2 = Arrays.copyOf(nearlySortedArray, nearlySortedArray.length);
        AdvancedSorting.mergeSort(arr2);
        assertArrayEquals(expected, arr2);

        int[] arr3 = Arrays.copyOf(nearlySortedArray, nearlySortedArray.length);
        AdvancedSorting.radixSort(arr3);
        assertArrayEquals(expected, arr3);

        int[] secondArray = {1, 3, 2, 4, 5, 6, 8, 7};
        int[] secondExpected = {1, 2, 3, 4, 5, 6, 7, 8};

        int[] arr4 = Arrays.copyOf(secondArray, secondArray.length);
        AdvancedSorting.quickSort(arr4);
        assertArrayEquals(secondExpected, arr4);

        int[] arr5 = Arrays.copyOf(secondArray, secondArray.length);
        AdvancedSorting.mergeSort(arr5);
        assertArrayEquals(secondExpected, arr5);

        int[] arr6 = Arrays.copyOf(secondArray, secondArray.length);
        AdvancedSorting.radixSort(arr6);
        assertArrayEquals(secondExpected, arr6);
    }

    /**
     * Utility test for larger arrays.
     */
    @Test
    public void testLargerArrays() {
        int[] largeArray = {38, 27, 43, 3, 9, 82, 10, 67, 21, 54, 1, 76, 45, 18, 99, 31};
        int[] expected = {1, 3, 9, 10, 18, 21, 27, 31, 38, 43, 45, 54, 67, 76, 82, 99};

        int[] arr1 = Arrays.copyOf(largeArray, largeArray.length);
        AdvancedSorting.quickSort(arr1);
        assertArrayEquals(expected, arr1);

        int[] arr2 = Arrays.copyOf(largeArray, largeArray.length);
        AdvancedSorting.mergeSort(arr2);
        assertArrayEquals(expected, arr2);

        int[] arr3 = Arrays.copyOf(largeArray, largeArray.length);
        AdvancedSorting.radixSort(arr3);
        assertArrayEquals(expected, arr3);
    }

    /**
     * Utility test for arrays containing duplicates.
     */
    @Test
    public void testArraysWithDuplicates() {
        int[] duplicateArray = {7, 2, 5, 2, 9, 7, 1, 5, 7, 3, 2, 9};
        int[] expected = {1, 2, 2, 2, 3, 5, 5, 7, 7, 7, 9, 9};

        int[] arr1 = Arrays.copyOf(duplicateArray, duplicateArray.length);
        AdvancedSorting.quickSort(arr1);
        assertArrayEquals(expected, arr1);

        int[] arr2 = Arrays.copyOf(duplicateArray, duplicateArray.length);
        AdvancedSorting.mergeSort(arr2);
        assertArrayEquals(expected, arr2);

        int[] arr3 = Arrays.copyOf(duplicateArray, duplicateArray.length);
        AdvancedSorting.radixSort(arr3);
        assertArrayEquals(expected, arr3);

        int[] allDuplicates = {4, 4, 4, 4, 4, 4};
        int[] allDuplicatesExpected = {4, 4, 4, 4, 4, 4};

        int[] arr4 = Arrays.copyOf(allDuplicates, allDuplicates.length);
        AdvancedSorting.quickSort(arr4);
        assertArrayEquals(allDuplicatesExpected, arr4);

        int[] arr5 = Arrays.copyOf(allDuplicates, allDuplicates.length);
        AdvancedSorting.mergeSort(arr5);
        assertArrayEquals(allDuplicatesExpected, arr5);

        int[] arr6 = Arrays.copyOf(allDuplicates, allDuplicates.length);
        AdvancedSorting.radixSort(arr6);
        assertArrayEquals(allDuplicatesExpected, arr6);
    }

}
