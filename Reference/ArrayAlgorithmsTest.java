import java.util.Arrays;

/** Lightweight tests that run without an external test framework. */
public final class ArrayAlgorithmsTest {
    private ArrayAlgorithmsTest() {
    }

    public static void main(String[] args) {
        testReverseAndRotate();
        testMoveZeroes();
        testPrefixSumsAndMaximumSubarray();
        testTwoSumSorted();
        testSortedSquares();
        System.out.println("All ArrayAlgorithms tests passed.");
    }

    private static void testReverseAndRotate() {
        int[] values = {1, 2, 3, 4, 5};
        ArrayAlgorithms.reverseInPlace(values);
        assertArrayEquals(new int[] {5, 4, 3, 2, 1}, values, "reverse");
        ArrayAlgorithms.rotateRight(values, 2);
        assertArrayEquals(new int[] {2, 1, 5, 4, 3}, values, "rotate right");
        ArrayAlgorithms.rotateRight(values, 10);
        assertArrayEquals(new int[] {2, 1, 5, 4, 3}, values, "rotate full cycles");
        ArrayAlgorithms.rotateRight(new int[0], 3);
    }

    private static void testMoveZeroes() {
        int[] values = {0, 1, 0, 3, 12};
        ArrayAlgorithms.moveZeroes(values);
        assertArrayEquals(new int[] {1, 3, 12, 0, 0}, values, "move zeroes");
        int[] allZeroes = {0, 0};
        ArrayAlgorithms.moveZeroes(allZeroes);
        assertArrayEquals(new int[] {0, 0}, allZeroes, "all zeroes");
    }

    private static void testPrefixSumsAndMaximumSubarray() {
        assertArrayEquals(new long[] {0, 1, 4, 2, 7},
                ArrayAlgorithms.prefixSums(new int[] {1, 3, -2, 5}), "prefix sums");
        assertArrayEquals(new long[] {0}, ArrayAlgorithms.prefixSums(new int[0]), "empty prefix sums");
        assertEquals(6, ArrayAlgorithms.maxSubarraySum(new int[] {-2, 1, -3, 4, -1, 2, 1, -5, 4}), "max subarray");
        assertEquals(-2, ArrayAlgorithms.maxSubarraySum(new int[] {-5, -2, -8}), "all negative max subarray");
    }

    private static void testTwoSumSorted() {
        assertArrayEquals(new int[] {0, 1},
                ArrayAlgorithms.twoSumSorted(new int[] {2, 7, 11, 15}, 9), "two sum found");
        assertArrayEquals(new int[] {-1, -1},
                ArrayAlgorithms.twoSumSorted(new int[] {1, 2, 4}, 20), "two sum absent");
        assertArrayEquals(new int[] {0, 1},
                ArrayAlgorithms.twoSumSorted(new int[] {Integer.MIN_VALUE, Integer.MAX_VALUE}, -1), "two sum overflow safety");
    }

    private static void testSortedSquares() {
        assertArrayEquals(new long[] {0, 1, 9, 16, 100},
                ArrayAlgorithms.sortedSquares(new int[] {-4, -1, 0, 3, 10}), "sorted squares");
        assertArrayEquals(new long[] {4_611_686_018_427_387_904L},
                ArrayAlgorithms.sortedSquares(new int[] {Integer.MIN_VALUE}), "square overflow safety");
    }

    private static void assertEquals(long expected, long actual, String label) {
        if (expected != actual) throw new AssertionError(label + ": expected " + expected + ", got " + actual);
    }

    private static void assertArrayEquals(int[] expected, int[] actual, String label) {
        if (!Arrays.equals(expected, actual)) {
            throw new AssertionError(label + ": expected " + Arrays.toString(expected) + ", got " + Arrays.toString(actual));
        }
    }

    private static void assertArrayEquals(long[] expected, long[] actual, String label) {
        if (!Arrays.equals(expected, actual)) {
            throw new AssertionError(label + ": expected " + Arrays.toString(expected) + ", got " + Arrays.toString(actual));
        }
    }
}
