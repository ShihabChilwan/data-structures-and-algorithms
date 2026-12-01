/*
 * 54. Spiral Matrix
 * https://leetcode.com/problems/spiral-matrix/
 *
 * Problem:
 * Given an m x n matrix, return all elements of the matrix in spiral
 * order (clockwise, starting from the top-left corner).
 *
 * Example:
 * Input:  matrix = [[1, 2, 3],
 *                   [4, 5, 6],
 *                   [7, 8, 9]]
 * Output: [1, 2, 3, 6, 9, 8, 7, 4, 5]
 *
 * Approach: Shrinking boundaries
 * Keep four walls: top, bottom, left, right. Repeat while they haven't
 * crossed:
 *   1. Go left -> right along the top row,     then top++
 *   2. Go top -> bottom down the right column, then right--
 *   3. Go right -> left along the bottom row,  then bottom--  (if top <= bottom)
 *   4. Go bottom -> top up the left column,    then left++    (if left <= right)
 * The checks in steps 3 and 4 stop us from re-reading a single
 * leftover row or column.
 *
 * Time: O(m * n) | Space: O(1) extra (ignoring the output list)
 */

import java.util.ArrayList;
import java.util.List;

public class LC0054SpiralMatrix {

    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;

        while (top <= bottom && left <= right) {
            // 1. Top row, left to right
            for (int col = left; col <= right; col++) {
                result.add(matrix[top][col]);
            }
            top++;

            // 2. Right column, top to bottom
            for (int row = top; row <= bottom; row++) {
                result.add(matrix[row][right]);
            }
            right--;

            // 3. Bottom row, right to left
            if (top <= bottom) {
                for (int col = right; col >= left; col--) {
                    result.add(matrix[bottom][col]);
                }
                bottom--;
            }

            // 4. Left column, bottom to top
            if (left <= right) {
                for (int row = bottom; row >= top; row--) {
                    result.add(matrix[row][left]);
                }
                left++;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        LC0054SpiralMatrix s = new LC0054SpiralMatrix();
        System.out.println(s.spiralOrder(new int[][]{
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}}));                       // [1, 2, 3, 6, 9, 8, 7, 4, 5]
        System.out.println(s.spiralOrder(new int[][]{
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}}));                 // [1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7]
        System.out.println(s.spiralOrder(new int[][]{
                {1}, {2}, {3}}));                   // [1, 2, 3]
        System.out.println(s.spiralOrder(new int[][]{
                {1, 2, 3}}));                       // [1, 2, 3]
    }
}
