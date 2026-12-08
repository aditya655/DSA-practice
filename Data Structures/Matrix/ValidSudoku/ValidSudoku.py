"""
LeetCode 36 - Valid Sudoku
Category: Matrix

Determine whether a 9 x 9 Sudoku board is valid. Only the filled cells need to be checked, using these rules:
1. Each row has the digits 1-9 at most once.
2. Each column has the digits 1-9 at most once.
3. Each of the nine 3 x 3 sub-boxes has the digits 1-9 at most once.

A valid board doesn't have to be solvable. Empty cells are shown as '.'.

Example

Input:  board =
[["5","3",".",".","7",".",".",".","."]
,["6",".",".","1","9","5",".",".","."]
,[".","9","8",".",".",".",".","6","."]
,["8",".",".",".","6",".",".",".","3"]
,["4",".",".","8",".","3",".",".","1"]
,["7",".",".",".","2",".",".",".","6"]
,[".","6",".",".",".",".","2","8","."]
,[".",".",".","4","1","9",".",".","5"]
,[".",".",".",".","8",".",".","7","9"]]
Output: true

If the "5" in the top-left corner were an "8" instead, the output would be false: the first column and the top-left 3 x 3 box would each have two 8s.

Constraints

board.length = 9
board[i].length = 9
board[i][j] is a digit 1-9 or '.'.
"""
from typing import List, Optional


class Solution:
    def isValidSudoku(self, board: List[List[str]]) -> bool:
        # One "seen" set per row, per column and per 3x3 box: 27 in total.
        rows = [set() for _ in range(9)]
        cols = [set() for _ in range(9)]
        boxes = [set() for _ in range(9)]

        for i in range(9):
            for j in range(9):
                c = board[i][j]
                if c == '.': continue

                # i//3 picks the band of boxes (top/middle/bottom),
                # j//3 picks the box within that band (left/middle/right).
                box = (i // 3) * 3 + (j // 3)

                if c in rows[i] or c in cols[j] or c in boxes[box]:
                    return False
                rows[i].add(c)
                cols[j].add(c)
                boxes[box].add(c)
        return True
