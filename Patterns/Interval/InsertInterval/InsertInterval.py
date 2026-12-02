"""
LeetCode 57 - Insert Interval
Category: Interval

You're given an array of non-overlapping intervals where intervals[i] = [start, end], sorted by start. You're also given a new interval newInterval = [start, end].

Insert newInterval so that intervals stays sorted by start and still has no overlapping intervals (merge overlaps where needed). Return the result.

You don't need to modify intervals in place; you can build and return a new array.

Examples

Input:  intervals = [[1, 3], [6, 9]], newInterval = [2, 5]
Output: [[1, 5], [6, 9]]

Input:  intervals = [[1, 2], [3, 5], [6, 7], [8, 10], [12, 16]], newInterval = [4, 8]
Output: [[1, 2], [3, 10], [12, 16]]
# The new interval [4, 8] overlaps [3, 5], [6, 7] and [8, 10].

Constraints

0 ≤ length of intervals ≤ 10⁴
intervals[i].length == 2
0 ≤ start ≤ end ≤ 10⁵
intervals is sorted by start in ascending order.
newInterval.length == 2
0 ≤ newInterval start ≤ newInterval end ≤ 10⁵
"""
from typing import List, Optional


class Solution:
    def insert(self, intervals: List[List[int]], newInterval: List[int]) -> List[List[int]]:
        pass
