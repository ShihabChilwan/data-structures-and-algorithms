/*
 * 424. Longest Repeating Character Replacement
 * https://leetcode.com/problems/longest-repeating-character-replacement/
 *
 * Problem:
 * You are given a string s of uppercase English letters and an integer k.
 * You can change any character to any other uppercase letter, at most
 * k times in total. Return the length of the longest substring that can
 * be made of one repeating letter after these changes.
 *
 * Example:
 * Input:  s = "AABABBA", k = 1
 * Output: 4
 * Explanation: Take the substring "AABA" and change its 'B' to 'A',
 *              giving "AAAA". Length = 4.
 *
 * Approach: Sliding Window + letter counts
 * In a window, keep the most common letter and change all the others.
 * Changes needed = window length - count of most frequent letter.
 * The window is valid while that number is <= k.
 *   1. Move right forward, count s[right], update maxFreq.
 *   2. If (window length - maxFreq) > k, shrink: remove s[left], left++.
 *   3. Track the best window length.
 * (maxFreq never needs to go down: a smaller maxFreq can't produce a
 *  longer answer than one we've already recorded.)
 *
 * Time: O(n) | Space: O(1) (the count array is always size 26)
 */

public class LC0424LongestRepeatingCharacterReplacement {

    public int characterReplacement(String s, int k) {
        int[] count = new int[26];
        int left = 0;
        int maxFreq = 0;
        int best = 0;

        for (int right = 0; right < s.length(); right++) {
            count[s.charAt(right) - 'A']++;
            maxFreq = Math.max(maxFreq, count[s.charAt(right) - 'A']);

            // Too many letters to change: shrink the window from the left
            while ((right - left + 1) - maxFreq > k) {
                count[s.charAt(left) - 'A']--;
                left++;
            }

            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        LC0424LongestRepeatingCharacterReplacement s =
                new LC0424LongestRepeatingCharacterReplacement();
        System.out.println(s.characterReplacement("ABAB", 2));    // 4
        System.out.println(s.characterReplacement("AABABBA", 1)); // 4
        System.out.println(s.characterReplacement("AAAA", 0));    // 4
        System.out.println(s.characterReplacement("ABCDE", 1));   // 2
    }
}
