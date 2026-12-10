// LeetCode 3 - Longest Substring Without Repeating Characters
// Category: SlidingWindow
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Given a string s, find the length of the longest substring that has no repeating characters.

Examples

Input:  s = "abcabcbb"
Output: 3             # "abc"

Input:  s = "bbbbb"
Output: 1             # "b"

Input:  s = "pwwkew"
Output: 3             # "wke". "pwke" doesn't count because it's a subsequence, not a substring.

Constraints

0 ≤ length of s ≤ 5 * 10⁴
s contains English letters, digits, symbols and spaces.
*/

package SlidingWindow.LongestSubstringWithoutRepeatingCharacters;

import java.util.*;

class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxLength = 0;
        int l = 0, r = 1;
        Set<Character> checkDup = new HashSet<>();
        while(r <= s.length()){
            char c = s.charAt(r-1);
            while(checkDup.contains(c)){
                checkDup.remove(s.charAt(l));
                l++;
            } 
            checkDup.add(c);
            maxLength = Math.max(maxLength, r-l);
            r++;

        }
        return maxLength; 
    }
}
