// LeetCode 1272 - Remove Interval
// Category: Interval
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
A set of real numbers can be written as a union of disjoint intervals, where each interval [a, b) contains every real number x with a ≤ x < b.

You're given a sorted list of disjoint intervals that represents a set, where intervals[i] = [ai, bi) represents the interval [ai, bi). You're also given another interval toBeRemoved.

Return the set of real numbers that are in intervals but NOT in toBeRemoved, as a sorted list of disjoint intervals.

Examples

Input:  intervals = [[0, 2], [3, 4], [5, 7]], toBeRemoved = [1, 6]
Output: [[0, 1], [6, 7]]

Input:  intervals = [[0, 5]], toBeRemoved = [2, 3]
Output: [[0, 2], [3, 5]]

Input:  intervals = [[-5, -4], [-3, -2], [1, 2], [3, 5], [8, 9]], toBeRemoved = [-1, 4]
Output: [[-5, -4], [-3, -2], [4, 5], [8, 9]]

Constraints

1 ≤ length of intervals ≤ 10⁴
-10⁹ ≤ ai < bi ≤ 10⁹
*/

package Interval.RemoveInterval;

import java.util.*;

class Solution {
    public List<List<Integer>> removeInterval(int[][] intervals, int[] toBeRemoved) {
        return new ArrayList<>(); // TODO
    }
}
