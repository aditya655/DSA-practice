// LeetCode 994 - Rotting Oranges
// Category: Graph
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
You're given an m x n grid where each cell is:
- 0: an empty cell,
- 1: a fresh orange, or
- 2: a rotten orange.

Every minute, any fresh orange next to a rotten orange (up, down, left, right) becomes rotten.

Return the minimum number of minutes until no fresh oranges are left. If that's impossible, return -1.

Examples

Input:  grid = [[2,1,1],
                [1,1,0],
                [0,1,1]]
Output: 4

Input:  grid = [[2,1,1],
                [0,1,1],
                [1,0,1]]
Output: -1            # the bottom-left orange can never be reached

Input:  grid = [[0,2]]
Output: 0             # there are no fresh oranges to begin with

Constraints

1 ≤ m, n ≤ 10
grid[i][j] is 0, 1 or 2.
*/

package Graph.RottingOranges;

import java.util.*;

class Solution {
    public int orangesRotting(int[][] grid) {
        return 0; // TODO
    }
}
