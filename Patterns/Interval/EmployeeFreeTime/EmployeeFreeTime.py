"""
LeetCode 759 - Employee Free Time
Category: Interval

You're given a list schedule of employees' working times. Each employee has a list of non-overlapping Intervals, and those lists are sorted.

Return the list of finite intervals of positive length that represent the common free time of ALL employees, also in sorted order.

(The schedules are Interval objects, not lists or arrays. For example, schedule[0][0].start = 1, schedule[0][0].end = 2. An interval like [5, 5] has zero length, so it should never appear in the answer. Intervals like [-inf, 1] that aren't finite should also be left out.)

Examples

Input:  schedule = [[[1, 2], [5, 6]], [[1, 3]], [[4, 10]]]
Output: [[3, 4]]
# There are 3 employees. Every one of them is free during [-inf, 1], [3, 4] and [10, inf].
# Leave out the infinite ones.

Input:  schedule = [[[1, 3], [6, 7]], [[2, 4]], [[2, 5], [9, 12]]]
Output: [[5, 6], [7, 9]]

Constraints

1 ≤ length of schedule, length of schedule[i] ≤ 50
0 ≤ schedule[i][j].start < schedule[i][j].end ≤ 10⁸
"""
from typing import List, Optional

# Definition for Interval (provided by LeetCode):
# class Interval:
#     def __init__(self, start: int = None, end: int = None):
#         self.start = start
#         self.end = end


class Solution:
    def employeeFreeTime(self, schedule: '[[Interval]]') -> '[Interval]':
        pass
