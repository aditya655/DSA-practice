// LeetCode 547 - Number of Provinces
// Category: Graph
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
There are n cities. Some are connected directly; others are connected indirectly through other cities. A province is a group of cities that are all connected (directly or indirectly), with no other cities outside the group connected to them.

You're given an n x n matrix isConnected where isConnected[i][j] = 1 if city i and city j are directly connected, and 0 otherwise.

Return the total number of provinces.

Examples

Input:  isConnected = [[1, 1, 0],
                       [1, 1, 0],
                       [0, 0, 1]]
Output: 2

Input:  isConnected = [[1, 0, 0],
                       [0, 1, 0],
                       [0, 0, 1]]
Output: 3

Constraints

1 ≤ n ≤ 200
isConnected[i][j] is 0 or 1.
isConnected[i][i] == 1
isConnected[i][j] == isConnected[j][i]
*/

package Graph.NumberOfProvinces;

import java.util.*;

class Solution {
    public int findCircleNum(int[][] isConnected) {
        return 0; // TODO
    }
}
