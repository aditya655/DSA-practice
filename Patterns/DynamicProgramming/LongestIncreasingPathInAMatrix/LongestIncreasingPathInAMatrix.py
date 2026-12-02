"""
LeetCode 329 - Longest Increasing Path in a Matrix
Category: DynamicProgramming

Given an m x n integer matrix, return the length of the longest strictly increasing path in it.

From each cell you can move left, right, up or down. You can't move diagonally or outside the matrix (no wrap-around).

Examples

Input:  matrix = [[9, 9, 4],
                  [6, 6, 8],
                  [2, 1, 1]]
Output: 4             # 1 -> 2 -> 6 -> 9

Input:  matrix = [[3, 4, 5],
                  [3, 2, 6],
                  [2, 2, 1]]
Output: 4             # 3 -> 4 -> 5 -> 6

Input:  matrix = [[1]]
Output: 1

Constraints

1 ≤ m, n ≤ 200
0 ≤ matrix[i][j] ≤ 2³¹ - 1
"""
from typing import List, Optional


class Solution:
    def longestIncreasingPath(self, matrix: List[List[int]]) -> int:
        pass
