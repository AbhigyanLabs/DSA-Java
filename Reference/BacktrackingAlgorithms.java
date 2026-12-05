import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Backtracking templates for subsets, permutations, and combination sum. */
public final class BacktrackingAlgorithms {
    private BacktrackingAlgorithms() { }

    /** Returns unique subsets in deterministic sorted traversal order. */
    public static List<List<Integer>> subsetsWithDuplicates(int[] values) {
        requireArray(values);
        int[] sorted = Arrays.copyOf(values, values.length);
        Arrays.sort(sorted);
        List<List<Integer>> result = new ArrayList<>();
        buildSubsets(sorted, 0, new ArrayList<>(), result);
        return result;
    }

    /** Returns unique permutations; the input is not modified. */
    public static List<List<Integer>> uniquePermutations(int[] values) {
        requireArray(values);
        int[] sorted = Arrays.copyOf(values, values.length);
        Arrays.sort(sorted);
        boolean[] used = new boolean[sorted.length];
        List<List<Integer>> result = new ArrayList<>();
        buildPermutations(sorted, used, new ArrayList<>(), result);
        return result;
    }

    /** Reuses positive, distinct candidate values to reach target. */
    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        requireArray(candidates);
        if (target < 0) throw new IllegalArgumentException("Target must be non-negative");
        int[] sorted = Arrays.copyOf(candidates, candidates.length);
        Arrays.sort(sorted);
        for (int i = 0; i < sorted.length; i++) {
            if (sorted[i] <= 0) throw new IllegalArgumentException("Candidates must be positive");
            if (i > 0 && sorted[i] == sorted[i - 1]) {
                throw new IllegalArgumentException("Candidates must be distinct");
            }
        }
        List<List<Integer>> result = new ArrayList<>();
        buildCombinations(sorted, target, 0, new ArrayList<>(), result);
        return result;
    }

    private static void buildSubsets(int[] values, int start, List<Integer> current,
                                     List<List<Integer>> result) {
        result.add(new ArrayList<>(current));
        for (int i = start; i < values.length; i++) {
            if (i > start && values[i] == values[i - 1]) continue;
            current.add(values[i]);
            buildSubsets(values, i + 1, current, result);
            current.remove(current.size() - 1);
        }
    }

    private static void buildPermutations(int[] values, boolean[] used, List<Integer> current,
                                          List<List<Integer>> result) {
        if (current.size() == values.length) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = 0; i < values.length; i++) {
            if (used[i] || (i > 0 && values[i] == values[i - 1] && !used[i - 1])) continue;
            used[i] = true;
            current.add(values[i]);
            buildPermutations(values, used, current, result);
            current.remove(current.size() - 1);
            used[i] = false;
        }
    }

    private static void buildCombinations(int[] candidates, int remaining, int start,
                                          List<Integer> current, List<List<Integer>> result) {
        if (remaining == 0) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = start; i < candidates.length && candidates[i] <= remaining; i++) {
            current.add(candidates[i]);
            buildCombinations(candidates, remaining - candidates[i], i, current, result);
            current.remove(current.size() - 1);
        }
    }

    private static void requireArray(int[] values) {
        if (values == null) throw new IllegalArgumentException("Array must not be null");
    }
}