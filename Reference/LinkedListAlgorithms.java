/** Pointer-based operations for singly linked lists. */
public final class LinkedListAlgorithms {
    private LinkedListAlgorithms() { }

    public static final class Node {
        public int value;
        public Node next;
        public Node(int value) { this.value = value; }
    }

    /** Reverses a list in-place and returns its new head. */
    public static Node reverse(Node head) {
        Node previous = null, current = head;
        while (current != null) {
            Node next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }
        return previous;
    }

    /** Detects a cycle using Floyd's slow/fast pointer algorithm. */
    public static boolean hasCycle(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }

    /** Returns the second middle node when the list length is even. */
    public static Node middleNode(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    /** Removes the nth node from the end; n must be between 1 and list length. */
    public static Node removeNthFromEnd(Node head, int n) {
        if (n <= 0) throw new IllegalArgumentException("n must be positive");
        Node sentinel = new Node(0);
        sentinel.next = head;
        Node fast = sentinel, slow = sentinel;
        for (int i = 0; i < n; i++) {
            fast = fast.next;
            if (fast == null) throw new IllegalArgumentException("n exceeds list length");
        }
        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;
        return sentinel.next;
    }

    /** Merges two ascending lists by re-linking their existing nodes. */
    public static Node mergeSorted(Node first, Node second) {
        Node sentinel = new Node(0), tail = sentinel;
        while (first != null && second != null) {
            if (first.value <= second.value) {
                tail.next = first;
                first = first.next;
            } else {
                tail.next = second;
                second = second.next;
            }
            tail = tail.next;
        }
        tail.next = first != null ? first : second;
        return sentinel.next;
    }
}