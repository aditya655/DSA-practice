// LeetCode 286 - Walls and Gates
// Category: Graph
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
You're given an m x n grid rooms filled with three possible values:
- -1: a wall or obstacle.
- 0: a gate.
- INF: an empty room. INF is 2³¹ - 1 = 2147483647.

Fill each empty room with the distance (number of up/down/left/right steps) to its nearest gate. If a room can't reach any gate, leave it as INF. Modify rooms in place.

Examples

Input:  rooms = [[INF,  -1,   0, INF],
                 [INF, INF, INF,  -1],
                 [INF,  -1, INF,  -1],
                 [  0,  -1, INF, INF]]
Output: [[3, -1, 0, 1],
         [2,  2, 1, -1],
         [1, -1, 2, -1],
         [0, -1, 3,  4]]

Input:  rooms = [[-1]]
Output: [[-1]]

Constraints

1 ≤ m, n ≤ 250
rooms[i][j] is -1, 0 or 2³¹ - 1.
*/

package Graph.WallsAndGates;

import java.util.*;

class Solution {
    public void wallsAndGates(int[][] rooms) {
        // TODO
    }
}
