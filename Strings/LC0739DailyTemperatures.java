/*
 * 739. Daily Temperatures
 * https://leetcode.com/problems/daily-temperatures/
 *
 * Problem:
 * Given an array temperatures of daily temperatures, return an array
 * answer where answer[i] is the number of days you have to wait after
 * day i to get a warmer temperature. If no future day is warmer,
 * answer[i] = 0.
 *
 * Example:
 * Input:  temperatures = [73, 74, 75, 71, 69, 72, 76, 73]
 * Output: [1, 1, 4, 2, 1, 1, 0, 0]
 * Explanation: Day 2 (75) waits until day 6 (76): 6 - 2 = 4 days.
 *
 * Approach: Monotonic Stack (of indexes)
 * The stack holds indexes of days that are still waiting for a warmer
 * day. Their temperatures are in decreasing order from bottom to top.
 * For each day i:
 *   - While today is warmer than the day on top of the stack,
 *     that day has found its answer: pop it, answer[day] = i - day.
 *   - Push today's index (it now waits for its own warmer day).
 * Days still on the stack at the end never got warmer, so they stay 0.
 *
 * Time: O(n) - each index is pushed and popped at most once
 * Space: O(n)
 */

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class LC0739DailyTemperatures {

    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] answer = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();   // indexes still waiting

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                int day = stack.pop();
                answer[day] = i - day;
            }
            stack.push(i);
        }
        return answer;
    }

    public static void main(String[] args) {
        LC0739DailyTemperatures s = new LC0739DailyTemperatures();
        System.out.println(Arrays.toString(
                s.dailyTemperatures(new int[]{73, 74, 75, 71, 69, 72, 76, 73}))); // [1, 1, 4, 2, 1, 1, 0, 0]
        System.out.println(Arrays.toString(
                s.dailyTemperatures(new int[]{30, 40, 50, 60})));                 // [1, 1, 1, 0]
        System.out.println(Arrays.toString(
                s.dailyTemperatures(new int[]{30, 60, 90})));                     // [1, 1, 0]
        System.out.println(Arrays.toString(
                s.dailyTemperatures(new int[]{90, 80, 70})));                     // [0, 0, 0]
    }
}
