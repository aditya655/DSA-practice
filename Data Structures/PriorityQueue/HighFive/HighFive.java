// LeetCode 1086 - High Five
// Category: PriorityQueue
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
You're given a list of scores where items[i] = [ID, score] is one score for the student with that ID. For each student, compute their top-five average: the sum of their five highest scores, integer-divided by 5.

Return the answer as an array of pairs result[j] = [ID, topFiveAverage], sorted by ID in increasing order.

Examples

Input:  items = [[1, 91], [1, 92], [2, 93], [2, 97], [1, 60], [2, 77], [1, 65], [1, 87], [1, 100], [2, 100], [2, 76]]
Output: [[1, 87], [2, 88]]
# Student 1's top five: 100, 92, 91, 87, 65 -> 435 / 5 = 87
# Student 2's top five: 100, 97, 93, 77, 76 -> 443 / 5 = 88.6, rounded down to 88

Input:  items = [[1, 100], [7, 100], [1, 100], [7, 100], [1, 100], [7, 100], [1, 100], [7, 100], [1, 100], [7, 100]]
Output: [[1, 100], [7, 100]]

Constraints

1 ≤ length of items ≤ 1000
items[i].length == 2
1 ≤ ID ≤ 1000
0 ≤ score ≤ 100
Every student has at least five scores.
*/

package PriorityQueue.HighFive;

import java.util.*;

class Solution {
    public int[][] highFive(int[][] items) {
        return new int[0][]; // TODO
    }
}
