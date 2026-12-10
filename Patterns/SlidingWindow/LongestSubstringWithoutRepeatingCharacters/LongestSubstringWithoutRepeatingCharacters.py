"""
LeetCode 3 - Longest Substring Without Repeating Characters
Category: SlidingWindow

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
"""
from typing import List, Optional


class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        max_length = 0
        l,r  = 0,1
        check_dup = set()
        while r <= len(s):
            c = s[r-1]
            while c in check_dup:
                check_dup.remove(s[l])
                l += 1
            check_dup.add(c)
            max_length = max(max_length, r-l)
            r += 1
        return max_length
