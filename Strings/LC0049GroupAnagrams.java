/*
 * 49. Group Anagrams
 * https://leetcode.com/problems/group-anagrams/
 *
 * Problem:
 * Given an array of strings strs, group the anagrams together.
 * You can return the answer in any order.
 * (Anagrams use exactly the same letters the same number of times.)
 *
 * Example:
 * Input:  strs = ["eat", "tea", "tan", "ate", "nat", "bat"]
 * Output: [["eat", "tea", "ate"], ["tan", "nat"], ["bat"]]
 *
 * Approach: Hash Map with a letter-count key
 * All anagrams have the same letter counts. So for each word:
 *   1. Count its letters in an int[26] (same trick as LC0242).
 *   2. Turn the counts into a String key, e.g. "1#0#0#...#1#...".
 *      ('#' separates counts so 1,11 and 11,1 don't look the same.)
 *   3. Add the word to the list stored under that key in the map.
 * Every list in the map is one group of anagrams.
 *
 * Time: O(n * k), n = number of words, k = longest word length
 * Space: O(n * k)
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LC0049GroupAnagrams {

    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> groups = new HashMap<>();

        for (String word : strs) {
            int[] count = new int[26];
            for (char c : word.toCharArray()) {
                count[c - 'a']++;
            }

            StringBuilder key = new StringBuilder();
            for (int c : count) {
                key.append(c).append('#');
            }

            groups.computeIfAbsent(key.toString(), k -> new ArrayList<>()).add(word);
        }

        return new ArrayList<>(groups.values());
    }

    public static void main(String[] args) {
        LC0049GroupAnagrams s = new LC0049GroupAnagrams();
        System.out.println(s.groupAnagrams(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"}));
        // [[eat, tea, ate], [tan, nat], [bat]]  (group order may differ)
        System.out.println(s.groupAnagrams(new String[]{""}));  // [[]]
        System.out.println(s.groupAnagrams(new String[]{"a"})); // [[a]]
    }
}
