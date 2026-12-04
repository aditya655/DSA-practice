"""
LeetCode 20 - Valid Parentheses
Category: Stack

Given a string s containing only the characters '(', ')', '{', '}', '[' and ']', determine whether it is valid.

A string is valid if:
1. Every open bracket is closed by the same type of bracket.
2. Open brackets are closed in the correct order.
3. Every close bracket has a matching open bracket.

Examples

Input:  s = "()"
Output: true

Input:  s = "()[]{}"
Output: true

Input:  s = "(]"
Output: false

Input:  s = "([])"
Output: true

Input:  s = "([)]"
Output: false

Constraints

1 ≤ length of s ≤ 10⁴
s contains only the characters ()[]{}.
"""
from typing import List, Optional


class Solution:
    def isValid(self, s: str) -> bool:
        pairs = {')':'(', ']':'[', '}':'{'}
        stack = []
        
        for c in s:
            if c in pairs:
                if not stack: return False
                top = stack.pop()
                if top != pairs[c]: return False
            else:
                stack.append(c)
        return not stack
