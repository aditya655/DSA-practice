// LeetCode 743 - Network Delay Time
// Category: Graph
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
You're given a network of n nodes labeled 1 to n, and a list times of directed travel times where times[i] = (u, v, w): a signal takes w time to go from node u to node v.

A signal is sent from node k. Return the minimum time it takes for all n nodes to receive it. If some node can never receive it, return -1.

Examples

Input:  times = [[2, 1, 1], [2, 3, 1], [3, 4, 1]], n = 4, k = 2
Output: 2

Input:  times = [[1, 2, 1]], n = 2, k = 1
Output: 1

Input:  times = [[1, 2, 1]], n = 2, k = 2
Output: -1

Constraints

1 ≤ k ≤ n ≤ 100
1 ≤ length of times ≤ 6000
times[i].length == 3
1 ≤ u, v ≤ n
u != v
0 ≤ w ≤ 100
All (u, v) pairs are unique (no repeated edges).
*/

package Graph.NetworkDelayTime;

import java.util.*;

class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        return 0; // TODO
    }
}
