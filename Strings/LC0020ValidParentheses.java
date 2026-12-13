/*
 * 20. Valid Parentheses
 * https://leetcode.com/problems/valid-parentheses/
 *
 * Problem:
 * Given a string s containing only the characters '(', ')', '{', '}',
 * '[' and ']', decide if it is valid. It is valid when:
 *   1. Every open bracket is closed by the same type of bracket.
 *   2. Open brackets are closed in the correct order.
 *   3. Every close bracket has a matching open bracket.
 *
 * Example:
 * Input:  s = "()[]{}"   Output: true
 * Input:  s = "(]"       Output: false
 * Input:  s = "([)]"     Output: false
 * Input:  s = "{[]}"     Output: true
 *
 * Approach: Stack
 * A stack is Last In, First Out: the most recent open bracket must be
 * the first one to be closed.
 *   - Open bracket  -> push the CLOSE bracket we expect to see later.
 *   - Close bracket -> the stack must not be empty, and the top must be
 *                      exactly this bracket. Pop it.
 * At the end, the stack must be empty (no unclosed brackets left).
 *
 * Time: O(n) | Space: O(n)
 */

import java.util.ArrayDeque;
import java.util.Deque;

public class LC0020ValidParentheses {

    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        for (char c : s.toCharArray()) {
            if (c == '(') {
                stack.push(')');
            } else if (c == '{') {
                stack.push('}');
            } else if (c == '[') {
                stack.push(']');
            } else if (stack.isEmpty() || stack.pop() != c) {
                // Close bracket with nothing open, or the wrong type
                return false;
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        LC0020ValidParentheses s = new LC0020ValidParentheses();
        System.out.println(s.isValid("()"));       // true
        System.out.println(s.isValid("()[]{}"));   // true
        System.out.println(s.isValid("(]"));       // false
        System.out.println(s.isValid("([)]"));     // false
        System.out.println(s.isValid("{[]}"));     // true
        System.out.println(s.isValid("(("));       // false
        System.out.println(s.isValid("]"));        // false
    }
}
