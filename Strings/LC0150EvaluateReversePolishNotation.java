/*
 * 150. Evaluate Reverse Polish Notation
 * https://leetcode.com/problems/evaluate-reverse-polish-notation/
 *
 * Problem:
 * You are given an array of strings tokens that represents a math
 * expression in Reverse Polish Notation (RPN), where each operator comes
 * AFTER its two operands. Evaluate it and return the result.
 *   - Operators are +, -, *, /
 *   - Division truncates toward zero (normal Java int division).
 *   - The input is always a valid expression.
 *
 * Example:
 * Input:  tokens = ["2", "1", "+", "3", "*"]
 * Output: 9
 * Explanation: ((2 + 1) * 3) = 9
 *
 * Input:  tokens = ["4", "13", "5", "/", "+"]
 * Output: 6
 * Explanation: (4 + (13 / 5)) = 4 + 2 = 6
 *
 * Approach: Stack
 *   - Number   -> push it.
 *   - Operator -> pop two numbers, apply the operator, push the result.
 *                 Careful with order: the FIRST pop is the right operand,
 *                 the SECOND pop is the left operand (matters for - and /).
 * At the end, the single number left on the stack is the answer.
 *
 * Time: O(n) | Space: O(n)
 */

import java.util.ArrayDeque;
import java.util.Deque;

public class LC0150EvaluateReversePolishNotation {

    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();

        for (String token : tokens) {
            switch (token) {
                case "+": {
                    int b = stack.pop(), a = stack.pop();
                    stack.push(a + b);
                    break;
                }
                case "-": {
                    int b = stack.pop(), a = stack.pop();
                    stack.push(a - b);
                    break;
                }
                case "*": {
                    int b = stack.pop(), a = stack.pop();
                    stack.push(a * b);
                    break;
                }
                case "/": {
                    int b = stack.pop(), a = stack.pop();
                    stack.push(a / b);
                    break;
                }
                default:
                    stack.push(Integer.parseInt(token));
            }
        }
        return stack.pop();
    }

    public static void main(String[] args) {
        LC0150EvaluateReversePolishNotation s = new LC0150EvaluateReversePolishNotation();
        System.out.println(s.evalRPN(new String[]{"2", "1", "+", "3", "*"}));   // 9
        System.out.println(s.evalRPN(new String[]{"4", "13", "5", "/", "+"}));  // 6
        System.out.println(s.evalRPN(new String[]{
                "10", "6", "9", "3", "+", "-11", "*", "/", "*", "17", "+", "5", "+"})); // 22
        System.out.println(s.evalRPN(new String[]{"3", "-4", "-"}));            // 7
    }
}
