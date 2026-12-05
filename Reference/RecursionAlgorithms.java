/** Small recursion examples with input validation and overflow-aware results. */
public final class RecursionAlgorithms {
    private RecursionAlgorithms() { }

    /** Factorial for n in [0, 20], returned as a long. */
    public static long factorial(int n) {
        if (n < 0 || n > 20) throw new IllegalArgumentException("n must be between 0 and 20");
        return n <= 1 ? 1L : Math.multiplyExact(n, factorial(n - 1));
    }

    /** Computes base raised to exponent; negative exponents return fractional values. */
    public static double power(double base, int exponent) {
        if (base == 0.0 && exponent < 0) throw new ArithmeticException("Zero cannot have a negative exponent");
        double result = powerPositive(base, Math.abs((long) exponent));
        return exponent < 0 ? 1.0 / result : result;
    }

    /** Recursive binary search on an ascending array; returns -1 when absent. */
    public static int binarySearch(int[] values, int target) {
        if (values == null) throw new IllegalArgumentException("Array must not be null");
        return binarySearch(values, target, 0, values.length - 1);
    }

    /** Sum of decimal digits, safe for Integer.MIN_VALUE. */
    public static int sumDigits(int value) {
        return sumDigits(Math.abs((long) value));
    }

    /** Fibonacci number for n in [0, 92], using memoized recursion. */
    public static long fibonacci(int n) {
        if (n < 0 || n > 92) throw new IllegalArgumentException("n must be between 0 and 92");
        long[] memo = new long[n + 1];
        java.util.Arrays.fill(memo, -1L);
        return fibonacci(n, memo);
    }

    private static double powerPositive(double base, long exponent) {
        if (exponent == 0) return 1.0;
        double half = powerPositive(base, exponent / 2);
        double squared = half * half;
        return exponent % 2 == 0 ? squared : squared * base;
    }

    private static int binarySearch(int[] values, int target, int left, int right) {
        if (left > right) return -1;
        int middle = left + (right - left) / 2;
        if (values[middle] == target) return middle;
        return values[middle] > target
            ? binarySearch(values, target, left, middle - 1)
            : binarySearch(values, target, middle + 1, right);
    }

    private static int sumDigits(long value) {
        if (value < 10) return (int) value;
        return (int) (value % 10) + sumDigits(value / 10);
    }

    private static long fibonacci(int n, long[] memo) {
        if (n <= 1) return n;
        if (memo[n] != -1L) return memo[n];
        memo[n] = Math.addExact(fibonacci(n - 1, memo), fibonacci(n - 2, memo));
        return memo[n];
    }
}