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
        letters = {}
        maxLength = 0

        for i in range(len(s)):
            letters[s[i]] = letters.get(s[i],0) + 1
        for target in set(s):
            l,r,replaced = 0,1,0
            while r <= len(s):
                if s[r-1] != target: replaced += 1
                while replaced > k:
                    if s[l] != target: replaced -= 1
                    l += 1
                maxLength = max(maxLength, r-l)
                r += 1
        return maxLength
