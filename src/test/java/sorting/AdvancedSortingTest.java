package sorting;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Arrays;

/**
 * Unit tests for the BasicSorting class.
 */
public class BasicSortingTest {

    /**
     * Tests the selectionSort method with various input cases.
     */
    @Test
    public void testSelectionSort() {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        int[] expected = {11, 12, 22, 25, 34, 64, 90};

        BasicSorting.selectionSort(arr);
        assertArrayEquals(expected, arr);

        int[] singleElement = {1};
        int[] singleElementExpected = {1};

        BasicSorting.selectionSort(singleElement);
        assertArrayEquals(singleElementExpected, singleElement);

        int[] emptyArray = {};
        int[] emptyExpected = {};

        BasicSorting.selectionSort(emptyArray);
        assertArrayEquals(emptyExpected, emptyArray);
    }

    /**
     * Tests the insertionSort method with various input cases.
     */
    @Test
    public void testInsertionSort() {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        int[] expected = {11, 12, 22, 25, 34, 64, 90};

        BasicSorting.insertionSort(arr);
        assertArrayEquals(expected, arr);

        int[] singleElement = {1};
        int[] singleElementExpected = {1};

        BasicSorting.insertionSort(singleElement);
        assertArrayEquals(singleElementExpected, singleElement);

        int[] emptyArray = {};
        int[] emptyExpected = {};

        BasicSorting.insertionSort(emptyArray);
        assertArrayEquals(emptyExpected, emptyArray);
    }

    /**
     * Tests the shellSort method with various input cases.
     */
    @Test
    public void testShellSort() {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        int[] expected = {11, 12, 22, 25, 34, 64, 90};

        BasicSorting.shellSort(arr);
        assertArrayEquals(expected, arr);

        int[] singleElement = {1};
        int[] singleElementExpected = {1};

        BasicSorting.shellSort(singleElement);
        assertArrayEquals(singleElementExpected, singleElement);

        int[] emptyArray = {};
        int[] emptyExpected = {};

        BasicSorting.shellSort(emptyArray);
        assertArrayEquals(emptyExpected, emptyArray);
    }

    /**
     * Utility test for already sorted arrays.
     */
    @Test
    public void testAlreadySorted() {
        int[] sortedArray = {1, 2, 3, 4, 5, 6, 7};
        int[] expected = {1, 2, 3, 4, 5, 6, 7};

        BasicSorting.selectionSort(Arrays.copyOf(sortedArray, sortedArray.length));
        assertArrayEquals(expected, sortedArray);

        BasicSorting.insertionSort(Arrays.copyOf(sortedArray, sortedArray.length));
        assertArrayEquals(expected, sortedArray);

        BasicSorting.shellSort(Arrays.copyOf(sortedArray, sortedArray.length));
        assertArrayEquals(expected, sortedArray);
    }
}
