/*
 * 189. Rotate Array
 * https://leetcode.com/problems/rotate-array/
 *
 * Problem:
 * Given an integer array nums, rotate the array to the right by k steps.
 * Do it in-place with O(1) extra space. k can be larger than the length.
 *
 * Example:
 * Input:  nums = [1, 2, 3, 4, 5, 6, 7], k = 3
 * Output: [5, 6, 7, 1, 2, 3, 4]
 *
 * Approach: Reverse three times
 * Rotating right by k moves the last k elements to the front.
 *   1. Reverse the whole array:      [7, 6, 5, 4, 3, 2, 1]
 *   2. Reverse the first k elements: [5, 6, 7, 4, 3, 2, 1]
 *   3. Reverse the rest:             [5, 6, 7, 1, 2, 3, 4]
 * Use k = k % n first, since rotating by n brings the array back.
 *
 * Time: O(n) | Space: O(1)
 */

import java.util.Arrays;

public class LC0189RotateArray {

    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n;

        reverse(nums, 0, n - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
    }

    private void reverse(int[] nums, int left, int right) {
        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        LC0189RotateArray s = new LC0189RotateArray();

        int[] a = {1, 2, 3, 4, 5, 6, 7};
        s.rotate(a, 3);
        System.out.println(Arrays.toString(a)); // [5, 6, 7, 1, 2, 3, 4]

        int[] b = {-1, -100, 3, 99};
        s.rotate(b, 2);
        System.out.println(Arrays.toString(b)); // [3, 99, -1, -100]

        int[] c = {1, 2};
        s.rotate(c, 5);
        System.out.println(Arrays.toString(c)); // [2, 1]

        int[] d = {1, 2, 3};
        s.rotate(d, 0);
        System.out.println(Arrays.toString(d)); // [1, 2, 3]
    }
}
