import java.util.ArrayDeque;
import java.util.Deque;
import java.util.EmptyStackException;

/** Stack-based parsing and monotonic-stack patterns. */
public final class StackAlgorithms {
    private StackAlgorithms() { }

    /** Checks bracket pairing; non-bracket characters are ignored. */
    public static boolean hasBalancedBrackets(String text) {
        if (text == null) throw new IllegalArgumentException("Text must not be null");
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch == '(' || ch == '[' || ch == '{') stack.push(ch);
            else if (ch == ')' || ch == ']' || ch == '}') {
                if (stack.isEmpty() || !matches(stack.pop(), ch)) return false;
            }
        }
        return stack.isEmpty();
    }

    /** For each element, returns the next strictly greater value to its right, or -1. */
    public static int[] nextGreaterElements(int[] values) {
        if (values == null) throw new IllegalArgumentException("Array must not be null");
        int[] answer = new int[values.length];
        java.util.Arrays.fill(answer, -1);
        Deque<Integer> indexes = new ArrayDeque<>();
        for (int i = 0; i < values.length; i++) {
            while (!indexes.isEmpty() && values[indexes.peek()] < values[i]) {
                answer[indexes.pop()] = values[i];
            }
            indexes.push(i);
        }
        return answer;
    }

    /** Evaluates integer postfix notation. Tokens are integers or +, -, *, /. */
    public static int evaluatePostfix(String[] tokens) {
        if (tokens == null) throw new IllegalArgumentException("Tokens must not be null");
        Deque<Long> stack = new ArrayDeque<>();
        for (String token : tokens) {
            if (token == null || token.isEmpty()) throw new IllegalArgumentException("Invalid token");
            if (isOperator(token)) {
                if (stack.size() < 2) throw new IllegalArgumentException("Malformed postfix expression");
                long right = stack.pop(), left = stack.pop();
                long value = switch (token) {
                    case "+" -> Math.addExact(left, right);
                    case "-" -> Math.subtractExact(left, right);
                    case "*" -> Math.multiplyExact(left, right);
                    case "/" -> {
                        if (right == 0) throw new ArithmeticException("Division by zero");
                        if (left == Long.MIN_VALUE && right == -1) throw new ArithmeticException("Overflow");
                        yield left / right;
                    }
                    default -> throw new IllegalArgumentException("Unknown operator");
                };
                stack.push(value);
            } else {
                try {
                    stack.push(Long.parseLong(token));
                } catch (NumberFormatException exception) {
                    throw new IllegalArgumentException("Invalid number: " + token, exception);
                }
            }
        }
        if (stack.size() != 1) throw new IllegalArgumentException("Malformed postfix expression");
        return Math.toIntExact(stack.pop());
    }

    /** Stack that supports push, pop, top, and minimum in O(1) time. */
    public static final class MinStack {
        private final Deque<Entry> entries = new ArrayDeque<>();
        public void push(int value) {
            int minimum = entries.isEmpty() ? value : Math.min(value, entries.peek().minimum);
            entries.push(new Entry(value, minimum));
        }
        public int pop() {
            if (entries.isEmpty()) throw new EmptyStackException();
            return entries.pop().value;
        }
        public int top() {
            if (entries.isEmpty()) throw new EmptyStackException();
            return entries.peek().value;
        }
        public int getMin() {
            if (entries.isEmpty()) throw new EmptyStackException();
            return entries.peek().minimum;
        }
        public boolean isEmpty() { return entries.isEmpty(); }
        private record Entry(int value, int minimum) { }
    }

    private static boolean matches(char opening, char closing) {
        return (opening == '(' && closing == ')') || (opening == '[' && closing == ']')
            || (opening == '{' && closing == '}');
    }
    private static boolean isOperator(String token) {
        return token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/");
    }
}