/*
 * 647. Palindromic Substrings
 * https://leetcode.com/problems/palindromic-substrings/
 *
 * Problem:
 * Given a string s, return the number of palindromic substrings in it.
 * A substring is a contiguous block of characters. Substrings at
 * different positions count separately, even if they look the same.
 *
 * Example:
 * Input:  s = "abc"
 * Output: 3
 * Explanation: "a", "b", "c".
 *
 * Input:  s = "aaa"
 * Output: 6
 * Explanation: "a", "a", "a", "aa", "aa", "aaa".
 *
 * Approach: Expand Around Center (same idea as LC0005)
 * Every palindrome has a center: one character (odd length) or the gap
 * between two characters (even length). For each index i, expand
 * outward from (i, i) and from (i, i + 1). Every step where both sides
 * still match is one more palindrome, so add 1 to the count each time.
 *
 * Time: O(n^2) | Space: O(1)
 */

public class LC0647PalindromicSubstrings {

    public int countSubstrings(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            count += expand(s, i, i);       // odd-length palindromes
            count += expand(s, i, i + 1);   // even-length palindromes
        }
        return count;
    }

    private int expand(String s, int left, int right) {
        int found = 0;
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            found++;
            left--;
            right++;
        }
        return found;
    }

    public static void main(String[] args) {
        LC0647PalindromicSubstrings s = new LC0647PalindromicSubstrings();
        System.out.println(s.countSubstrings("abc"));    // 3
        System.out.println(s.countSubstrings("aaa"));    // 6
        System.out.println(s.countSubstrings("abba"));   // 6
        System.out.println(s.countSubstrings("a"));      // 1
    }
}
