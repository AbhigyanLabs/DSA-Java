import java.util.Arrays;

public final class LinkedListAlgorithmsTest {
    public static void main(String[] args) {
        check(Arrays.equals(new int[]{5, 4, 3, 2, 1},
            toArray(LinkedListAlgorithms.reverse(list(1, 2, 3, 4, 5)))), "reverse");
        check(LinkedListAlgorithms.middleNode(list(1, 2, 3, 4, 5)).value == 3, "odd middle");
        check(LinkedListAlgorithms.middleNode(list(1, 2, 3, 4)).value == 3, "second even middle");
        check(!LinkedListAlgorithms.hasCycle(list(1, 2, 3)), "no cycle");
        LinkedListAlgorithms.Node cyclic = list(1, 2, 3);
        cyclic.next.next.next = cyclic.next;
        check(LinkedListAlgorithms.hasCycle(cyclic), "cycle detected");
        check(Arrays.equals(new int[]{1, 2, 3, 5},
            toArray(LinkedListAlgorithms.removeNthFromEnd(list(1, 2, 3, 4, 5), 2))), "remove from end");
        check(Arrays.equals(new int[]{2, 3},
            toArray(LinkedListAlgorithms.removeNthFromEnd(list(1, 2, 3), 3))), "remove head");
        check(Arrays.equals(new int[]{1, 2, 3, 4, 5, 6},
            toArray(LinkedListAlgorithms.mergeSorted(list(1, 3, 5), list(2, 4, 6)))), "merge sorted lists");
        check(LinkedListAlgorithms.reverse(null) == null, "reverse empty list");
        System.out.println("All LinkedListAlgorithms tests passed.");
    }
    private static LinkedListAlgorithms.Node list(int... values) {
        LinkedListAlgorithms.Node dummy = new LinkedListAlgorithms.Node(0), tail = dummy;
        for (int value : values) { tail.next = new LinkedListAlgorithms.Node(value); tail = tail.next; }
        return dummy.next;
    }
    private static int[] toArray(LinkedListAlgorithms.Node head) {
        int length = 0;
        for (LinkedListAlgorithms.Node node = head; node != null; node = node.next) length++;
        int[] values = new int[length];
        int index = 0;
        for (LinkedListAlgorithms.Node node = head; node != null; node = node.next) values[index++] = node.value;
        return values;
    }
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}