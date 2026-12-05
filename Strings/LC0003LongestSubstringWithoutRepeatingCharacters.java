/*
 * 3. Longest Substring Without Repeating Characters
 * https://leetcode.com/problems/longest-substring-without-repeating-characters/
 *
 * Problem:
 * Given a string s, find the length of the longest substring (a
 * contiguous block of characters) that has no repeating characters.
 *
 * Example:
 * Input:  s = "abcabcbb"
 * Output: 3
 * Explanation: "abc" is the longest substring with no repeats.
 *
 * Input:  s = "pwwkew"
 * Output: 3
 * Explanation: "wke". Note "pwke" is a subsequence, not a substring.
 *
 * Approach: Sliding Window + Hash Map (char -> last index seen)
 * Keep a window [left..right] with no repeated characters.
 * Move right one step at a time. If s[right] was already seen INSIDE the
 * current window, jump left to just past that earlier position.
 * Record the latest index of s[right], and update the best length.
 *
 * Time: O(n) | Space: O(min(n, size of character set))
 */

import java.util.HashMap;
import java.util.Map;

public class LC0003LongestSubstringWithoutRepeatingCharacters {

    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> lastSeen = new HashMap<>();
        int left = 0;
        int best = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);

            // Repeat inside the window: shrink it past the earlier copy
            if (lastSeen.containsKey(c) && lastSeen.get(c) >= left) {
                left = lastSeen.get(c) + 1;
            }

            lastSeen.put(c, right);
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        LC0003LongestSubstringWithoutRepeatingCharacters s =
                new LC0003LongestSubstringWithoutRepeatingCharacters();
        System.out.println(s.lengthOfLongestSubstring("abcabcbb")); // 3
        System.out.println(s.lengthOfLongestSubstring("bbbbb"));    // 1
        System.out.println(s.lengthOfLongestSubstring("pwwkew"));   // 3
        System.out.println(s.lengthOfLongestSubstring(""));         // 0
        System.out.println(s.lengthOfLongestSubstring("abba"));     // 2
    }
}