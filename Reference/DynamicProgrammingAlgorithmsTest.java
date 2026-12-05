public final class DynamicProgrammingAlgorithmsTest {
    public static void main(String[] args) {
        check(DynamicProgrammingAlgorithms.climbStairs(0) == 1L, "zero steps");
        check(DynamicProgrammingAlgorithms.climbStairs(5) == 8L, "climb stairs");
        check(DynamicProgrammingAlgorithms.coinChange(new int[]{1, 2, 5}, 11) == 3, "coin change");
        check(DynamicProgrammingAlgorithms.coinChange(new int[]{2}, 3) == -1, "unreachable amount");
        check(DynamicProgrammingAlgorithms.coinChange(new int[]{}, 0) == 0, "zero amount");
        check(DynamicProgrammingAlgorithms.longestIncreasingSubsequenceLength(new int[]{10, 9, 2, 5, 3, 7, 101, 18}) == 4, "LIS");
        check(DynamicProgrammingAlgorithms.longestIncreasingSubsequenceLength(new int[]{2, 2, 2}) == 1, "strict LIS");
        check(DynamicProgrammingAlgorithms.longestCommonSubsequenceLength("abcde", "ace") == 3, "LCS");
        check(DynamicProgrammingAlgorithms.longestCommonSubsequenceLength("", "abc") == 0, "empty LCS input");
        check(DynamicProgrammingAlgorithms.houseRobber(new int[]{2, 7, 9, 3, 1}) == 12L, "house robber");
        check(DynamicProgrammingAlgorithms.houseRobber(new int[]{}) == 0L, "empty house list");
        check(DynamicProgrammingAlgorithms.uniquePaths(3, 7) == 28L, "unique paths");
        check(DynamicProgrammingAlgorithms.uniquePaths(1, 5) == 1L, "single row");
        System.out.println("All DynamicProgrammingAlgorithms tests passed.");
    }
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}