"""
LeetCode 567 - Permutation in String
Category: SlidingWindow

Given two strings s1 and s2, return True if s2 contains a permutation of s1 as a substring, otherwise false.

In other words, return True if some rearrangement of s1's letters appears as a contiguous block somewhere in s2.

Examples

Input:  s1 = "ab", s2 = "eidbaooo"
Output: True          # s2 contains "ba", a permutation of s1

Input:  s1 = "ab", s2 = "eidboaoo"
Output: false

Constraints

1 ≤ length of s1, s2 ≤ 10⁴
s1 and s2 contain only lowercase English letters.
"""
from typing import List, Optional


class Solution:
    def checkInclusion(self, s1: str, s2: str) -> bool:
        if len(s1) > len(s2): return False

        s1Count = [0] * 26
        s2Count = [0] * 26
        window = len(s1)

        for c in s1:
            s1Count[ord(c) - ord('a')] += 1
        for c in s2[:window]:
            s2Count[ord(c) - ord('a')] += 1
        for i in range(len(s2) - window + 1):
            if s1Count == s2Count: return True
            
            if i + window < len(s2):
                s2Count[ord(s2[i]) - ord('a')] -= 1
                s2Count[ord(s2[i+window]) - ord('a')] += 1
        return False 
