/*
 * 5. Longest Palindromic Substring
 * https://leetcode.com/problems/longest-palindromic-substring/
 *
 * Problem:
 * Given a string s, return the longest substring of s that is a
 * palindrome (reads the same forward and backward).
 *
 * Example:
 * Input:  s = "babad"
 * Output: "bab"   ("aba" is also a valid answer)
 *
 * Input:  s = "cbbd"
 * Output: "bb"
 *
 * Approach: Expand Around Center
 * Every palindrome mirrors around its center. The center can be:
 *   - one character      (odd length,  e.g. "aba", center 'b')
 *   - between two chars  (even length, e.g. "abba", center between b's)
 * For each index i, expand outward from (i, i) and from (i, i + 1)
 * while the characters on both sides match. Keep the longest one found.
 *
 * Time: O(n^2) | Space: O(1)
 */

public class LC0005LongestPalindromicSubstring {

    private int start = 0;
    private int maxLen = 0;

    public String longestPalindrome(String s) {
        start = 0;
        maxLen = 0;

        for (int i = 0; i < s.length(); i++) {
            expand(s, i, i);       // odd-length palindromes
            expand(s, i, i + 1);   // even-length palindromes
        }
        return s.substring(start, start + maxLen);
    }

    private void expand(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        // The loop went one step too far on each side
        int len = right - left - 1;
        if (len > maxLen) {
            maxLen = len;
            start = left + 1;
        }
    }

    public static void main(String[] args) {
        LC0005LongestPalindromicSubstring s = new LC0005LongestPalindromicSubstring();
        System.out.println(s.longestPalindrome("babad"));   // bab
        System.out.println(s.longestPalindrome("cbbd"));    // bb
        System.out.println(s.longestPalindrome("a"));       // a
        System.out.println(s.longestPalindrome("forgeeksskeegfor")); // geeksskeeg
    }
}
