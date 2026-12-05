import java.util.Arrays;

public final class SortingAlgorithmsTest {
    public static void main(String[] args) {
        int[][] samples = {
            {}, {7}, {4, 2, 2, -1, 9, 0},
            {Integer.MAX_VALUE, 0, Integer.MIN_VALUE, -1, 1},
            {5, 4, 3, 2, 1}, {3, 3, 3, 3}
        };
        for (int[] sample : samples) {
            int[] expected = Arrays.copyOf(sample, sample.length);
            Arrays.sort(expected);

            int[] insertion = Arrays.copyOf(sample, sample.length);
            SortingAlgorithms.insertionSort(insertion);
            check(Arrays.equals(expected, insertion), "insertion sort");
            check(SortingAlgorithms.isSorted(insertion), "sorted check");

            int[] original = Arrays.copyOf(sample, sample.length);
            int[] merged = SortingAlgorithms.mergeSort(sample);
            check(Arrays.equals(expected, merged), "merge sort");
            check(Arrays.equals(original, sample), "merge sort leaves input unchanged");

            int[] quick = Arrays.copyOf(sample, sample.length);
            SortingAlgorithms.quickSort(quick);
            check(Arrays.equals(expected, quick), "quick sort");
        }
        System.out.println("All SortingAlgorithms tests passed.");
    }

    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}