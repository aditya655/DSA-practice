// LeetCode 49 - Group Anagrams
// Category: String
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Given an array of strings strs, group the strings that are anagrams of each other (same letters, same counts, any order). Return the groups in any order.

Examples

Input:  strs = ["eat", "tea", "tan", "ate", "nat", "bat"]
Output: [["bat"], ["nat", "tan"], ["ate", "eat", "tea"]]

Input:  strs = [""]
Output: [[""]]

Input:  strs = ["a"]
Output: [["a"]]

Constraints

1 ≤ length of strs ≤ 10⁴
0 ≤ length of strs[i] ≤ 100
strs[i] contains only lowercase English letters.
*/

package String.GroupAnagrams;

import java.util.*;

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> groupAnagram = new ArrayList<>();
        HashMap<String,List<String>> freq = new HashMap<>();

        for(int i = 0; i < strs.length; i++){
            int[] alphabet = new int[26];
            for(int j = 0; j < strs[i].length(); j++){
                alphabet[strs[i].charAt(j) - 'a']++;
            }
            String key = Arrays.toString(alphabet);
            if(!freq.containsKey(key))
                freq.put(key, new ArrayList<String>());
            freq.get(key).add(strs[i]);
        }
        groupAnagram.addAll(freq.values());
        return groupAnagram; 
    }
}
