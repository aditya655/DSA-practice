// LeetCode 242 - Valid Anagram
// Category: String
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Given two strings s and t, return true if t is an anagram of s: it uses exactly the same letters, the same number of times, possibly in a different order.

Examples

Input:  s = "anagram", t = "nagaram"
Output: true

Input:  s = "rat", t = "car"
Output: false

Constraints

1 ≤ length of s, t ≤ 5 * 10⁴
s and t contain only lowercase English letters.

Follow-up: what if the inputs contain Unicode characters? How would you adapt?
*/

package String.ValidAnagram;

import java.util.*;

class Solution {
    public boolean isAnagram(String s, String t) {
        int[] map = new int[26];

        if(s.length() != t.length())
            return false;
        
        for(int i = 0; i < s.length(); i++){
            map[s.charAt(i) - 'a']++;
            map[t.charAt(i) - 'a']--;
        }

        for(int i = 0; i < map.length; i++){
            if(map[i] != 0)
                return false;
        }
        

        return true;
    }
}
