/*
 * 42. Trapping Rain Water
 * https://leetcode.com/problems/trapping-rain-water/
 *
 * Problem:
 * Given n non-negative integers representing an elevation map where the
 * width of each bar is 1, compute how much water it can trap after raining.
 *
 * Example:
 * Input:  height = [0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1]
 * Output: 6
 *
 * Key fact:
 * Water above bar i = min(tallest bar to its left, tallest bar to its right)
 *                     - height[i]   (or 0 if that is negative)
 *
 * Approach: Two Pointers
 * Keep leftMax (tallest seen from the left) and rightMax (tallest seen
 * from the right), with pointers moving inward from both ends.
 *   - If height[left] < height[right], the right side has a bar at least
 *     as tall as height[left], so the water at left is limited only by
 *     leftMax. Add leftMax - height[left], then move left forward.
 *   - Otherwise do the same on the right side and move right backward.
 *
 * Time: O(n) | Space: O(1)
 */

public class LC0042TrappingRainWater {

    public int trap(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int leftMax = 0;
        int rightMax = 0;
        int water = 0;

        while (left < right) {
            if (height[left] < height[right]) {
                leftMax = Math.max(leftMax, height[left]);
                water += leftMax - height[left];
                left++;
            } else {
                rightMax = Math.max(rightMax, height[right]);
                water += rightMax - height[right];
                right--;
            }
        }
        return water;
    }

    public static void main(String[] args) {
        LC0042TrappingRainWater s = new LC0042TrappingRainWater();
        System.out.println(s.trap(new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1})); // 6
        System.out.println(s.trap(new int[]{4, 2, 0, 3, 2, 5}));                   // 9
        System.out.println(s.trap(new int[]{1, 2, 3}));                            // 0
        System.out.println(s.trap(new int[]{3, 0, 3}));                            // 3
    }
}
