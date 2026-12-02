// LeetCode 1046 - Last Stone Weight
// Category: PriorityQueue
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
You're given an array stones where stones[i] is the weight of the ith stone.

Each turn, pick the two heaviest stones and smash them together. Say their weights are x and y with x ≤ y:
- If x == y, both stones are destroyed.
- If x != y, the x stone is destroyed and the y stone's new weight is y - x.

Keep going until at most one stone is left. Return the weight of that last stone, or 0 if none are left.

Examples

Input:  stones = [2, 7, 4, 1, 8, 1]
Output: 1
# Smash 7 and 8 -> 1. Stones: [2, 4, 1, 1, 1]
# Smash 2 and 4 -> 2. Stones: [2, 1, 1, 1]
# Smash 2 and 1 -> 1. Stones: [1, 1, 1]
# Smash 1 and 1 -> 0. Stones: [1]

Input:  stones = [1]
Output: 1

Constraints

1 ≤ length of stones ≤ 30
1 ≤ stones[i] ≤ 1000
*/

package PriorityQueue.LastStoneWeight;

import java.util.*;

class Solution {
    public int lastStoneWeight(int[] stones) {
        return 0; // TODO
    }
}
