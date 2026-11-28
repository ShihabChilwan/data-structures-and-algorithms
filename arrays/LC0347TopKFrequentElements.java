/*
 * 347. Top K Frequent Elements
 * https://leetcode.com/problems/top-k-frequent-elements/
 *
 * Problem:
 * Given an integer array nums and an integer k, return the k most
 * frequent elements. You may return the answer in any order.
 * The answer is guaranteed to be unique.
 * Your algorithm must be better than O(n log n).
 *
 * Example:
 * Input:  nums = [1, 1, 1, 2, 2, 3], k = 2
 * Output: [1, 2]
 * Explanation: 1 appears 3 times, 2 appears 2 times, 3 appears once.
 *
 * Approach: Hash Map + Bucket Sort
 * 1. Count how often each number appears (number -> frequency).
 * 2. Make buckets where bucket[f] holds all numbers that appear f times.
 *    A number can appear at most n times, so we need n + 1 buckets.
 * 3. Walk the buckets from the highest frequency down, collecting
 *    numbers until we have k of them.
 *
 * Time: O(n) | Space: O(n)
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LC0347TopKFrequentElements {

    @SuppressWarnings("unchecked") // Java can't create generic arrays directly
    public int[] topKFrequent(int[] nums, int k) {
        // Step 1: count frequencies
        Map<Integer, Integer> count = new HashMap<>();
        for (int num : nums) {
            count.put(num, count.getOrDefault(num, 0) + 1);
        }

        // Step 2: bucket[f] = list of numbers that appear f times
        List<Integer>[] buckets = new List[nums.length + 1];
        for (Map.Entry<Integer, Integer> entry : count.entrySet()) {
            int freq = entry.getValue();
            if (buckets[freq] == null) {
                buckets[freq] = new ArrayList<>();
            }
            buckets[freq].add(entry.getKey());
        }

        // Step 3: collect from the highest frequency down
        int[] result = new int[k];
        int idx = 0;
        for (int freq = buckets.length - 1; freq > 0 && idx < k; freq--) {
            if (buckets[freq] != null) {
                for (int num : buckets[freq]) {
                    result[idx++] = num;
                    if (idx == k) {
                        break;
                    }
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        LC0347TopKFrequentElements s = new LC0347TopKFrequentElements();
        System.out.println(Arrays.toString(s.topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2)));       // [1, 2]
        System.out.println(Arrays.toString(s.topKFrequent(new int[]{1}, 1)));                      // [1]
        System.out.println(Arrays.toString(s.topKFrequent(new int[]{4, 4, 5, 5, 5, 6, 7, 7, 7, 7}, 2))); // [7, 5]
    }
}
