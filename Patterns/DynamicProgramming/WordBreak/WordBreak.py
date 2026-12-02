"""
LeetCode 139 - Word Break
Category: DynamicProgramming

Given a string s and a dictionary of strings wordDict, return true if s can be split into a space-separated sequence of one or more dictionary words.

The same dictionary word may be reused any number of times.

Examples

Input:  s = "leetcode", wordDict = ["leet", "code"]
Output: true          # "leet code"

Input:  s = "applepenapple", wordDict = ["apple", "pen"]
Output: true          # "apple pen apple"

Input:  s = "catsandog", wordDict = ["cats", "dog", "sand", "and", "cat"]
Output: false

Constraints

1 ≤ length of s ≤ 300
1 ≤ length of wordDict ≤ 1000
1 ≤ length of wordDict[i] ≤ 20
s and wordDict[i] contain only lowercase English letters.
All the strings in wordDict are unique.
"""
from typing import List, Optional


class Solution:
    def wordBreak(self, s: str, wordDict: List[str]) -> bool:
        pass
