// LeetCode 778 - Swim in Rising Water
// Category: Graph
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
You're given an n x n grid where grid[i][j] is the elevation at (i, j).

It starts raining. At time t, the water depth everywhere is t. You can swim from a square to a neighbor (up, down, left, right) only if both squares have elevation at most t. Swimming any distance takes no time at all, but you must stay inside the grid.

Starting at the top-left square (0, 0), return the least time t at which you can reach the bottom-right square (n - 1, n - 1).

Examples

Input:  grid = [[0, 2],
                [1, 3]]
Output: 3
# At t = 0 you're at (0, 0), and every neighbor is higher.
# You can't reach (1, 1) until t = 3, when its elevation is under water.

Input:  grid = [[ 0,  1,  2,  3,  4],
                [24, 23, 22, 21,  5],
                [12, 13, 14, 15, 16],
                [11, 17, 18, 19, 20],
                [10,  9,  8,  7,  6]]
Output: 16

Constraints

n == grid.length == grid[i].length
1 ≤ n ≤ 50
0 ≤ grid[i][j] < n²
Every value grid[i][j] is unique.
*/

package Graph.SwimInRisingWater;

import java.util.*;

class Solution {
    public int swimInWater(int[][] grid) {
        return 0; // TODO
    }
}
