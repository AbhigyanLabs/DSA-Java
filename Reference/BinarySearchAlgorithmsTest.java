import java.util.Arrays;

/** Lightweight tests that run without an external test framework. */
public final class BinarySearchAlgorithmsTest {
    private BinarySearchAlgorithmsTest() {
    }

    public static void main(String[] args) {
        testBinarySearch();
        testBoundsAndRange();
        testRotatedSearch();
        testMinimum();
        System.out.println("All BinarySearchAlgorithms tests passed.");
    }

    private static void testBinarySearch() {
        assertEquals(2, BinarySearchAlgorithms.binarySearch(new int[] {1, 3, 5, 7}, 5), "binary search hit");
        assertEquals(-1, BinarySearchAlgorithms.binarySearch(new int[] {1, 3, 5, 7}, 4), "binary search miss");
        assertEquals(-1, BinarySearchAlgorithms.binarySearch(new int[] {}, 4), "binary search empty array");
    }

    private static void testBoundsAndRange() {
        int[] values = {1, 2, 2, 2, 4, 6};
        assertEquals(1, BinarySearchAlgorithms.lowerBound(values, 2), "lower bound");
        assertEquals(4, BinarySearchAlgorithms.upperBound(values, 2), "upper bound");
        assertEquals(0, BinarySearchAlgorithms.lowerBound(new int[] {}, 2), "lower bound empty array");
        assertEquals(0, BinarySearchAlgorithms.upperBound(new int[] {}, 2), "upper bound empty array");
        assertArrayEquals(new int[] {1, 3}, BinarySearchAlgorithms.searchRange(values, 2), "range present");
        assertArrayEquals(new int[] {-1, -1}, BinarySearchAlgorithms.searchRange(values, 3), "range absent");
    }

    private static void testRotatedSearch() {
        int[] distinct = {4, 5, 6, 7, 0, 1, 2};
        assertEquals(4, BinarySearchAlgorithms.searchRotated(distinct, 0), "rotated search hit");
        assertEquals(-1, BinarySearchAlgorithms.searchRotated(distinct, 3), "rotated search miss");
        assertTrue(BinarySearchAlgorithms.searchRotatedWithDuplicates(
                new int[] {2, 5, 6, 0, 0, 1, 2}, 0), "rotated duplicates hit");
        assertFalse(BinarySearchAlgorithms.searchRotatedWithDuplicates(
                new int[] {2, 5, 6, 0, 0, 1, 2}, 3), "rotated duplicates miss");
    }

    private static void testMinimum() {
        assertEquals(1, BinarySearchAlgorithms.findMinimum(new int[] {3, 4, 5, 1, 2}), "minimum distinct");
        assertEquals(0, BinarySearchAlgorithms.findMinimumWithDuplicates(
                new int[] {2, 2, 2, 0, 1}), "minimum with duplicates");
        assertEquals(1, BinarySearchAlgorithms.findMinimum(new int[] {1}), "minimum singleton");
    }

    private static void assertEquals(int expected, int actual, String label) {
        if (expected != actual) {
            throw new AssertionError(label + ": expected " + expected + ", got " + actual);
        }
    }

    private static void assertArrayEquals(int[] expected, int[] actual, String label) {
        if (!Arrays.equals(expected, actual)) {
            throw new AssertionError(label + ": expected " + Arrays.toString(expected)
                    + ", got " + Arrays.toString(actual));
        }
    }

    private static void assertTrue(boolean actual, String label) {
        if (!actual) throw new AssertionError(label + ": expected true");
    }

    private static void assertFalse(boolean actual, String label) {
        if (actual) throw new AssertionError(label + ": expected false");
    }
}
