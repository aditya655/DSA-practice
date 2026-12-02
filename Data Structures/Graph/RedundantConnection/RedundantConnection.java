// LeetCode 684 - Redundant Connection
// Category: Graph
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
A tree is an undirected graph that is connected and has no cycles.

You're given a graph that started as a tree with n nodes labeled 1 to n, then had one extra edge added. The extra edge connects two different existing nodes and isn't a duplicate. The graph is given as an array edges of length n, where edges[i] = [a, b] is an edge between a and b.

Return an edge you can remove so that the remaining graph is a tree of n nodes. If there are several answers, return the one that appears last in edges.

Examples

Input:  edges = [[1, 2], [1, 3], [2, 3]]
Output: [2, 3]

Input:  edges = [[1, 2], [2, 3], [3, 4], [1, 4], [1, 5]]
Output: [1, 4]

Constraints

n == length of edges
3 ≤ n ≤ 1000
edges[i].length == 2
1 ≤ a < b ≤ n
There are no repeated edges.
The given graph is connected.
*/

package Graph.RedundantConnection;

import java.util.*;

class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        return new int[0]; // TODO
    }
}
