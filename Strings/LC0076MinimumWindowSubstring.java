/*
 * 76. Minimum Window Substring
 * https://leetcode.com/problems/minimum-window-substring/
 *
 * Problem:
 * Given two strings s and t, return the shortest substring of s that
 * contains every character of t (including duplicates).
 * If there is no such substring, return "".
 *
 * Example:
 * Input:  s = "ADOBECODEBANC", t = "ABC"
 * Output: "BANC"
 * Explanation: "BANC" contains 'A', 'B' and 'C', and no shorter
 *              substring of s does.
 *
 * Approach: Sliding Window + character counts
 * need[c]  = how many of character c we still need from t.
 * missing  = total characters of t not yet inside the window.
 *   1. Move right forward. If s[right] was still needed, missing--.
 *      Then need[s[right]]-- (it can go negative = extra copies).
 *   2. While missing == 0 the window is valid:
 *        - record it if it's the shortest so far,
 *        - remove s[left]: need[s[left]]++, and if it becomes > 0,
 *          that character is needed again, so missing++.
 *        - left++.
 *
 * Time: O(m + n) | Space: O(1) (the count array is always size 128)
 */

public class LC0076MinimumWindowSubstring {

    public String minWindow(String s, String t) {
        if (t.length() > s.length()) {
            return "";
        }

        int[] need = new int[128];          // covers all ASCII characters
        for (char c : t.toCharArray()) {
            need[c]++;
        }

        int missing = t.length();
        int left = 0;
        int bestStart = 0;
        int bestLen = Integer.MAX_VALUE;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            if (need[c] > 0) {
                missing--;
            }
            need[c]--;

            // Window has everything: try to shrink it from the left
            while (missing == 0) {
                if (right - left + 1 < bestLen) {
                    bestLen = right - left + 1;
                    bestStart = left;
                }

                char out = s.charAt(left);
                need[out]++;
                if (need[out] > 0) {
                    missing++;
                }
                left++;
            }
        }

        return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + bestLen);
    }

    public static void main(String[] args) {
        LC0076MinimumWindowSubstring s = new LC0076MinimumWindowSubstring();
        System.out.println(s.minWindow("ADOBECODEBANC", "ABC")); // BANC
        System.out.println(s.minWindow("a", "a"));               // a
        System.out.println(s.minWindow("a", "aa"));              // (empty)
        System.out.println(s.minWindow("aaflslflsldkalskaaa", "aaa")); // aaa
    }
}
