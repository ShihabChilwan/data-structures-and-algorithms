/*
 * 125. Valid Palindrome
 * https://leetcode.com/problems/valid-palindrome/
 *
 * Problem:
 * A phrase is a palindrome if, after converting all uppercase letters to
 * lowercase and removing all non-alphanumeric characters, it reads the
 * same forward and backward. (Letters and digits count; spaces,
 * punctuation and symbols are ignored.)
 * Given a string s, return true if it is a palindrome, or false otherwise.
 *
 * Example:
 * Input:  s = "A man, a plan, a canal: Panama"
 * Output: true
 * Explanation: Cleaned up, it becomes "amanaplanacanalpanama".
 *
 * Input:  s = "race a car"
 * Output: false
 *
 * Approach: Two Pointers (no extra string)
 * Put left at the start and right at the end.
 *   - Skip any character that isn't a letter or digit.
 *   - Compare the two characters in lowercase. If they differ -> false.
 *   - Move both pointers inward.
 * If the pointers meet without a mismatch, it's a palindrome.
 *
 * Time: O(n) | Space: O(1)
 */

public class LC0125ValidPalindrome {

    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            // Skip non-alphanumeric characters from both ends
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }

            char a = Character.toLowerCase(s.charAt(left));
            char b = Character.toLowerCase(s.charAt(right));
            if (a != b) {
                return false;
            }

            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        LC0125ValidPalindrome s = new LC0125ValidPalindrome();
        System.out.println(s.isPalindrome("A man, a plan, a canal: Panama")); // true
        System.out.println(s.isPalindrome("race a car"));                     // false
        System.out.println(s.isPalindrome(" "));                              // true
        System.out.println(s.isPalindrome("0P"));                             // false
    }
}
