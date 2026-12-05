import java.util.List;

public final class BacktrackingAlgorithmsTest {
    public static void main(String[] args) {
        List<List<Integer>> subsets = BacktrackingAlgorithms.subsetsWithDuplicates(new int[]{1, 2, 2});
        check(subsets.size() == 6, "unique subset count");
        check(subsets.contains(List.of()) && subsets.contains(List.of(1, 2, 2)), "subset boundaries");
        check(BacktrackingAlgorithms.subsetsWithDuplicates(new int[]{}).equals(List.of(List.of())), "empty subset");
        List<List<Integer>> permutations = BacktrackingAlgorithms.uniquePermutations(new int[]{1, 1, 2});
        check(permutations.size() == 3, "unique permutation count");
        check(permutations.contains(List.of(1, 1, 2)) && permutations.contains(List.of(2, 1, 1)), "permutation values");
        check(BacktrackingAlgorithms.uniquePermutations(new int[]{}).equals(List.of(List.of())), "empty permutation");
        List<List<Integer>> combinations = BacktrackingAlgorithms.combinationSum(new int[]{2, 3, 6, 7}, 7);
        check(combinations.size() == 2, "combination sum count");
        check(combinations.contains(List.of(2, 2, 3)) && combinations.contains(List.of(7)), "combination sum values");
        check(BacktrackingAlgorithms.combinationSum(new int[]{2, 4}, 3).isEmpty(), "unreachable target");
        System.out.println("All BacktrackingAlgorithms tests passed.");
    }
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}