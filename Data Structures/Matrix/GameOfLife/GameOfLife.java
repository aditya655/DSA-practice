// LeetCode 289 - Game of Life
// Category: Matrix
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Conway's Game of Life is played on an m x n grid where each cell is live (1) or dead (0). Each cell has eight neighbors (horizontal, vertical, diagonal). One step applies these rules to every cell at the same time:
1. A live cell with fewer than 2 live neighbors dies (under-population).
2. A live cell with 2 or 3 live neighbors stays alive.
3. A live cell with more than 3 live neighbors dies (over-population).
4. A dead cell with exactly 3 live neighbors becomes live (reproduction).

Given the current board, update it in place to the next state. Every cell's new value depends on the OLD values of its neighbors.

Examples

Input:  board = [[0, 1, 0],
                 [0, 0, 1],
                 [1, 1, 1],
                 [0, 0, 0]]
Output: [[0, 0, 0],
         [1, 0, 1],
         [0, 1, 1],
         [0, 1, 0]]

Input:  board = [[1, 1],
                 [1, 0]]
Output: [[1, 1],
         [1, 1]]

Constraints

1 ≤ m, n ≤ 25
board[i][j] is 0 or 1.

Follow-up: can you do it in place, without a copy of the board? And the board is in theory infinite, which causes problems when the live area reaches the edge. How would you handle that?
*/

package Matrix.GameOfLife;

import java.util.*;

class Solution {
    public void gameOfLife(int[][] board) {
        // TODO
    }
}
