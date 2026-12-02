"""
LeetCode 73 - Set Matrix Zeroes
Category: Matrix

Given an m x n integer matrix, if any element is 0, set its entire row and entire column to 0. Do it in place.

Examples

Input:  matrix = [[1, 1, 1],
                  [1, 0, 1],
                  [1, 1, 1]]
Output: [[1, 0, 1],
         [0, 0, 0],
         [1, 0, 1]]

Input:  matrix = [[0, 1, 2, 0],
                  [3, 4, 5, 2],
                  [1, 3, 1, 5]]
Output: [[0, 0, 0, 0],
         [0, 4, 5, 0],
         [0, 3, 1, 0]]

Constraints

1 ≤ m, n ≤ 200
-2³¹ ≤ matrix[i][j] ≤ 2³¹ - 1

Follow-up: O(m * n) extra space is easy, and O(m + n) is better. Can you use only constant extra space?
"""
from typing import List, Optional


class Solution:
    def setZeroes(self, matrix: List[List[int]]) -> None:
        pass
