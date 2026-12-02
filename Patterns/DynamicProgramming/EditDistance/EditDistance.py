"""
LeetCode 72 - Edit Distance
Category: DynamicProgramming

Given two strings word1 and word2, return the minimum number of operations needed to turn word1 into word2.

You can do these three operations on a word:
- Insert a character
- Delete a character
- Replace a character

Examples

Input:  word1 = "horse", word2 = "ros"
Output: 3
# horse -> rorse (replace 'h' with 'r')
# rorse -> rose  (delete 'r')
# rose  -> ros   (delete 'e')

Input:  word1 = "intention", word2 = "execution"
Output: 5

Constraints

0 ≤ length of word1, word2 ≤ 500
word1 and word2 contain only lowercase English letters.
"""
from typing import List, Optional


class Solution:
    def minDistance(self, word1: str, word2: str) -> int:
        pass
