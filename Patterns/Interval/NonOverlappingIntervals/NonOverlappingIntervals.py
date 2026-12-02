"""
LeetCode 435 - Non-overlapping Intervals
Category: Interval

Given an array of intervals where intervals[i] = [start, end], return the minimum number of intervals you need to remove so that the rest don't overlap.

Intervals that only touch at a point don't overlap. For example, [1, 2] and [2, 3] don't overlap.

Examples

Input:  intervals = [[1, 2], [2, 3], [3, 4], [1, 3]]
Output: 1             # remove [1, 3]

Input:  intervals = [[1, 2], [1, 2], [1, 2]]
Output: 2

Input:  intervals = [[1, 2], [2, 3]]
Output: 0

Constraints

1 ≤ length of intervals ≤ 10⁵
intervals[i].length == 2
-5 * 10⁴ ≤ start < end ≤ 5 * 10⁴
"""
from typing import List, Optional


class Solution:
    def eraseOverlapIntervals(self, intervals: List[List[int]]) -> int:
        pass
