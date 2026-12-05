public final class RecursionAlgorithmsTest {
    public static void main(String[] args) {
        check(RecursionAlgorithms.factorial(0) == 1L, "zero factorial");
        check(RecursionAlgorithms.factorial(5) == 120L, "factorial");
        check(Math.abs(RecursionAlgorithms.power(2, 10) - 1024.0) < 1e-9, "positive power");
        check(Math.abs(RecursionAlgorithms.power(2, -3) - 0.125) < 1e-9, "negative power");
        check(RecursionAlgorithms.binarySearch(new int[]{-4, -1, 0, 3, 9}, 3) == 3, "recursive binary search");
        check(RecursionAlgorithms.binarySearch(new int[]{1, 2, 3}, 5) == -1, "missing target");
        check(RecursionAlgorithms.sumDigits(-12345) == 15, "negative digit sum");
        check(RecursionAlgorithms.sumDigits(Integer.MIN_VALUE) == 47, "minimum int digit sum");
        check(RecursionAlgorithms.fibonacci(0) == 0 && RecursionAlgorithms.fibonacci(10) == 55, "memoized fibonacci");
        check(RecursionAlgorithms.fibonacci(92) == 7540113804746346429L, "largest supported fibonacci");
        System.out.println("All RecursionAlgorithms tests passed.");
    }
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}