import java.util.Arrays;
import java.util.NoSuchElementException;

public final class QueueAlgorithmsTest {
    public static void main(String[] args) {
        QueueAlgorithms.IntCircularQueue queue = new QueueAlgorithms.IntCircularQueue(3);
        check(queue.isEmpty() && !queue.isFull(), "initial queue state");
        check(queue.offer(10) && queue.offer(20) && queue.offer(30), "fill queue");
        check(!queue.offer(40) && queue.isFull(), "reject overflow");
        check(queue.poll() == 10 && queue.poll() == 20, "FIFO removal");
        check(queue.offer(40) && queue.offer(50), "wrap around");
        check(queue.poll() == 30 && queue.poll() == 40 && queue.poll() == 50, "wrapped FIFO order");
        check(queue.isEmpty(), "queue empty after removal");
        try { queue.peek(); throw new AssertionError("empty peek must throw"); }
        catch (NoSuchElementException expected) { /* expected */ }
        check(Arrays.equals(new int[]{3, 3, 5, 5, 6, 7},
            QueueAlgorithms.slidingWindowMaximum(new int[]{1, 3, -1, -3, 5, 3, 6, 7}, 3)), "sliding maximum");
        check(Arrays.equals(new int[]{4}, QueueAlgorithms.slidingWindowMaximum(new int[]{4}, 1)), "window of one");
        System.out.println("All QueueAlgorithms tests passed.");
    }
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}