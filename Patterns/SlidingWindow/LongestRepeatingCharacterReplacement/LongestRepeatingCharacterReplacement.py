"""
LeetCode 424 - Longest Repeating Character Replacement
Category: SlidingWindow

You're given a string s and an integer k. You can pick any character in s and change it to any other uppercase English letter, at most k times in total.

Return the length of the longest substring made of a single repeated letter that you can get after doing these operations.

Examples

Input:  s = "ABAB", k = 2
Output: 4             # replace the two A's with B's (or the two B's with A's)

Input:  s = "AABABBA", k = 1
Output: 4
# Replace the A in the middle to get "AABBBBA". "BBBB" has length 4.
# There may be other ways to get length 4 too.

Constraints

1 ≤ length of s ≤ 10⁵
s contains only uppercase English letters.
0 ≤ k ≤ length of s
"""
from typing import List, Optional


class Solution:
    def characterReplacement(self, s: str, k: int) -> int:
        pass
