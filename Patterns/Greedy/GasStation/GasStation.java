// LeetCode 134 - Gas Station
// Category: Greedy
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
There are n gas stations along a circular route. Station i has gas[i] units of gas.

Your car has an unlimited gas tank. Driving from station i to station i + 1 costs cost[i] units of gas. You start the trip with an empty tank at one of the stations.

Given the two arrays gas and cost, return the index of the starting station that lets you travel around the circuit once clockwise. If no such station exists, return -1. If a solution exists, it's guaranteed to be unique.

Examples

Input:  gas = [1, 2, 3, 4, 5], cost = [3, 4, 5, 1, 2]
Output: 3
# Start at station 3 with 4 gas. Tank = 0 + 4 = 4
# Go to station 4. Tank = 4 - 1 + 5 = 8
# Go to station 0. Tank = 8 - 2 + 1 = 7
# Go to station 1. Tank = 7 - 3 + 2 = 6
# Go to station 2. Tank = 6 - 4 + 3 = 5
# Go back to station 3. Costs 5, and you have exactly 5.

Input:  gas = [2, 3, 4], cost = [3, 4, 3]
Output: -1

Constraints

n == length of gas == length of cost
1 ≤ n ≤ 10⁵
0 ≤ gas[i], cost[i] ≤ 10⁴
*/

package Greedy.GasStation;

import java.util.*;

class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        return 0; // TODO
    }
}
