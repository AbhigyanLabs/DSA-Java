import java.util.Arrays;

/** Classic dynamic-programming problems with stated constraints and safe arithmetic. */
public final class DynamicProgrammingAlgorithms {
    private DynamicProgrammingAlgorithms() { }

    /** Number of ways to climb n steps taking 1 or 2 steps at a time. */
    public static long climbStairs(int n) {
        if (n < 0 || n > 91) throw new IllegalArgumentException("n must be between 0 and 91");
        if (n <= 1) return 1L;
        long previous = 1L, current = 1L;
        for (int step = 2; step <= n; step++) {
            long next = Math.addExact(previous, current);
            previous = current;
            current = next;
        }
        return current;
    }

    /** Minimum number of coins for amount, or -1 when it cannot be formed. */
    public static int coinChange(int[] coins, int amount) {
        if (coins == null) throw new IllegalArgumentException("Coins must not be null");
        if (amount < 0) throw new IllegalArgumentException("Amount must be non-negative");
        for (int coin : coins) if (coin <= 0) throw new IllegalArgumentException("Coins must be positive");
        int[] best = new int[amount + 1];
        Arrays.fill(best, amount + 1);
        best[0] = 0;
        for (int value = 1; value <= amount; value++) {
            for (int coin : coins) {
                if (coin <= value && best[value - coin] != amount + 1) {
                    best[value] = Math.min(best[value], best[value - coin] + 1);
                }
            }
        }
        return best[amount] > amount ? -1 : best[amount];
    }

    /** Length of a strictly increasing subsequence in O(n log n) time. */
    public static int longestIncreasingSubsequenceLength(int[] values) {
        if (values == null) throw new IllegalArgumentException("Array must not be null");
        int[] tails = new int[values.length];
        int size = 0;
        for (int value : values) {
            int left = 0, right = size;
            while (left < right) {
                int middle = left + (right - left) / 2;
                if (tails[middle] < value) left = middle + 1;
                else right = middle;
            }
            tails[left] = value;
            if (left == size) size++;
        }
        return size;
    }

    /** Length of the longest common subsequence using O(|second|) memory. */
    public static int longestCommonSubsequenceLength(String first, String second) {
        if (first == null || second == null) throw new IllegalArgumentException("Strings must not be null");
        int[] previous = new int[second.length() + 1];
        int[] current = new int[second.length() + 1];
        for (int i = 1; i <= first.length(); i++) {
            for (int j = 1; j <= second.length(); j++) {
                current[j] = first.charAt(i - 1) == second.charAt(j - 1)
                    ? previous[j - 1] + 1 : Math.max(previous[j], current[j - 1]);
            }
            int[] temporary = previous;
            previous = current;
            current = temporary;
            Arrays.fill(current, 0);
        }
        return previous[second.length()];
    }

    /** Maximum sum of non-adjacent elements; choosing no element is allowed. */
    public static long houseRobber(int[] values) {
        if (values == null) throw new IllegalArgumentException("Array must not be null");
        long twoBack = 0L, oneBack = 0L;
        for (int value : values) {
            if (value < 0) throw new IllegalArgumentException("Values must be non-negative");
            long current = Math.max(oneBack, Math.addExact(twoBack, value));
            twoBack = oneBack;
            oneBack = current;
        }
        return oneBack;
    }

    /** Number of paths in an m-by-n grid when only right/down moves are allowed. */
    public static long uniquePaths(int rows, int columns) {
        if (rows <= 0 || columns <= 0) throw new IllegalArgumentException("Grid dimensions must be positive");
        long[] ways = new long[columns];
        Arrays.fill(ways, 1L);
        for (int row = 1; row < rows; row++) {
            for (int column = 1; column < columns; column++) {
                ways[column] = Math.addExact(ways[column], ways[column - 1]);
            }
        }
        return ways[columns - 1];
    }
}