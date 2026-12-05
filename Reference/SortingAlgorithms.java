import java.util.Arrays;

/** Reusable in-place and out-of-place sorting algorithms for integer arrays. */
public final class SortingAlgorithms {
    private SortingAlgorithms() { }

    /** Sorts the input using insertion sort. Time: O(n^2), space: O(1). */
    public static void insertionSort(int[] values) {
        requireArray(values);
        for (int i = 1; i < values.length; i++) {
            int current = values[i];
            int j = i - 1;
            while (j >= 0 && values[j] > current) {
                values[j + 1] = values[j];
                j--;
            }
            values[j + 1] = current;
        }
    }

    /** Returns a sorted copy using merge sort. Time: O(n log n), space: O(n). */
    public static int[] mergeSort(int[] values) {
        requireArray(values);
        int[] result = Arrays.copyOf(values, values.length);
        if (result.length > 1) {
            int[] buffer = new int[result.length];
            mergeSort(result, buffer, 0, result.length - 1);
        }
        return result;
    }

    /** Sorts the input in-place using three-way quick sort. */
    public static void quickSort(int[] values) {
        requireArray(values);
        quickSort(values, 0, values.length - 1);
    }

    public static boolean isSorted(int[] values) {
        requireArray(values);
        for (int i = 1; i < values.length; i++) {
            if (values[i - 1] > values[i]) return false;
        }
        return true;
    }

    private static void mergeSort(int[] values, int[] buffer, int left, int right) {
        if (left >= right) return;
        int middle = left + (right - left) / 2;
        mergeSort(values, buffer, left, middle);
        mergeSort(values, buffer, middle + 1, right);
        int i = left, j = middle + 1, write = left;
        while (i <= middle && j <= right) {
            buffer[write++] = values[i] <= values[j] ? values[i++] : values[j++];
        }
        while (i <= middle) buffer[write++] = values[i++];
        while (j <= right) buffer[write++] = values[j++];
        System.arraycopy(buffer, left, values, left, right - left + 1);
    }

    private static void quickSort(int[] values, int low, int high) {
        while (low < high) {
            int pivot = values[low + (high - low) / 2];
            int less = low, current = low, greater = high;
            while (current <= greater) {
                if (values[current] < pivot) {
                    swap(values, less++, current++);
                } else if (values[current] > pivot) {
                    swap(values, current, greater--);
                } else {
                    current++;
                }
            }
            if (less - low < high - greater) {
                quickSort(values, low, less - 1);
                low = greater + 1;
            } else {
                quickSort(values, greater + 1, high);
                high = less - 1;
            }
        }
    }

    private static void swap(int[] values, int first, int second) {
        int temporary = values[first];
        values[first] = values[second];
        values[second] = temporary;
    }

    private static void requireArray(int[] values) {
        if (values == null) throw new IllegalArgumentException("Array must not be null");
    }
}