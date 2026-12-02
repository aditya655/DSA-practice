// LeetCode 787 - Cheapest Flights Within K Stops
// Category: Graph
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
There are n cities connected by flights. You're given flights where flights[i] = [from, to, price] is a one-way flight from city from to city to costing price.

Given three integers src, dst and k, return the cheapest price from src to dst with at most k stops in between. If no such route exists, return -1.

Examples

Input:  n = 4, flights = [[0, 1, 100], [1, 2, 100], [2, 0, 100], [1, 3, 600], [2, 3, 200]], src = 0, dst = 3, k = 1
Output: 700
# 0 -> 1 -> 3 costs 100 + 600 = 700.
# 0 -> 1 -> 2 -> 3 costs only 400, but it uses 2 stops, which is more than k = 1.

Input:  n = 3, flights = [[0, 1, 100], [1, 2, 100], [0, 2, 500]], src = 0, dst = 2, k = 1
Output: 200

Input:  n = 3, flights = [[0, 1, 100], [1, 2, 100], [0, 2, 500]], src = 0, dst = 2, k = 0
Output: 500

Constraints

1 ≤ n ≤ 100
0 ≤ length of flights ≤ n * (n - 1) / 2
flights[i].length == 3
0 ≤ from, to < n
from != to
1 ≤ price ≤ 10⁴
There are no repeated flights between the same two cities.
0 ≤ src, dst, k < n
src != dst
*/

package Graph.CheapestFlightsWithinKStops;

import java.util.*;

class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        return 0; // TODO
    }
}
