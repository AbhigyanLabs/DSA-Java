import java.util.Arrays;
import java.util.List;

public final class GreedyAlgorithmsTest {
    public static void main(String[] args) {
        check(GreedyAlgorithms.canJump(new int[]{2, 3, 1, 1, 4}), "reachable jump array");
        check(!GreedyAlgorithms.canJump(new int[]{3, 2, 1, 0, 4}), "unreachable jump array");
        check(GreedyAlgorithms.canJump(new int[]{0}), "single element jump array");
        check(GreedyAlgorithms.minimumIntervalsToRemove(new int[][]{{1, 2}, {2, 3}, {3, 4}, {1, 3}}) == 1, "interval removals");
        check(Arrays.deepEquals(new int[][]{{1, 6}, {8, 10}, {15, 18}},
            GreedyAlgorithms.mergeIntervals(new int[][]{{1, 3}, {2, 6}, {8, 10}, {15, 18}})), "merge intervals");
        check(Arrays.deepEquals(new int[][]{}, GreedyAlgorithms.mergeIntervals(new int[][]{})), "empty intervals");
        List<Integer> selected = GreedyAlgorithms.selectMaximumActivities(
            new int[][]{{1, 2}, {3, 4}, {0, 6}, {5, 7}, {8, 9}, {5, 9}});
        check(selected.size() == 4, "maximum activity count");
        System.out.println("All GreedyAlgorithms tests passed.");
    }
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}