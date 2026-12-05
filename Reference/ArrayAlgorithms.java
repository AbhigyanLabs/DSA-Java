import java.util.Objects;

/** Reusable array and two-pointer algorithms for interview practice. */
public final class ArrayAlgorithms {
    private ArrayAlgorithms() {
        // Utility class.
    }

    /** Reverses the array in place. O(n) time and O(1) extra space. */
    public static void reverseInPlace(int[] nums) {
        Objects.requireNonNull(nums, "nums must not be null");
        reverse(nums, 0, nums.length - 1);
    }

    /** Rotates the array right by k positions. k must be non-negative. */
    public static void rotateRight(int[] nums, int k) {
        Objects.requireNonNull(nums, "nums must not be null");
        if (k < 0) throw new IllegalArgumentException("k must be non-negative");
        if (nums.length == 0) return;

        int shift = k % nums.length;
        if (shift == 0) return;
        reverse(nums, 0, nums.length - 1);
        reverse(nums, 0, shift - 1);
        reverse(nums, shift, nums.length - 1);
    }

    /** Moves all zeroes to the end while preserving non-zero order. */
    public static void moveZeroes(int[] nums) {
        Objects.requireNonNull(nums, "nums must not be null");
        int write = 0;
        for (int value : nums) {
            if (value != 0) nums[write++] = value;
        }
        while (write < nums.length) nums[write++] = 0;
    }

    /** Returns exclusive prefix sums; result[0] is always zero. */
    public static long[] prefixSums(int[] nums) {
        Objects.requireNonNull(nums, "nums must not be null");
        long[] prefix = new long[nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
        return prefix;
    }

    /** Returns the maximum non-empty contiguous subarray sum. */
    public static long maxSubarraySum(int[] nums) {
        Objects.requireNonNull(nums, "nums must not be null");
        if (nums.length == 0) throw new IllegalArgumentException("Array must not be empty");

        long bestEndingHere = nums[0];
        long best = nums[0];
        for (int i = 1; i < nums.length; i++) {
            bestEndingHere = Math.max(nums[i], bestEndingHere + nums[i]);
            best = Math.max(best, bestEndingHere);
        }
        return best;
    }

    /**
     * Returns indices of two values adding to target in a sorted array,
     * or {-1, -1} when no pair exists. Uses O(1) extra space.
     */
    public static int[] twoSumSorted(int[] nums, int target) {
        Objects.requireNonNull(nums, "nums must not be null");
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            long sum = (long) nums[left] + nums[right];
            if (sum == target) return new int[] {left, right};
            if (sum < target) left++;
            else right--;
        }
        return new int[] {-1, -1};
    }

    /** Squares a sorted array and returns the squares in sorted order. */
    public static long[] sortedSquares(int[] nums) {
        Objects.requireNonNull(nums, "nums must not be null");
        long[] result = new long[nums.length];
        int left = 0;
        int right = nums.length - 1;

        for (int write = nums.length - 1; write >= 0; write--) {
            long leftSquare = (long) nums[left] * nums[left];
            long rightSquare = (long) nums[right] * nums[right];
            if (leftSquare > rightSquare) {
                result[write] = leftSquare;
                left++;
            } else {
                result[write] = rightSquare;
                right--;
            }
        }
        return result;
    }

    private static void reverse(int[] nums, int left, int right) {
        while (left < right) {
            int value = nums[left];
            nums[left++] = nums[right];
            nums[right--] = value;
        }
    }
}
