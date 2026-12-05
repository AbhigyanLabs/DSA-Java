import java.util.Arrays;
import java.util.EmptyStackException;

public final class StackAlgorithmsTest {
    public static void main(String[] args) {
        check(StackAlgorithms.hasBalancedBrackets("{a[bc](d)}"), "balanced brackets");
        check(!StackAlgorithms.hasBalancedBrackets("([)]"), "crossed brackets");
        check(!StackAlgorithms.hasBalancedBrackets("(()"), "unclosed bracket");
        check(Arrays.equals(new int[]{4, 2, 4, -1}, StackAlgorithms.nextGreaterElements(new int[]{2, 1, 2, 4})), "next greater");
        check(Arrays.equals(new int[]{-1, -1}, StackAlgorithms.nextGreaterElements(new int[]{3, 3})), "no greater value");
        check(StackAlgorithms.evaluatePostfix(new String[]{"2", "1", "+", "3", "*"}) == 9, "postfix expression");
        check(StackAlgorithms.evaluatePostfix(new String[]{"7", "-3", "/"}) == -2, "division truncates toward zero");
        StackAlgorithms.MinStack stack = new StackAlgorithms.MinStack();
        stack.push(3); stack.push(1); stack.push(2);
        check(stack.getMin() == 1 && stack.top() == 2, "minimum and top");
        check(stack.pop() == 2 && stack.getMin() == 1, "pop preserves minimum");
        check(stack.pop() == 1 && stack.getMin() == 3, "minimum after pop");
        check(stack.pop() == 3 && stack.isEmpty(), "empty after pops");
        try { stack.pop(); throw new AssertionError("empty pop must throw"); }
        catch (EmptyStackException expected) { /* expected */ }
        System.out.println("All StackAlgorithms tests passed.");
    }
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}