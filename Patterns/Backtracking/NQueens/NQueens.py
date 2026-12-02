"""
LeetCode 51 - N-Queens
Category: Backtracking

The n-queens puzzle asks you to place n chess queens on an n x n board so that no two queens attack each other (no two share a row, column, or diagonal).

Given n, return all distinct solutions, in any order. Each solution is a board layout where 'Q' is a queen and '.' is an empty square.

Examples

Input:  n = 4
Output: [[".Q..",
          "...Q",
          "Q...",
          "..Q."],
         ["..Q.",
          "Q...",
          "...Q",
          ".Q.."]]

Input:  n = 1
Output: [["Q"]]

Constraints

1 ≤ n ≤ 9
"""
from typing import List, Optional


class Solution:
    def solveNQueens(self, n: int) -> List[List[str]]:
        pass
