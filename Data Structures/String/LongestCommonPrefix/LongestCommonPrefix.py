"""
LeetCode 14 - Longest Common Prefix
Category: String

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
"""
from typing import List, Optional


class Solution:
    def longestCommonPrefix(self, strs: List[str]) -> str:
        ref = strs[0]
        for j in range(len(ref)):
            c = ref[j]
            for s in strs:
                if j >= s.length() or s[j] != c:
                    return ref[:j]
        return ref
