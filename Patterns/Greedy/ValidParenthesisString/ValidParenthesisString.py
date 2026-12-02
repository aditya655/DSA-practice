"""
LeetCode 678 - Valid Parenthesis String
Category: Greedy

Given a string s containing only '(', ')' and '*', return true if s is valid.

Rules:
- Every '(' must have a matching ')'.
- Every ')' must have a matching '('.
- Each '(' must come before its matching ')'.
- Each '*' can be treated as a single '(', a single ')', or an empty string.

Examples

Input:  s = "()"
Output: true

Input:  s = "(*)"
Output: true

Input:  s = "(*))"
Output: true

Constraints

1 ≤ length of s ≤ 100
s[i] is '(', ')' or '*'.
"""
from typing import List, Optional


class Solution:
    def checkValidString(self, s: str) -> bool:
        pass
