/*
 * 48. Rotate Image
 * https://leetcode.com/problems/rotate-image/
 *
 * Problem:
 * You are given an n x n 2D matrix representing an image. Rotate the
 * image by 90 degrees clockwise, in-place. Do NOT allocate another
 * 2D matrix.
 *
 * Example:
 * Input:  [[1, 2, 3],        Output: [[7, 4, 1],
 *          [4, 5, 6],                 [8, 5, 2],
 *          [7, 8, 9]]                 [9, 6, 3]]
 *
 * Approach: Transpose, then reverse each row
 *   1. Transpose: swap matrix[i][j] with matrix[j][i] (rows become columns).
 *        [[1, 4, 7],
 *         [2, 5, 8],
 *         [3, 6, 9]]
 *   2. Reverse each row.
 *        [[7, 4, 1],
 *         [8, 5, 2],
 *         [9, 6, 3]]
 * In the transpose, j starts at i + 1 so each pair is swapped only once.
 *
 * Time: O(n^2) | Space: O(1)
 */

import java.util.Arrays;

public class LC0048RotateImage {

    public void rotate(int[][] matrix) {
        int n = matrix.length;

        // Step 1: transpose
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        // Step 2: reverse each row
        for (int i = 0; i < n; i++) {
            int left = 0;
            int right = n - 1;
            while (left < right) {
                int temp = matrix[i][left];
                matrix[i][left] = matrix[i][right];
                matrix[i][right] = temp;
                left++;
                right--;
            }
        }
    }

    public static void main(String[] args) {
        LC0048RotateImage s = new LC0048RotateImage();

        int[][] a = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}};
        s.rotate(a);
        System.out.println(Arrays.deepToString(a)); // [[7, 4, 1], [8, 5, 2], [9, 6, 3]]

        int[][] b = {
                {5, 1, 9, 11},
                {2, 4, 8, 10},
                {13, 3, 6, 7},
                {15, 14, 12, 16}};
        s.rotate(b);
        System.out.println(Arrays.deepToString(b)); // [[15, 13, 2, 5], [14, 3, 4, 1], [12, 6, 8, 9], [16, 7, 10, 11]]

        int[][] c = {{1}};
        s.rotate(c);
        System.out.println(Arrays.deepToString(c)); // [[1]]
    }
}
