import java.util.Objects;

/**
 * Reusable binary-search patterns for ascending arrays.
 *
 * <p>Unless a method says otherwise, input arrays must be sorted in ascending
 * order. Rotated-array methods document their own preconditions.
 */
public final class BinarySearchAlgorithms {
    private BinarySearchAlgorithms() {
        // Utility class.
    }

    /** Returns any matching index, or -1 when absent. O(log n). */
    public static int binarySearch(int[] nums, int target) {
        Objects.requireNonNull(nums, "nums must not be null");
        int left = 0, right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) return mid;
            if (nums[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }

    /** First index whose value is >= target, or nums.length. O(log n). */
    public static int lowerBound(int[] nums, int target) {
        Objects.requireNonNull(nums, "nums must not be null");
        int left = 0, right = nums.length;

        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] < target) left = mid + 1;
            else right = mid;
        }
        return left;
    }

    /** First index whose value is > target, or nums.length. O(log n). */
    public static int upperBound(int[] nums, int target) {
        Objects.requireNonNull(nums, "nums must not be null");
        int left = 0, right = nums.length;

        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] <= target) left = mid + 1;
            else right = mid;
        }
        return left;
    }

    /** Returns the first and last target indices, or {-1, -1}. O(log n). */
    public static int[] searchRange(int[] nums, int target) {
        Objects.requireNonNull(nums, "nums must not be null");
        int first = lowerBound(nums, target);
        if (first == nums.length || nums[first] != target) {
            return new int[] {-1, -1};
        }
        return new int[] {first, upperBound(nums, target) - 1};
    }

    /**
     * Searches a rotated ascending array with distinct values.
     * Returns the target index, or -1. O(log n).
     */
    public static int searchRotated(int[] nums, int target) {
        Objects.requireNonNull(nums, "nums must not be null");
        int left = 0, right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) return mid;

            if (nums[left] <= nums[mid]) {
                if (nums[left] <= target && target < nums[mid]) right = mid - 1;
                else left = mid + 1;
            } else {
                if (nums[mid] < target && target <= nums[right]) left = mid + 1;
                else right = mid - 1;
            }
        }
        return -1;
    }

    /**
     * Searches a rotated ascending array that may contain duplicates.
     * Returns true when target is present. Worst-case time is O(n).
     */
    public static boolean searchRotatedWithDuplicates(int[] nums, int target) {
        Objects.requireNonNull(nums, "nums must not be null");
        int left = 0, right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) return true;

            if (nums[left] == nums[mid] && nums[mid] == nums[right]) {
                left++;
                right--;
            } else if (nums[left] <= nums[mid]) {
                if (nums[left] <= target && target < nums[mid]) right = mid - 1;
                else left = mid + 1;
            } else {
                if (nums[mid] < target && target <= nums[right]) left = mid + 1;
                else right = mid - 1;
            }
        }
        return false;
    }

    /** Finds the minimum in a rotated ascending array with distinct values. O(log n). */
    public static int findMinimum(int[] nums) {
        Objects.requireNonNull(nums, "nums must not be null");
        if (nums.length == 0) throw new IllegalArgumentException("Array must not be empty");

        int left = 0, right = nums.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] > nums[right]) left = mid + 1;
            else right = mid;
        }
        return nums[left];
    }

    /**
     * Finds the minimum in a rotated ascending array that may contain duplicates.
     * Worst-case time is O(n), such as when all values are equal.
     */
    public static int findMinimumWithDuplicates(int[] nums) {
        Objects.requireNonNull(nums, "nums must not be null");
        if (nums.length == 0) throw new IllegalArgumentException("Array must not be empty");

        int left = 0, right = nums.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] > nums[right]) left = mid + 1;
            else if (nums[mid] < nums[right]) right = mid;
            else right--;
        }
        return nums[left];
    }
}
