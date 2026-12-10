// LeetCode 424 - Longest Repeating Character Replacement
// Category: SlidingWindow
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
You're given a string s and an integer k. You can pick any character in s and change it to any other uppercase English letter, at most k times in total.

Return the length of the longest substring made of a single repeated letter that you can get after doing these operations.

Examples

Input:  s = "ABAB", k = 2
Output: 4             # replace the two A's with B's (or the two B's with A's)

Input:  s = "AABABBA", k = 1
Output: 4
# Replace the A in the middle to get "AABBBBA". "BBBB" has length 4.
# There may be other ways to get length 4 too.

Constraints

1 ≤ length of s ≤ 10⁵
s contains only uppercase English letters.
0 ≤ k ≤ length of s
*/

package SlidingWindow.LongestRepeatingCharacterReplacement;

import java.util.*;

class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character, Integer> letters = new HashMap<>();
        int maxLength = 0;

        for (int i = 0; i < s.length(); i++)
            letters.put(s.charAt(i), letters.getOrDefault(s.charAt(i), 0) + 1);
        for (char target : letters.keySet()) {
            int l = 0, r = 1, replaced = 0;
            while (r <= s.length()) {
                if(s.charAt(r-1) != target) replaced++;
                while(replaced > k){
                    if(s.charAt(l) != target) replaced--;
                    l++;
                }
                maxLength = Math.max(maxLength, r-l);
                r++;
            }
           
        }
        return maxLength;
    }
}
