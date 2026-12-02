"""
LeetCode 79 - Word Search
Category: Backtracking

Given an m x n grid of characters board and a string word, return true if word exists in the grid.

The word is built from letters in sequentially adjacent cells (horizontal or vertical neighbors). The same cell can't be used more than once.

Examples

Input:  board = [["A","B","C","E"],
                 ["S","F","C","S"],
                 ["A","D","E","E"]], word = "ABCCED"
Output: true

Input:  same board, word = "SEE"
Output: true

Input:  same board, word = "ABCB"
Output: false         # would need to reuse the B cell

Constraints

1 ≤ m, n ≤ 6
1 ≤ length of word ≤ 15
board and word contain only lowercase and uppercase English letters.

Follow-up: can you prune the search so it runs faster on a larger board?
"""
from typing import List, Optional


class Solution:
    def exist(self, board: List[List[str]], word: str) -> bool:
        pass
