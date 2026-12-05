import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NoSuchElementException;

/** Queue implementation and sliding-window maximum using a deque. */
public final class QueueAlgorithms {
    private QueueAlgorithms() { }

    /** Fixed-capacity circular queue for primitive integers. */
    public static final class IntCircularQueue {
        private final int[] values;
        private int head;
        private int size;

        public IntCircularQueue(int capacity) {
            if (capacity <= 0) throw new IllegalArgumentException("Capacity must be positive");
            values = new int[capacity];
        }
        public boolean offer(int value) {
            if (isFull()) return false;
            int tail = (head + size) % values.length;
            values[tail] = value;
            size++;
            return true;
        }
        public int poll() {
            if (isEmpty()) throw new NoSuchElementException("Queue is empty");
            int value = values[head];
            head = (head + 1) % values.length;
            size--;
            return value;
        }
        public int peek() {
            if (isEmpty()) throw new NoSuchElementException("Queue is empty");
            return values[head];
        }
        public int size() { return size; }
        public boolean isEmpty() { return size == 0; }
        public boolean isFull() { return size == values.length; }
    }

    /** Returns the maximum in every contiguous window of size k in O(n) time. */
    public static int[] slidingWindowMaximum(int[] values, int k) {
        if (values == null) throw new IllegalArgumentException("Array must not be null");
        if (k <= 0 || k > values.length) throw new IllegalArgumentException("Window size is out of range");
        int[] result = new int[values.length - k + 1];
        Deque<Integer> indexes = new ArrayDeque<>();
        for (int i = 0; i < values.length; i++) {
            while (!indexes.isEmpty() && indexes.peekFirst() <= i - k) indexes.removeFirst();
            while (!indexes.isEmpty() && values[indexes.peekLast()] <= values[i]) indexes.removeLast();
            indexes.addLast(i);
            if (i >= k - 1) result[i - k + 1] = values[indexes.peekFirst()];
        }
        return result;
    }
}