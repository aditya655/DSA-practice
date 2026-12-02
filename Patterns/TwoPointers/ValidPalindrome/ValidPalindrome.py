"""
LeetCode 125 - Valid Palindrome
Category: TwoPointers

A phrase is a palindrome if, after converting all uppercase letters to lowercase and removing every non-alphanumeric character, it reads the same forwards and backwards. Alphanumeric characters are letters and digits.

Given a string s, return true if it's a palindrome, otherwise false.

Examples

Input:  s = "A man, a plan, a canal: Panama"
Output: true          # "amanaplanacanalpanama" is a palindrome

Input:  s = "race a car"
Output: false         # "raceacar" isn't a palindrome

Input:  s = " "
Output: true          # after cleanup it's "", which reads the same both ways

Constraints

1 ≤ length of s ≤ 2 * 10⁵
s contains only printable ASCII characters.
"""
from typing import List, Optional


class Solution:
    def isPalindrome(self, s: str) -> bool:
        pass
