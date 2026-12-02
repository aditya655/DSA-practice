// LeetCode 348 - Design Tic-Tac-Toe
// Category: Design
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Two players play tic-tac-toe on an n x n board. A move is always to an empty cell, and no more moves are made once someone has won. A player wins by filling an entire row, column, or one of the two diagonals with their marks.

Implement the TicTacToe class:
- TicTacToe(int n): initializes an empty n x n board.
- int move(int row, int col, int player): player (1 or 2) places a mark at (row, col). Returns 0 if nobody has won yet, 1 if player 1 has won with this move, or 2 if player 2 has won.

Example

Input:  ["TicTacToe", "move", "move", "move", "move", "move", "move", "move"]
        [[3], [0, 0, 1], [0, 2, 2], [2, 2, 1], [1, 1, 2], [2, 0, 1], [1, 0, 2], [2, 1, 1]]
Output: [null, 0, 0, 0, 0, 0, 0, 1]
# Player 1 fills the whole bottom row on the last move and wins.

Constraints

2 ≤ n ≤ 100
player is 1 or 2.
0 ≤ row, col < n
(row, col) is empty for every move.
At most n² calls to move.

Follow-up: can you do better than O(n²) per move?
*/

package Design.DesignTicTacToe;

import java.util.*;

class TicTacToe {
    public TicTacToe(int n) {
        // TODO
    }

    public int move(int row, int col, int player) {
        return 0; // TODO
    }
}
