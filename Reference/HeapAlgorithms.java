import java.util.List;
import java.util.PriorityQueue;

/** Priority-queue patterns for selection, merging, and optimal combination costs. */
public final class HeapAlgorithms {
    private HeapAlgorithms() { }

    /** Returns the kth largest value (counting duplicates), where k is 1-based. */
    public static int kthLargest(int[] values, int k) {
        if (values == null) throw new IllegalArgumentException("Array must not be null");
        if (k < 1 || k > values.length) throw new IllegalArgumentException("k is out of range");
        PriorityQueue<Integer> smallestFirst = new PriorityQueue<>();
        for (int value : values) {
            smallestFirst.offer(value);
            if (smallestFirst.size() > k) smallestFirst.poll();
        }
        return smallestFirst.element();
    }

    /** Merges multiple ascending arrays into one ascending result. */
    public static int[] mergeSortedArrays(List<int[]> arrays) {
        if (arrays == null) throw new IllegalArgumentException("Arrays must not be null");
        long total = 0;
        PriorityQueue<Cursor> heap = new PriorityQueue<>((a, b) -> Integer.compare(a.value, b.value));
        for (int arrayIndex = 0; arrayIndex < arrays.size(); arrayIndex++) {
            int[] values = arrays.get(arrayIndex);
            if (values == null) throw new IllegalArgumentException("Input arrays must not contain null");
            total += values.length;
            if (total > Integer.MAX_VALUE) throw new IllegalArgumentException("Merged result is too large");
            for (int i = 1; i < values.length; i++) {
                if (values[i - 1] > values[i]) throw new IllegalArgumentException("Every input array must be sorted");
            }
            if (values.length > 0) heap.offer(new Cursor(values[0], arrayIndex, 0));
        }
        int[] result = new int[(int) total];
        int write = 0;
        while (!heap.isEmpty()) {
            Cursor cursor = heap.poll();
            result[write++] = cursor.value;
            int nextIndex = cursor.elementIndex + 1;
            int[] source = arrays.get(cursor.arrayIndex);
            if (nextIndex < source.length) heap.offer(new Cursor(source[nextIndex], cursor.arrayIndex, nextIndex));
        }
        return result;
    }

    /** Minimum total cost to connect ropes by repeatedly joining the two shortest. */
    public static long minimumRopeConnectionCost(long[] lengths) {
        if (lengths == null) throw new IllegalArgumentException("Lengths must not be null");
        PriorityQueue<Long> heap = new PriorityQueue<>();
        for (long length : lengths) {
            if (length < 0) throw new IllegalArgumentException("Rope lengths must be non-negative");
            heap.offer(length);
        }
        long cost = 0;
        while (heap.size() > 1) {
            long joined = Math.addExact(heap.poll(), heap.poll());
            cost = Math.addExact(cost, joined);
            heap.offer(joined);
        }
        return cost;
    }

    private record Cursor(int value, int arrayIndex, int elementIndex) { }
}