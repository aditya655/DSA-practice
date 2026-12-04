"""
LeetCode 13 - Roman to Integer
Category: String

Roman numerals use seven symbols:

I = 1, V = 5, X = 10, L = 50, C = 100, D = 500, M = 1000

Symbols are normally written largest to smallest, left to right, and added up (XII = 12). Six cases use subtraction instead, where a smaller symbol comes before a larger one:
IV = 4, IX = 9, XL = 40, XC = 90, CD = 400, CM = 900

Given a valid Roman numeral string s, convert it to an integer.

Examples

Input:  s = "III"
Output: 3

Input:  s = "LVIII"
Output: 58            # L = 50, V = 5, III = 3

Input:  s = "MCMXCIV"
Output: 1994          # M = 1000, CM = 900, XC = 90, IV = 4

Constraints

1 ≤ length of s ≤ 15
s contains only the characters I, V, X, L, C, D, M.
s is a valid Roman numeral in the range [1, 3999].
"""
from typing import List, Optional


class Solution:
    def romanToInt(self, s: str) -> int:
        nuMap = {'I':1, 'V':5,'X':10,'L':50,'C':100,'D':500,'M':1000}
        value = 0

        for i,ch in enumerate(s):
            if  i + 1 < len(s) and nuMap[ch] < nuMap[s[i+1]]:
             value -= nuMap[ch]
             i += 1 
            else:
             value += nuMap[ch]
        return value
