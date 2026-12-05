import java.util.Arrays;
import java.util.List;

public final class HeapAlgorithmsTest {
    public static void main(String[] args) {
        check(HeapAlgorithms.kthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2) == 5, "kth largest");
        check(HeapAlgorithms.kthLargest(new int[]{3, 2, 3, 1, 2, 4, 5, 5, 6}, 4) == 4, "duplicates count");
        check(Arrays.equals(new int[]{1, 1, 2, 3, 4, 4, 5, 6},
            HeapAlgorithms.mergeSortedArrays(List.of(new int[]{1, 4, 5}, new int[]{1, 3, 4}, new int[]{2, 6}))), "merge k arrays");
        check(Arrays.equals(new int[]{}, HeapAlgorithms.mergeSortedArrays(List.of(new int[]{}, new int[]{}))), "merge empty arrays");
        check(HeapAlgorithms.minimumRopeConnectionCost(new long[]{4, 3, 2, 6}) == 29L, "rope connection cost");
        check(HeapAlgorithms.minimumRopeConnectionCost(new long[]{7}) == 0L, "single rope");
        System.out.println("All HeapAlgorithms tests passed.");
    }
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}