// LeetCode 14 - Longest Common Prefix
// Category: String
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Given an array of strings strs, return the longest prefix that every string starts with. If they share no common prefix, return "".

Examples

Input:  strs = ["flower", "flow", "flight"]
Output: "fl"

Input:  strs = ["dog", "racecar", "car"]
Output: ""

Constraints

1 ≤ length of strs ≤ 200
0 ≤ length of strs[i] ≤ 200
strs[i] contains only lowercase English letters (if non-empty).
*/

package String.LongestCommonPrefix;

import java.util.*;

class Solution {
    public String longestCommonPrefix(String[] strs) {
        String ref = strs[0];
        for(int j = 0; j < ref.length(); j++){
            char c = ref.charAt(j);
            for(String s: strs){
                if(j >= s.length() || s.charAt(j)  != c)
                    return ref.substring(0,j);
            }
        }
        return ref;
    }
}
