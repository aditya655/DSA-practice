"""
LeetCode 49 - Group Anagrams
Category: String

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
"""
from typing import List, Optional


class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        pass
