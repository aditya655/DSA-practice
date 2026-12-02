"""
LeetCode 567 - Permutation in String
Category: SlidingWindow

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
"""
from typing import List, Optional


class Solution:
    def checkInclusion(self, s1: str, s2: str) -> bool:
        pass
