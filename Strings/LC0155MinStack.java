/*
 * 155. Min Stack
 * https://leetcode.com/problems/min-stack/
 *
 * Problem:
 * Design a stack that supports push, pop, top, and getting the minimum
 * element, ALL in O(1) time.
 *   push(val) -> push val onto the stack
 *   pop()     -> remove the top element
 *   top()     -> return the top element
 *   getMin()  -> return the smallest element in the stack
 *
 * Example:
 *   push(-2); push(0); push(-3);
 *   getMin() -> -3
 *   pop();
 *   top()    -> 0
 *   getMin() -> -2
 *
 * Approach: Store the minimum alongside every value
 * Each stack entry is a pair {value, minimum so far at this point}.
 * When we push, the new minimum is min(val, current minimum).
 * When we pop, the entry below still remembers the old minimum,
 * so getMin() is always just "look at the top pair".
 *
 * Time: O(1) for every operation | Space: O(n)
 *
 * On LeetCode, rename the class to MinStack (the constructor too).
 */

import java.util.ArrayDeque;
import java.util.Deque;

public class LC0155MinStack {

    // Each entry: [0] = value, [1] = minimum of the stack at this point
    private final Deque<int[]> stack;

    public LC0155MinStack() {
        stack = new ArrayDeque<>();
    }

    public void push(int val) {
        int min = stack.isEmpty() ? val : Math.min(val, stack.peek()[1]);
        stack.push(new int[]{val, min});
    }

    public void pop() {
        stack.pop();
    }

    public int top() {
        return stack.peek()[0];
    }

    public int getMin() {
        return stack.peek()[1];
    }

    public static void main(String[] args) {
        LC0155MinStack s = new LC0155MinStack();
        s.push(-2);
        s.push(0);
        s.push(-3);
        System.out.println(s.getMin()); // -3
        s.pop();
        System.out.println(s.top());    // 0
        System.out.println(s.getMin()); // -2

        LC0155MinStack t = new LC0155MinStack();
        t.push(5);
        t.push(5);
        t.push(7);
        t.pop();
        t.pop();
        System.out.println(t.getMin()); // 5
    }
}
