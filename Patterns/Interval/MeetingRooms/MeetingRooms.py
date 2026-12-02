"""
LeetCode 252 - Meeting Rooms
Category: Interval

Given an array of meeting time intervals where intervals[i] = [start, end], determine whether one person could attend all the meetings.

A meeting that ends at time t doesn't conflict with one that starts at time t.

Examples

Input:  intervals = [[0, 30], [5, 10], [15, 20]]
Output: false

Input:  intervals = [[7, 10], [2, 4]]
Output: true

Constraints

0 ≤ length of intervals ≤ 10⁴
intervals[i].length == 2
0 ≤ start < end ≤ 10⁶
"""
from typing import List, Optional


class Solution:
    def canAttendMeetings(self, intervals: List[List[int]]) -> bool:
        pass
