// LeetCode 567 - Permutation in String
// Category: SlidingWindow
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Given two strings s1 and s2, return true if s2 contains a permutation of s1 as a substring, otherwise false.

In other words, return true if some rearrangement of s1's letters appears as a contiguous block somewhere in s2.

Examples

Input:  s1 = "ab", s2 = "eidbaooo"
Output: true          # s2 contains "ba", a permutation of s1

Input:  s1 = "ab", s2 = "eidboaoo"
Output: false

Constraints

1 ≤ length of s1, s2 ≤ 10⁴
s1 and s2 contain only lowercase English letters.
*/

package SlidingWindow.PermutationInString;

import java.util.*;

class Solution {
    public boolean checkInclusion(String s1, String s2) {

        if(s1.length() > s2.length()) return false;

        int[] s1Count = new int[26];
        int[] s2Count = new int[26];
        int window = s1.length();

        for(int i = 0; i < s1.length(); i++){
            s1Count[s1.charAt(i) - 'a']++;
        }

        for(int i = 0; i < window; i++){
             s2Count[s2.charAt(i) - 'a']++;
        }

        for(int i = 0; i < s2.length()-window+1; i++){
            if(Arrays.equals(s1Count,s2Count)) return true;
            
            if(i + window < s2.length()){
                s2Count[s2.charAt(i)-'a']--;
                s2Count[s2.charAt(i+window)-'a']++;
            }
          
        }
        return false; 
    }
}
