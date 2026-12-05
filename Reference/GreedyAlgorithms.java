import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/** Greedy interval and reachability algorithms. */
public final class GreedyAlgorithms {
    private GreedyAlgorithms() { }

    /** Returns true when the last index is reachable from index zero. */
    public static boolean canJump(int[] jumps) {
        if (jumps == null) throw new IllegalArgumentException("Array must not be null");
        if (jumps.length == 0) return false;
        long farthest = 0;
        for (int i = 0; i < jumps.length && i <= farthest; i++) {
            if (jumps[i] < 0) throw new IllegalArgumentException("Jump lengths must be non-negative");
            farthest = Math.max(farthest, (long) i + jumps[i]);
            if (farthest >= jumps.length - 1) return true;
        }
        return false;
    }

    /** Minimum number of intervals to remove so the remaining intervals do not overlap. */
    public static int minimumIntervalsToRemove(int[][] intervals) {
        validateIntervals(intervals);
        int[][] sorted = copy(intervals);
        Arrays.sort(sorted, Comparator.comparingInt((int[] interval) -> interval[1])
            .thenComparingInt(interval -> interval[0]));
        int removals = 0;
        boolean hasSelected = false;
        int lastEnd = 0;
        for (int[] interval : sorted) {
            if (!hasSelected || interval[0] >= lastEnd) {
                hasSelected = true;
                lastEnd = interval[1];
            } else {
                removals++;
            }
        }
        return removals;
    }

    /** Merges overlapping or touching intervals and returns a new sorted array. */
    public static int[][] mergeIntervals(int[][] intervals) {
        validateIntervals(intervals);
        if (intervals.length == 0) return new int[0][2];
        int[][] sorted = copy(intervals);
        Arrays.sort(sorted, Comparator.comparingInt((int[] interval) -> interval[0])
            .thenComparingInt(interval -> interval[1]));
        List<int[]> merged = new ArrayList<>();
        int start = sorted[0][0], end = sorted[0][1];
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i][0] <= end) {
                end = Math.max(end, sorted[i][1]);
            } else {
                merged.add(new int[]{start, end});
                start = sorted[i][0];
                end = sorted[i][1];
            }
        }
        merged.add(new int[]{start, end});
        return merged.toArray(int[][]::new);
    }

    /** Selects a maximum-size set of non-overlapping intervals; returns original indices. */
    public static List<Integer> selectMaximumActivities(int[][] activities) {
        validateIntervals(activities);
        Integer[] indexes = new Integer[activities.length];
        for (int i = 0; i < indexes.length; i++) indexes[i] = i;
        Arrays.sort(indexes, Comparator.comparingInt((Integer i) -> activities[i][1])
            .thenComparingInt(i -> activities[i][0]).thenComparingInt(i -> i));
        List<Integer> selected = new ArrayList<>();
        boolean hasSelected = false;
        int lastEnd = 0;
        for (int index : indexes) {
            int[] activity = activities[index];
            if (!hasSelected || activity[0] >= lastEnd) {
                selected.add(index);
                lastEnd = activity[1];
                hasSelected = true;
            }
        }
        return selected;
    }

    private static void validateIntervals(int[][] intervals) {
        if (intervals == null) throw new IllegalArgumentException("Intervals must not be null");
        for (int[] interval : intervals) {
            if (interval == null || interval.length != 2 || interval[0] > interval[1]) {
                throw new IllegalArgumentException("Each interval must be {start, end} with start <= end");
            }
        }
    }

    private static int[][] copy(int[][] intervals) {
        int[][] result = new int[intervals.length][2];
        for (int i = 0; i < intervals.length; i++) result[i] = Arrays.copyOf(intervals[i], 2);
        return result;
    }
}