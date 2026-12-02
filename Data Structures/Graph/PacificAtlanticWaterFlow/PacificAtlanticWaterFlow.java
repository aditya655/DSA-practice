// LeetCode 417 - Pacific Atlantic Water Flow
// Category: Graph
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
There's an m x n island next to two oceans. The Pacific touches the island's top and left edges; the Atlantic touches its bottom and right edges.

You're given heights, where heights[r][c] is the height above sea level of cell (r, c). Rain water can flow from a cell to a neighbor (up, down, left, right) if the neighbor's height is less than or equal to the current cell's height. Water can flow from any edge cell straight into the ocean it touches.

Return a list of coordinates [r, c] for every cell from which rain water can reach BOTH the Pacific and the Atlantic. Any order is accepted.

Examples

Input:  heights = [[1,2,2,3,5],
                   [3,2,3,4,4],
                   [2,4,5,3,1],
                   [6,7,1,4,5],
                   [5,1,1,2,4]]
Output: [[0,4], [1,3], [1,4], [2,2], [3,0], [3,1], [4,0]]

Input:  heights = [[1]]
Output: [[0,0]]

Constraints

1 ≤ m, n ≤ 200
0 ≤ heights[r][c] ≤ 10⁵
*/

package Graph.PacificAtlanticWaterFlow;

import java.util.*;

class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        return new ArrayList<>(); // TODO
    }
}
