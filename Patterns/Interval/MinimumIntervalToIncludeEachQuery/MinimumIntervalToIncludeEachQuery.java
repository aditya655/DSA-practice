// LeetCode 1851 - Minimum Interval to Include Each Query
// Category: Interval
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
You're given a 2D integer array intervals where intervals[i] = [left, right] is the interval from left to right (inclusive). Its size is right - left + 1, the number of integers it contains.

You're also given an integer array queries. The answer to queries[j] is the size of the smallest interval i such that left ≤ queries[j] ≤ right. If no interval contains the query, the answer is -1.

Return an array of the answers, one per query.

Examples

Input:  intervals = [[1, 4], [2, 4], [3, 6], [4, 4]], queries = [2, 3, 4, 5]
Output: [3, 3, 1, 4]
# Query 2: [2, 4] is the smallest interval containing 2, with size 3.
# Query 3: [2, 4] again, size 3.
# Query 4: [4, 4], size 1.
# Query 5: [3, 6], size 4.

Input:  intervals = [[2, 3], [2, 5], [1, 8], [20, 25]], queries = [2, 19, 5, 22]
Output: [2, -1, 4, 6]

Constraints

1 ≤ length of intervals ≤ 10⁵
1 ≤ length of queries ≤ 10⁵
intervals[i].length == 2
1 ≤ left ≤ right ≤ 10⁷
1 ≤ queries[j] ≤ 10⁷
*/

package Interval.MinimumIntervalToIncludeEachQuery;

import java.util.*;

class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        return new int[0]; // TODO
    }
}
