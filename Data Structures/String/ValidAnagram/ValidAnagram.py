"""
LeetCode 242 - Valid Anagram
Category: String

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
"""
from typing import List, Optional


class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        counts = [0] * 26
        if len(s) != len(t):
            return False

        for cs,ct in zip(s,t):
            counts[ord(cs) - ord('a')] += 1
            counts[ord(ct) - ord('a')] -= 1

        for count in counts:
            if count != 0:
                return False

        return True
