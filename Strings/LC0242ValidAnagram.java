/*
 * 242. Valid Anagram
 * https://leetcode.com/problems/valid-anagram/
 *
 * Problem:
 * Given two strings s and t, return true if t is an anagram of s,
 * and false otherwise. An anagram uses exactly the same letters the same
 * number of times, just in a different order.
 * s and t contain only lowercase English letters.
 *
 * Example:
 * Input:  s = "anagram", t = "nagaram"
 * Output: true
 *
 * Input:  s = "rat", t = "car"
 * Output: false
 *
 * Approach: Count letters with an int[26] array
 * Only lowercase letters, so map 'a'..'z' to indexes 0..25 using c - 'a'.
 * Add 1 for each letter in s and subtract 1 for each letter in t.
 * If every count ends at 0, both strings have the same letters.
 * (Different lengths can never be anagrams, so check that first.)
 *
 * Time: O(n) | Space: O(1) (the array is always size 26)
 */

public class LC0242ValidAnagram {

    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }

        for (int c : count) {
            if (c != 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        LC0242ValidAnagram s = new LC0242ValidAnagram();
        System.out.println(s.isAnagram("anagram", "nagaram")); // true
        System.out.println(s.isAnagram("rat", "car"));         // false
        System.out.println(s.isAnagram("a", "ab"));            // false
        System.out.println(s.isAnagram("listen", "silent"));   // true
    }
}
